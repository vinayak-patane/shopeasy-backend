package com.vinayak.ecommerce.config;

import com.vinayak.ecommerce.entity.Category;
import com.vinayak.ecommerce.entity.Product;
import com.vinayak.ecommerce.entity.User;
import com.vinayak.ecommerce.repository.CategoryRepository;
import com.vinayak.ecommerce.repository.ProductRepository;
import com.vinayak.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return;

        // ── Users ─────────────────────────────────────────────────────────────
        User admin = userRepository.save(User.builder()
                .name("Admin")
                .email("admin@shopeasy.com")
                .password(passwordEncoder.encode("admin123"))
                .role(User.Role.ADMIN)
                .build());

        userRepository.save(User.builder()
                .name("Vinayak Patane")
                .email("vinayak@shopeasy.com")
                .password(passwordEncoder.encode("customer123"))
                .role(User.Role.CUSTOMER)
                .build());

        // ── Categories ────────────────────────────────────────────────────────
        Category electronics = categoryRepository.save(Category.builder()
                .name("Electronics").description("Gadgets and devices").build());

        Category clothing = categoryRepository.save(Category.builder()
                .name("Clothing").description("Fashion and apparel").build());

        Category books = categoryRepository.save(Category.builder()
                .name("Books").description("Programming and general books").build());

        Category accessories = categoryRepository.save(Category.builder()
                .name("Accessories").description("Bags, cases and more").build());

        // ── Products ──────────────────────────────────────────────────────────
        productRepository.save(Product.builder()
                .name("Wireless Noise-Cancelling Headphones")
                .description("Premium over-ear headphones with 30hr battery and active noise cancellation.")
                .price(new BigDecimal("2999.00"))
                .stockQuantity(25)
                .imageUrl("https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400")
                .category(electronics).build());

        productRepository.save(Product.builder()
                .name("Mechanical Keyboard")
                .description("Compact TKL mechanical keyboard with RGB backlight and blue switches.")
                .price(new BigDecimal("1899.00"))
                .stockQuantity(40)
                .imageUrl("https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=400")
                .category(electronics).build());

        productRepository.save(Product.builder()
                .name("USB-C Hub 7-in-1")
                .description("Multiport adapter with HDMI, USB 3.0, SD card reader and PD charging.")
                .price(new BigDecimal("899.00"))
                .stockQuantity(60)
                .imageUrl("https://images.unsplash.com/photo-1625895197185-efcec01cffe0?w=400")
                .category(electronics).build());

        productRepository.save(Product.builder()
                .name("Smartphone Stand with Wireless Charger")
                .description("Adjustable aluminum stand with 15W Qi wireless charging for all phones.")
                .price(new BigDecimal("1199.00"))
                .stockQuantity(35)
                .imageUrl("https://images.unsplash.com/photo-1601784551446-20c9e07cdbdb?w=400")
                .category(electronics).build());

        productRepository.save(Product.builder()
                .name("Classic White Sneakers")
                .description("Minimalist leather sneakers, lightweight sole, available in all sizes.")
                .price(new BigDecimal("1499.00"))
                .stockQuantity(80)
                .imageUrl("https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400")
                .category(clothing).build());

        productRepository.save(Product.builder()
                .name("Men's Casual Hoodie")
                .description("Soft cotton blend hoodie with kangaroo pocket. Machine washable.")
                .price(new BigDecimal("799.00"))
                .stockQuantity(100)
                .imageUrl("https://images.unsplash.com/photo-1556821840-3a63f15732ce?w=400")
                .category(clothing).build());

        productRepository.save(Product.builder()
                .name("Clean Code — Robert C. Martin")
                .description("A handbook of agile software craftsmanship. Essential for every developer.")
                .price(new BigDecimal("549.00"))
                .stockQuantity(50)
                .imageUrl("https://images.unsplash.com/photo-1532012197267-da84d127e765?w=400")
                .category(books).build());

        productRepository.save(Product.builder()
                .name("Spring Boot in Action — Craig Walls")
                .description("Practical guide to building Spring Boot applications from scratch.")
                .price(new BigDecimal("699.00"))
                .stockQuantity(30)
                .imageUrl("https://images.unsplash.com/photo-1589998059171-988d887df646?w=400")
                .category(books).build());

        productRepository.save(Product.builder()
                .name("Laptop Backpack 15.6\"")
                .description("Water-resistant backpack with USB charging port and padded laptop compartment.")
                .price(new BigDecimal("1299.00"))
                .stockQuantity(45)
                .imageUrl("https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=400")
                .category(accessories).build());

        productRepository.save(Product.builder()
                .name("Leather Wallet — RFID Blocking")
                .description("Slim bifold genuine leather wallet with RFID protection. 8 card slots.")
                .price(new BigDecimal("449.00"))
                .stockQuantity(90)
                .imageUrl("https://images.unsplash.com/photo-1627123424574-724758594e93?w=400")
                .category(accessories).build());

        log.info("Data seeded successfully!");
        log.info("Admin login   → admin@shopeasy.com / admin123");
        log.info("Customer login → vinayak@shopeasy.com / customer123");
    }
}
