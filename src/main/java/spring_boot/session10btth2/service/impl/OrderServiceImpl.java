package spring_boot.session10btth2.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import spring_boot.session10btth2.model.dto.OrderRequestDTO;
import spring_boot.session10btth2.model.entity.Order;
import spring_boot.session10btth2.model.entity.User;
import spring_boot.session10btth2.repository.OrderRepository;
import spring_boot.session10btth2.repository.UserRepository;
import spring_boot.session10btth2.service.OrderService;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public OrderServiceImpl(UserRepository userRepository, OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public Order createOrder(OrderRequestDTO orderRequestDTO) {
        User user = userRepository.findById(orderRequestDTO.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy user id={}", orderRequestDTO.getUserId());
                    return new RuntimeException("User not found");
                });

        Order order = new Order();

        order.setUser(user);
        order.setTotalAmount(orderRequestDTO.getTotalAmount());
        order.setStatus("PENDING");

        log.info("Tạo đơn hàng thành công cho user={}", user.getId());

        return orderRepository.save(order);
    }
}
