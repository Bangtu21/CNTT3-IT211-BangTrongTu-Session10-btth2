package spring_boot.session10btth2.service;

import spring_boot.session10btth2.model.dto.OrderRequestDTO;
import spring_boot.session10btth2.model.entity.Order;

public interface OrderService {
    Order createOrder(OrderRequestDTO orderRequestDTO);
}
