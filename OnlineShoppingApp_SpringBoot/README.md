Spring Boot REST API project for OnlineShoppingApp.

How to run:
1. unzip
2. mvn spring-boot:run
3. Open http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:onlineshopdb)

Basic APIs:
- POST /api/products  (add product)
- GET  /api/products  (list products)
- POST /api/customers (create customer)
- POST /api/orders/place/{customerId}  (place order with body [{productId, quantity}, ...])
- GET  /api/orders
- PUT  /api/orders/{id}/status?status=Completed

Note: This is a minimal example for educational purposes.
