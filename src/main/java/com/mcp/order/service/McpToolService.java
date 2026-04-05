package com.mcp.order.service;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.mcp.order.tools.OrderTools;

@Service
public class McpToolService {

	private final Map<String, Function<JsonNode, String>> toolMap = new HashMap<>();

	public McpToolService(OrderTools orderTools) {

		toolMap.put("get_order_status", args -> orderTools.getOrderStatus(args.get("orderId").asLong()));

		toolMap.put("get_total_orders", args -> orderTools.getTotalOrder(args.get("acctNum").asText()));

		toolMap.put("get_order_summary", args -> orderTools.getOrderSummary(args.get("hours").asInt()));
	}

	public String execute(String toolName, JsonNode args) {

		Function<JsonNode, String> tool = toolMap.get(toolName);

		if (tool == null) {
			return "Unknown tool: " + toolName;
		}

		return tool.apply(args);
	}
}
