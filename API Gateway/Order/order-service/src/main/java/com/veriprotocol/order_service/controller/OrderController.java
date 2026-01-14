package com.veriprotocol.order_service.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

	@GetMapping("/orders/health")
	  public Map<String, Object> health() {
	    return Map.of("status", "ok", "service", "order-service");
	  }

	  @GetMapping("/orders")
	  public List<Map<String, Object>> orders() {
	    return List.of(
	        Map.of("orderId", "ord-1", "item", "coffee", "price", 4.5),
	        Map.of("orderId", "ord-2", "item", "notebook", "price", 9.99)
	    );
	  }
}
