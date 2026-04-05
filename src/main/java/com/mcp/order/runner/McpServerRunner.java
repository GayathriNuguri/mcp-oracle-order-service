package com.mcp.order.runner;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mcp.order.handler.McpHandler;

@Component
public class McpServerRunner implements CommandLineRunner {

	@Autowired
	private McpHandler handler;

	
	private ObjectMapper mapper = new ObjectMapper();

	@Override
	public void run(String... args) throws Exception {
		Scanner scanner = new Scanner(System.in);

		while (scanner.hasNextLine()) {
			String line = scanner.nextLine();
			if (line.trim().isEmpty())
				continue;

			try {
				JsonNode request = mapper.readTree(line);
				JsonNode response = handler.handle(request);

				System.out.println(mapper.writeValueAsString(response));
				System.out.flush();
			} catch (Exception e) {
				System.err.println("Error: " + e.getMessage());
			}
		}

	}

}
