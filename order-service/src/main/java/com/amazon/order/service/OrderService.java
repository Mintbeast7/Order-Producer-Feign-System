package com.amazon.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.amazon.order.entity.OrderEntity;
import com.amazon.order.repository.OrderRepository;
import com.amazon.order.productclient.ProductClient;

@Service
public class OrderService {

	@Autowired
	private ProductClient productClient;

	@Autowired
	private OrderRepository orderRepository;

	public String createOrder(Long productId) {

		// 1️. Call Product Service
		String product = productClient.getProductById(productId);

		// 2️. Create Order Object
		OrderEntity order = new OrderEntity();
		order.setProductId(productId);
		order.setProductDetails(product);

		// 3️. Save in DB
		orderRepository.save(order);

		return "Order Saved Successfully → " + product;
	}
}