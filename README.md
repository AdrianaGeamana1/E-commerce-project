## E-Commerce Web Application

### Overview
This project is a full-stack e-commerce web application developed using Java 17 and Spring Boot. It simulates the core functionalities of an online store, allowing users to browse products, manage their shopping carts, and place orders.

The application follows a layered architecture (dao, model, service, web etc) and uses Java Servlets ( doGet(), doPost(), doDelete()), Servlet Filters, JDBC, and PostgreSQL to handle HTTP requests, manage user sessions, enforce access control, and interact with the database.
It also includes an administrative panel that provides functionality for managing products, viewing customer information, and monitoring orders.

### Implementation Details
I used the `doPost()` method for login and registration because it sends the data in the request body rather than exposing it in the URL query string.

I used AJAX to allow specific parts of a web page to be updated dynamically without having to reload the entire page.

Servlet Filters are used for both session management and role-based access control, distinguishing between administrators and regular users. Filters are a powerful and easy-to-use feature that can be implemented independently of the application's main business logic, without adding unnecessary complexity to it.

There is only one administrator account in my database, which was inserted directly using an SQL script. Any user who registers through the sign-up page is automatically saved in the database with the default `USER` role.

I implemented input validation at both the front-end level, using JavaScript, and the server-side level, within the business logic layer.

Exception handling is very important for application reliability because it allows the application to handle unexpected situations gracefully, recover where possible, and prevent unexpected errors from terminating the application's execution.

### Features

- **User Authentication**: Register, login, and manage user accounts.
- **Product Management**: Browse products by name, view product details.
- **Shopping Cart**: Add and remove items from the cart, update quantities, update stock, update price.
- **Admin Panel**: Manage products, view orders, view customers list.

### Technologies Used

1. **Java 17**- Core programming language
2. **Spring Boot** - Application framework
3. **Java Servlets** - HTTP request handling
4. **Servlet Filters** - Request filtering and access control
5. **JDBC** - Database connectivity and SQL operations
6. **PostgreSQL** - Relational database
7. **JSP** - Dynamic server-side web pages
8. **HTML5, CSS3** - Web page structure and styling
9. **JavaScript** - Client-side functionality and validation
10. **AJAX** - Asynchronous client-server communication
11. **Bootstrap** - Responsive user interface
12. **Maven** - Dependency and build management
13. **JUnit** - Unit testing
14. **Mockito** - Mocking dependencies during testing

### Database Configuration
The application uses PostgreSQL to store information related to users, products, shopping carts, and orders.

To configure the database:
1. Make sure PostgreSQL is installed and running.
2. Create the required database.
3. Update the database connection credentials in:
src/main/java/siit/config/DataBaseManager
4. Ensure the database schema is initialized before running the application.

   *locate the database schema src/main/database
   
   *The database contains sample data for demonstration purposes only

### Run the Application
1. Clone the repository:
git clone https://github.com/AdrianaGeamana1/E-commerce-project.git
2. Open the project in your preferred Java IDE.
3. Configure the PostgreSQL database connection.
4. Locate the main Application class:
   src/main/java/siit/Application.java
5. Open Application.java and click **Run** to start the Spring Boot application.
6. Once the application has started, open your browser and navigate to:
  http://localhost:8080/homepage

### Project Purpose
This project was developed as a personal initiative to gain practical experience in Java web application development and strengthen my understanding of backend development concepts.
It provided hands-on experience with layered architecture, HTTP request handling, authentication and authorization, session management, relational databases, JDBC, input validation, exception handling, and unit testing.

