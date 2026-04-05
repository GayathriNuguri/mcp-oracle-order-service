package com.mcp.order.tools;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.mcp.order.entity.Order;
import com.mcp.order.repo.OrderRepository;

import tools.jackson.databind.ObjectMapper;

@Component
public class OrderTools {

	@Autowired
	private OrderRepository repo;

	ObjectMapper mapper = new ObjectMapper();

	@Tool(name = "get_order_summary", description = "Get the order summary in last 1hr")
	public String getOrderSummary(int hours) {
		LocalDateTime time = LocalDateTime.now().minusHours(hours);

		List<Order> orders = repo.findOrdersLastHours(time);

		if (orders.isEmpty()) {
			return "No orders found in last " + hours + " hours";
		}

		try {
			List<Map<String, Object>> result = orders.stream().map((Order o) -> {
				Map<String, Object> map = new HashMap<>();
				map.put("orderId", o.getOrderId());
				map.put("status", o.getStatus());
				map.put("acctNum", o.getAcctNum());
				return map;
			}).collect(java.util.stream.Collectors.toList());

			return mapper.writeValueAsString(result);

		} catch (Exception e) {
			return "Error generating response";
		}
	}

	@Tool(name = "get_order_status", description = "Get the current delivery status of an order")
	public String getOrderStatus(@ToolParam(description = "The numeric ID of the order (e.g., 101)") Long orderId) {
		return repo.findOrderStatus(orderId);

	}

	@Tool(name = "get_total_orders", description = "Get the total orders of an account")
	public String getTotalOrder(@ToolParam(description = "The numeric ID of the account number") String acctNum) {
		List<Order> orders = repo.findOrdersByAcctNum(acctNum);

		if (orders.isEmpty()) {
			return "No orders found for acctNum " + acctNum;
		}

		try {
			List<Map<String, Object>> result = orders.stream().map((Order o) -> {
				Map<String, Object> map = new HashMap<>();
				map.put("orderId", o.getOrderId());
				map.put("status", o.getStatus());
				map.put("acctNum", o.getAcctNum());
				return map;
			}).collect(java.util.stream.Collectors.toList());

			return mapper.writeValueAsString(result);
		} catch (Exception e) {
			return "Error generating response";
		}
	}
	
	@Tool(name = "get_order_status_summary", description = "Get count of orders by status")
	public String getOrderStatusSummary() {

	    List<Order> orders = repo.findAll();

	    if (orders.isEmpty()) {
	        return "No orders found";
	    }

	    Map<String, Long> summary = orders.stream()
	        .collect(java.util.stream.Collectors.groupingBy(
	            Order::getStatus,
	            java.util.stream.Collectors.counting()
	        ));

	    try {
	        return mapper.writeValueAsString(summary);
	    } catch (Exception e) {
	        return "Error generating summary";
	    }
	}

}