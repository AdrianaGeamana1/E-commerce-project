## E-Commerce Web Application

### Overview
This project is a full-stack e-commerce web application developed using Java 17 and Spring Boot. It simulates the core functionalities of an online store, allowing users to browse products, manage their shopping carts, and place orders.

The application follows a layered architecture (dao, model, service, web etc) and uses Java Servlets ( doGet(), doPost(), doDelete()), Servlet Filters, JDBC, and PostgreSQL to handle HTTP requests, manage user sessions, enforce access control, and interact with the database.
It also includes an administrative panel that provides functionality for managing products, viewing customer information, and monitoring orders.

### Features

- **User Authentication**: Register, login, and manage user accounts.
- **Product Management**: Browse products by name, view product details.
- **Shopping Cart**: Add and remove items from the cart, update quantities, update stock, update price.
- **Admin Panel**: Manage products, view orders, view customers list.

### Technologies Used

- **Java**: Core programming language.
- **Java Server Pages**: Server-side programming technology that have access to Java APIs including the JDBC API.
- **Spring Boot**: Framework for building the application.
- **PostgreSQL**: Database to store user, product, and order information.
- **Maven**: Build and dependency management tool.
- **HTML, CSS, Java Script, Ajax, Bootstrap**: front-end technologies used to create dynamic web pages.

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

