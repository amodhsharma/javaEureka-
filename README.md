The changes we have to make to make a normal server into an eureka server are 

in application.properties ( have a custom port if you want to ) and then add these 3 flags 

eureka.client.registerWithEureka= false
eureka.client.fetchRegistry= false
eureka.server.maxThreadsForPeerReplication=0

and in the main application, add @EnableEurekaServer above the main function 

to run the app type 
mvn spring-boot:run