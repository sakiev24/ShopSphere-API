# ShopSphere API

ShopSphere API is a robust e-commerce backend application built with Java and Spring Boot. It demonstrates the practical application of core Object-Oriented Programming (OOP) principles and advanced Design Patterns to solve real-world software design challenges.

## 🚀 Features & Design Patterns

This project explicitly implements the following design patterns:

*   **Strategy Pattern (`PaymentService`)**:
    *   Dynamically selects payment processing algorithms (`CreditCardPayment` vs `PayPalPayment`) at runtime based on the user's request.
    *   Enables easy addition of new payment methods without modifying core business logic.

*   **Factory Pattern (`UserFactory`)**:
    *   Centralizes the complex logic of creating `Customer` objects, handling password encoding, role assignment, and shopping cart initialization.
    *   Decouples object creation from the business service layer.

*   **Observer Pattern (`OrderPlacedEvent` & `OrderEventListener`)**:
    *   Decouples the Order processing logic from side effects like notifications.
    *   When an order is placed, an event is fired, and a separate listener handles "sending emails," printing logs to the console.

*   **Builder Pattern (`@SuperBuilder`)**:
    *   Utilized via Lombok on entities (`User`, `Customer`) to provide a fluent, readable API for constructing complex objects with many optional fields.

*   **Composite Pattern (`Category`)**:
    *   Implements a hierarchical category structure where a Category can contain sub-categories (children) and products, allowing for a recursive tree structure.

## 🛠 Technology Stack

*   **Language**: Java 17+
*   **Framework**: Spring Boot 3.x
*   **Database**: H2 (In-Memory Database)
*   **ORM**: Hibernate / Spring Data JPA
*   **Security**: Spring Security (JWT ready structure, currently using Basic Auth)
*   **Utilities**: Lombok (for boilerplate reduction), Validation API

## 🏃‍♂️ How to Run

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/your-username/ShopSphere-API.git
    cd ShopSphere-API
    ```

2.  **Build and Run (Windows):**
    ```bash
    ./mvnw.cmd spring-boot:run
    ```

3.  **Build and Run (Mac/Linux):**
    ```bash
    ./mvnw spring-boot:run
    ```

The application will start on **port 8080**.

## 🧪 Testing the API

A `test-requests.http` file is included in the project root. You can run these requests directly in IntelliJ IDEA or use Postman.

**Recommended Test Flow:**

1.  **Register Customer**: `POST /api/auth/register` (Creates User & Cart)
2.  **Create Product**: `POST /api/products` (Adds stock)
3.  **Add to Cart**: `POST /api/cart/add` (Requires Auth)
4.  **Checkout**: `POST /api/orders/checkout` (Triggers Strategy & Observer patterns)
5.  **View History**: `GET /api/orders/my-orders`

## 📚 API Endpoints

| Method | Endpoint | Description | Auth Required |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/register` | Register a new customer | No |
| `POST` | `/api/products` | Create a new product | No (Dev) / Admin |
| `GET` | `/api/products` | List all products | No |
| `POST` | `/api/cart/add` | Add item to shopping cart | Yes (Customer) |
| `POST` | `/api/orders/checkout` | Place an order | Yes (Customer) |
| `GET` | `/api/orders/my-orders` | View order history | Yes (Customer) |

## 🔒 Security

*   **Authentication**: HTTP Basic Auth.
*   **Roles**: `ROLE_CUSTOMER`, `ROLE_ADMIN`.
*   **H2 Console**: Accessible at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:shopspheredb`).
