
                          Module -2 Create Product Service
                          
Step -1 => create Database in MySQL , create two type DB's in MySql 
             1. product_db_m  - for Product
             2. order_db_m    - for Order
Step -2 => create a spring boot project in the name of product-service,its a simple microservice for products(product-service), 
         Make sure below dependencies are added in spring initializer and check that in pom.xml file
           1.Eureka Discovery client(Spring cloud discovery)
           2.Spring data JPA
           3.Spring Web
           4.MySql driver
           5.Spring Boot DevTools
           6.Lombok
 Step -3 => Configure application.properties, please check application.properties for details
 Step -4 => create neccessary packages enitity,repository,controller then create respective classes
 Step -5 => make sure @EnableDiscoveryClient given for main springboot class , in Spring Cloud that makes your Spring Boot application a discovery client so it can register with a service registry (like Eureka, Consul, or Zookeeper).
 Step -6 => post completion all class implementation make sure eureka server run with no instance registered in eureka
 Step -7 =>if we run our product services ,it will registered with product service instance in eureka server at port 8761
 Step -8 =>now check the all methods defined in controller class in postman tool,next go for the order services