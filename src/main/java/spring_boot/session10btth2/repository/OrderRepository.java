package spring_boot.session10btth2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring_boot.session10btth2.model.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
