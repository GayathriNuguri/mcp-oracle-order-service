package com.mcp.order.handler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.mcp.order.service.McpToolService;

@Component
public class McpHandler {

	private ObjectMapper mapper = new ObjectMapper();

	@Autowired
	private McpToolService toolService;

	public ObjectNode handle(JsonNode request) {

		String method = request.path("method").asText();
		long id = request.path("id").asLong();

		ObjectNode response = mapper.createObjectNode();
		response.put("jsonrpc", "2.0");
		response.put("id", id);

		switch (method) {

		case "initialize":
			response.set("result", initialize());
			break;

		case "tools/list":
			response.set("result", listTools());
			break;

		case "tools/call":
			response.set("result", callTool(request.get("params")));
			break;

		default:
			response.set("error", error("Method not found: " + method));
		}

		return response;
	}

	// -------- initialize --------
	private ObjectNode initialize() {
		ObjectNode result = mapper.createObjectNode();
		result.put("protocolVersion", "2024-11-05");

		ObjectNode capabilities = mapper.createObjectNode();
		capabilities.set("tools", mapper.createObjectNode());

		result.set("capabilities", capabilities);

		ObjectNode serverInfo = mapper.createObjectNode();
		serverInfo.put("name", "demo-mcp-server");
		serverInfo.put("version", "1.0");

		result.set("serverInfo", serverInfo);

		return result;
	}

	// -------- tools/list --------
	private ObjectNode listTools() {
		ObjectNode result = mapper.createObjectNode();
		ArrayNode tools = mapper.createArrayNode();

		tools.add(createTool("get_order_summary", "Get order summary for last no of hours", "hours", "integer"));

		tools.add(createTool("get_order_status", "Get order status for a given orderId", "orderId", "integer"));

		tools.add(createTool("get_total_orders", "Get total no of orders created for given acct", "acctNum", "string"));

		result.set("tools", tools);
		return result;
	}

	private ObjectNode createTool(String name, String desc, String paramName, String type) {
		ObjectNode tool = mapper.createObjectNode();
		tool.put("name", name);
		tool.put("description", desc);

		ObjectNode schema = mapper.createObjectNode();
		schema.put("type", "object");

		ObjectNode props = mapper.createObjectNode();
		ObjectNode param = mapper.createObjectNode();
		param.put("type", type);
		props.set(paramName, param);

		schema.set("properties", props);

		ArrayNode required = mapper.createArrayNode();
		required.add(paramName);
		schema.set("required", required);

		tool.set("inputSchema", schema);
		return tool;
	}

	// -------- tools/call --------
	private ObjectNode callTool(JsonNode params) {

		String toolName = params.path("name").asText();
		JsonNode args = params.path("arguments");

		String resultText = toolService.execute(toolName, args);

		ObjectNode result = mapper.createObjectNode();
		ArrayNode content = mapper.createArrayNode();

		ObjectNode text = mapper.createObjectNode();
		text.put("type", "text");
		text.put("text", resultText);

		content.add(text);
		result.set("content", content);

		return result;
	}

	private ObjectNode error(String message) {
		ObjectNode err = mapper.createObjectNode();
		err.put("code", -32601);
		err.put("message", message);
		return err;
	}
}