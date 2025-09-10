# Food Delivery - Order Service

## 📌 Overview
The **Food Delivery Application** is a microservices-based system designed to handle customer management, menu operations, and order processing. 
 
This repository contains the **Order Service** which handles all order-related operations.

![HLD](FoodDelivery.jpg)  
*High-Level Design of Food Delivery Application*

![Eureka Server](EurekaServer.png)  
*Eureka Server*

![DB Schema](schema.jpg)  
*Database Schema*

---

## 🚀 Service Details
This is the **Order Service** for the Food Delivery application.  
- Handles **placing orders**.  
- Provides APIs to **fetch orders, update status, and paginate results**.  
- Integrates with **Menu Service** to get menu details.  
- Produces/consumes orders via an **in-memory queue**.  

Endpoints (examples):  
- `POST /orderService/placeOrder` → Place new order  
- `GET /orderService/getAllOrders?page=0&size=10` → Get paginated orders  
- `PUT /orderService/updateStatus/{id}` → Update order status  
- `GET /orderService/status/{id}` → Get order status  


---

## 🔗 Other Services
- [Service Registry](https://github.com/saurabhkumarr99/FoodDelivery-ServiceRegistry)  : Acts as Eureka server for service discovery
- [API Gateway](https://github.com/saurabhkumarr99/FoodDelivery-ApiGateway)  : Acts as the single entry point for all client requests.
- [Customer Service](https://github.com/saurabhkumarr99/FoodDelivery-CustomerService) : manages customer-related operations.
- [Menu Service](https://github.com/saurabhkumarr99/FoodDelivery-MenuService)  :  Manages menu items for restaurants
- [Order Service](https://github.com/saurabhkumarr99/FoodDelivery-OrderService)  : handles all order-related operations.

---

## ⚙️ Setup Instructions
1. Setup **MySQL Database**  
   ```sql
   CREATE DATABASE FoodDelivery;
2. Git clone all services
3. Download Dependencies
4. Start Application

---
## Author - [Saurabh Kumar Rai](https://www.linkedin.com/in/saurabh-kumar-rai-36531a222/)
