# ShopEasy — E-Commerce REST API

A production-ready e-commerce backend built with **Spring Boot 3**, **JWT Authentication**, and **MySQL**. Designed as the backend for a full-stack e-commerce website.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Security | Spring Security + JWT |
| ORM | Spring Data JPA / Hibernate |
| Database | MySQL 8 |
| API Docs | Swagger UI (SpringDoc OpenAPI) |
| Build | Maven |

---

## Project Structure

```
src/main/java/com/vinayak/ecommerce/
├── config/         SecurityConfig, CorsConfig, OpenApiConfig, DataSeeder
├── controller/     AuthController, ProductController, CartController,
│                   OrderController, CategoryController, UserController
├── dto/
│   ├── request/    AuthRequest, ProductRequest, CartRequest, OrderRequest
│   └── response/   ApiResponse, AuthResponse, ProductResponse,
│                   CartResponse, OrderResponse
├── entity/         User, Category, Product, CartItem, Order, OrderItem
├── exception/      ResourceNotFoundException, BadRequestException,
│                   GlobalExceptionHandler
├── repository/     UserRepository, CategoryRepository, ProductRepository,
│                   CartItemRepository, OrderRepository
├── security/       JwtUtils, JwtAuthFilter, UserDetailsServiceImpl
└── service/impl/   AuthService, ProductService, CartService, OrderService
```

---

## Getting Started

### 1. Requirements
- Java 17+
- Maven 3.8+
- MySQL 8+

### 2. Database setup
MySQL creates the database automatically on first run. Just make sure MySQL is running.

### 3. Configure your password
Open `src/main/resources/application.properties` and update:
```properties
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 4. Run the application
```bash
mvn spring-boot:run
```
Or click ▶ in IntelliJ on `EcommerceApplication.java`.

### 5. API Documentation
```
http://localhost:8080/swagger-ui.html
```

---

## Demo Credentials (seeded automatically)

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@shopeasy.com | admin123 |
| Customer | vinayak@shopeasy.com | customer123 |

---

## API Endpoints

### Authentication
| Method | Endpoint | Access |
|--------|----------|--------|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |

### Products
| Method | Endpoint | Access |
|--------|----------|--------|
| GET | `/api/products` | Public |
| GET | `/api/products?categoryId=1&keyword=phone` | Public |
| GET | `/api/products/{id}` | Public |
| POST | `/api/products` | Admin |
| PUT | `/api/products/{id}` | Admin |
| DELETE | `/api/products/{id}` | Admin |

### Cart (requires login)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/cart` | View cart |
| POST | `/api/cart/add` | Add item |
| PATCH | `/api/cart/update` | Update quantity |
| DELETE | `/api/cart/remove/{productId}` | Remove item |
| DELETE | `/api/cart/clear` | Clear cart |

### Orders (requires login)
| Method | Endpoint | Access |
|--------|----------|--------|
| POST | `/api/orders/place` | Customer |
| GET | `/api/orders/my` | Customer |
| GET | `/api/orders/{id}` | Owner or Admin |
| GET | `/api/orders` | Admin |
| PATCH | `/api/orders/{id}/status?status=SHIPPED` | Admin |

### Other
| Method | Endpoint | Access |
|--------|----------|--------|
| GET | `/api/categories` | Public |
| POST | `/api/categories` | Admin |
| GET | `/api/users/profile` | Logged in |
| GET | `/api/users` | Admin |

---

## Example Usage

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"vinayak@shopeasy.com","password":"customer123"}'
```

### Get products
```bash
curl http://localhost:8080/api/products
```

### Add to cart
```bash
curl -X POST http://localhost:8080/api/cart/add \
  -H "Authorization: Bearer <TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"productId": 1, "quantity": 2}'
```

### Place order
```bash
curl -X POST http://localhost:8080/api/orders/place \
  -H "Authorization: Bearer <TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"shippingAddress": "123 MG Road, Pune, Maharashtra 411001"}'
```

---

## Key Design Decisions

- **JWT stateless auth** — no sessions, every request carries its own token
- **Role-based access** — `CUSTOMER` and `ADMIN` roles with method-level security (`@PreAuthorize`)
- **Soft delete for products** — sets `active=false` instead of deleting, preserves order history
- **Price snapshot on order** — `priceAtPurchase` stored in `order_items` so historical orders are unaffected by price changes
- **CORS configured** — frontend on ports 3000, 5500 can call the API without issues
- **Swagger UI** — all endpoints documented and testable at `/swagger-ui.html`

---

## Frontend

This backend is designed to work with the ShopEasy frontend — plain HTML, CSS, and JavaScript files that call these APIs using the `fetch()` function.

---

## Author

**Vinayak Patane**  
B.Tech Computer Science, N.K. Orchid College of Engineering, Solapur  
[GitHub](https://github.com/vinayak-patane) · [LinkedIn](https://linkedin.com/in/vinayak-patane-631604256)
