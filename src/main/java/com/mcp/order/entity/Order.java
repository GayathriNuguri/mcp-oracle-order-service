package com.mcp.order.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "order_id")
	private Long orderId;

	@Column(name = "reference_num")
	private String referenceNum;

	@Column(name = "acct_num")
	private String acctNum;

	@Column(name = "status")
	private String status;

	@Column(name = "login_id")
	private String loginId;

	@Column(name = "ts_inserted")
	private LocalDateTime tsInserted;

	@Column(name = "ts_modified")
	private LocalDateTime tsModified;

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public String getReferenceNum() {
		return referenceNum;
	}

	public void setReferenceNum(String referenceNum) {
		this.referenceNum = referenceNum;
	}

	public String getAcctNum() {
		return acctNum;
	}

	public void setAcctNum(String acctNum) {
		this.acctNum = acctNum;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getLoginId() {
		return loginId;
	}

	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}

	public LocalDateTime getTsInserted() {
		return tsInserted;
	}

	public void setTsInserted(LocalDateTime tsInserted) {
		this.tsInserted = tsInserted;
	}

	public LocalDateTime getTsModified() {
		return tsModified;
	}

	public void setTsModified(LocalDateTime tsModified) {
		this.tsModified = tsModified;
	}

}