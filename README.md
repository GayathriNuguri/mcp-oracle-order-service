# MCP Oracle Order Service

## 🚀 Overview
This project implements a Model Context Protocol (MCP) server using Spring Boot, integrated with an Oracle database to provide dynamic tool-based responses.

## 🔧 Features
- Fetch orders in last N hours
- Get order status by order ID
- Get total orders by account number
- Get order status summary (analytics)

## 🏗 Architecture
VS Code MCP → MCP Server → Tool Service → Oracle DB

## 🛠 Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- Oracle Database
- MCP Protocol

## ▶️ How to Run
1. Configure Oracle DB in `application.properties`
2. Run the Spring Boot application
3. Connect MCP server in VS Code using `mcp.json`

## 📌 Sample Tools
- get_order_summary
- get_order_status
- get_total_orders
- get_order_status_summary

## 🔥 Key Highlights
- Built a custom MCP server using Spring Boot
- Integrated Oracle DB for real-time data queries
- Implemented dynamic tool execution using Map-based routing
- Designed structured JSON responses for AI consumption
