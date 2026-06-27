package com.portfolio.ecommerce.service;

import com.portfolio.ecommerce.dto.OrderRequest;
import com.portfolio.ecommerce.model.Customer;
import com.portfolio.ecommerce.model.Order;
import com.portfolio.ecommerce.model.OrderItem;
import com.portfolio.ecommerce.model.Product;
import com.portfolio.ecommerce.patterns.builder.OrderBuilder;
import com.portfolio.ecommerce.patterns.facade.OrderFacade;
import com.portfolio.ecommerce.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerService customerService;
    private final ProductService productService;
    private final OrderFacade orderFacade;

    @Transactional
    public Order placeOrder(OrderRequest request) {
        Customer customer = customerService.findById(request.customerId());

        // Builder Pattern — constrói o pedido de forma fluente
        OrderBuilder builder = OrderBuilder.newOrder()
                .forCustomer(customer)
                .withPaymentMethod(request.paymentMethod())
                .withCoupon(request.couponCode());

        for (var itemRequest : request.items()) {
            Product product = productService.findById(itemRequest.productId());
            builder.addItem(OrderItem.builder()
                    .product(product)
                    .quantity(itemRequest.quantity())
                    .unitPrice(product.getPrice())
                    .build());
        }

        Order order = builder.build();
        Order saved = orderRepository.save(order);

        // Facade Pattern — orquestra validação, desconto, pagamento e notificação
        return orderFacade.processOrder(saved);
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
    }

    public List<Order> findByCustomer(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}
