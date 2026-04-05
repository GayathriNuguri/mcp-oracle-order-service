package com.mcp.order.repo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mcp.order.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

	@Query("select o from Order o where o.tsInserted >= :time")
	List<Order> findOrdersLastHours(@Param("time") LocalDateTime time);

	@Query("select o.status from Order o where o.orderId = :orderId")
	String findOrderStatus(@Param("orderId") Long orderId);

	@Query("select o from Order o where o.acctNum = :acctNum order by o.tsInserted desc")
	List<Order> findOrdersByAcctNum(@Param("acctNum") String acctNum);

}
