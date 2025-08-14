package com.ebd.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ebd.model.Order;
import com.ebd.repository.OrderRepository;

@Service
public class OrderService {
@Autowired
private OrderRepository orepo;

public void addData(Order or) {
	orepo.save(or);
}
public List billing() {
	return orepo.billing();
}
}
