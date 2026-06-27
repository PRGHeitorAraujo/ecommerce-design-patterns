package com.portfolio.ecommerce.config;

import com.portfolio.ecommerce.model.Customer;
import com.portfolio.ecommerce.model.Product;
import com.portfolio.ecommerce.repository.CustomerRepository;
import com.portfolio.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        customerRepository.save(Customer.builder()
                .name("João Silva").email("joao.silva@email.com").cpf("123.456.789-00").build());

        customerRepository.save(Customer.builder()
                .name("Maria Santos").email("maria.santos@email.com").cpf("987.654.321-00").build());

        productRepository.save(Product.builder()
                .name("Notebook Dell Inspiron")
                .description("Intel Core i7, 16GB RAM, SSD 512GB")
                .price(new BigDecimal("3499.99")).stockQuantity(10).build());

        productRepository.save(Product.builder()
                .name("Mouse Logitech MX Master 3")
                .description("Wireless ergonomic mouse")
                .price(new BigDecimal("399.90")).stockQuantity(25).build());

        productRepository.save(Product.builder()
                .name("Teclado Mecânico Redragon")
                .description("RGB, switches Brown")
                .price(new BigDecimal("299.90")).stockQuantity(15).build());

        log.info("Sample data loaded: 2 customers, 3 products");
        log.info("Available coupons: PROMO10 (R$10 off), PROMO20 (R$20 off), PROMO50 (R$50 off)");
        log.info("PIX payments get automatic 5%% discount");
    }
}
