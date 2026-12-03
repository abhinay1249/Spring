# Introduction

PreRequisite

• A person is trying to find the weather in New York. So he quickly opens the weather application on his phone and type new york in the country section. This will provide us the temperature present at that moment in New York.

• Behind the screen, A HTTP request is sent to the server to generate a dynamic data response to the client.

• This request handling from the client to the server is the core Concept known as REST API (Representational State Transfer).

# REST API

• REST is an architectural style used to design web services that allow different applications to communicate over HTTP.

• Example: A weather application sends a request to a backend server to retrieve the current weather in New York. The server processes the request and sends the weather information as a response.

• Key Terminologies to understand REST,
    
        Consider a Student with the following details:

            class Student {
                int id;
                String name;
                int age;
            }  

        Assume we have a student with:

            ID: 101
            Name: Abhinay
            Age: 22


    1. RESOURCE - A resource is an entity or information exposed by a REST API.

        Example: Student 101. Its endpoint could be GET /students/101

    2. STATE - State refers to the current values of a resource attributes at a particular point in time.
        
        Example: ID = 101, Name = Abhinay, Age = 22
        If the student's age changes to 23, the resource state changes.  

    3. REPRESENTATION - A representation is the format in which the server communicates a resource's state to the client.

        Example: JSON representation

            {
            "id": 101,
            "name": "Abhinay",
            "age": 22
            }

Note:   
    Resource → Student 101 (what we access)
    State → ID, name and age (current values)
    Representation → JSON (how the data is communicated)

# Why Does REST Transfer Representations Instead of Java Objects?

• A Java object exists inside the server's JVM memory. A client application such as React or Android cannot directly access that Java object because it runs in a separate environment. Therefore, the backend converts the required object data into a standard format such as JSON.

• The main idea is that REST transfers a representation of a resource's state, rather than exposing the server's internal Java object.

• Serialization: Converting a Java object into a transferable representation, such as JSON.

• Deserialization: Converting incoming JSON data into a Java object.

# REST API Implementation in Java

1. Jersey 
2. Spring

1. Jersey (JAX-RS)

    • Jersey is an implementation of the JAX-RS specification.
    • JAX-RS stands for Jakarta Restful Web Services.
    • JAX-RS provides standard annotations and interfaces for building RESTful web services.
    • Jersey implements these standards to handle HTTP requests and responses.

    • Common Annotations are @Path, @GET, @POST, @PUT, @DELETE, @Produces, @Consumes, @PathParam

2. Spring (Spring Boot)

    • Spring is a Java application development framework.
    • Spring MVC provides support for building REST APIs.
    • Spring Boot simplifies application configuration and setup making REST API development easier.

    • Common Annotations are - @RestController, @RequestMapping, @GetMapping, @PostMapping, @RequestBody, @PathVariable

# REST API - JERSEY Implementation

• A key note to remember that the dependencies present in the pom.xml shouldn't produce version conflicts. Make sure they are aligned properly.

• There are some specific annotations present for implementation are listed below: - 

    1. @Path - Defines the URL path of a resource
    2. @GET - Maps an HTTP GET request to a Java method
    3. @Produces - Specifies the response of the media type

# Employee REST API – Mock Repository Implementation

    1. Employee.java – Model Class

        • Created an Employee class to define the structure of an employee object.
        • Declared instance variables: employeeId, name, age and role using the private access modifier.
        • Implemented getters and setters to access and modify the respective variables.

        Purpose: Represents the Employee entity and defines the data structure for individual employee objects.

    2. EmployeeResource.java – REST Resource

        • Created an EmployeeResource class to expose employee information through a REST API.
        • Used @Path to define the resource URL endpoint.
        • Used @GET to handle HTTP GET requests.
        • Used @Produces to specify the response media type.

        Initial Implementation:- 

            • Created an ArrayList containing employee objects directly inside the resource class.
            • Returned the employee list through the GET endpoint.
            • Started the server and tested the endpoint to verify the response.

        Observation: Employee data was initially maintained directly within the resource class.

    3. EmployeeRepository.java – Mock Repository
        
        To separate data management from REST request handling, created a new EmployeeRepository class.

        • Created an ArrayList to maintain employee objects.
        • Implemented a constructor to initialise the list with employee data.
        • Created a getEmployees() method to retrieve and return the employee list.

        Purpose: Acts as a mock data repository between the role of a database without using an actual database connection.

    4. Integrating Repository with REST Resource\

        • Created an EmployeeRepository object inside EmployeeResource.
        • Used the repository object's getEmployees() method to retrieve the employee list.
        • Updated the GET endpoint to return data obtained from the repository instead of maintaining employee data directly inside the resource class.
        • Started the server and tested the endpoint again.

        Observation: Employee data was now retrieved from EmployeeRepository through EmployeeResource.
        
<img width="953" height="534" alt="image" src="https://github.com/user-attachments/assets/29396ee5-3530-4cd7-899e-e44f3edaf2e8" />

# EMPLOYEE REST API - @GET & @POST Implementation

Objective: To add a new employee to the existing mock repository through a REST API request.

• Implemented the @POST annotation in EmployeeResource.java to handle HTTP POST requests.

• Created a method that receives employee data and calls the insertEmployee() method from EmployeeRepository.java.

• Implemented insertEmployee() in the repository to add the received Employee object to the existing ArrayList using employees.add().

Testing using Postman

    • Configured the API endpoint URL.
    • Selected the POST HTTP method.
    • Set the request header Content-Type to application/xml.
    • Provided the employee details in XML format in the request body.
    • Sent the request and verified the response containing the submitted employee data.

Objective: To retrieve a particular employee from the mock repository using their Employee ID.

• Implemented another GET endpoint using the @GET annotation.

• Defined a URL path containing the employee ID using the @Path annotation.

• Used the @PathParam annotation to extract the employee ID from the URL.
Example : - public Employee getEmployee(@PathParam("emp_id") int id){...}

• Passed the extracted ID to the repository method to identify and retrieve the corresponding employee object.

# REST API - JSON Format

• It is understood that in the GET request where we encounter, Produces annotation replacing APPLICATION_XML with JSON will provide us the response in JSON format.

• Before you edit it, dont forget to add the respective dependencies in the pom.xml as well.

• If we need to include both the types of formats and letting the client choose which format to visualize then convert the Produces annotation to this format -> @Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON}). This states that the formats are represented in an array format.

• Content Negotiation - Content negotiation is a mechanism in REST APIs that allows the client and server to agree on the representation format of the response such as XML or JSON.

# REST API - SQL Repository Implementation

• Objective: To connect the REST API with a RDBMS and perform database operations instead of relying on an in-memory ArrayList.

• Initially, the respective JDBC code has been implemented in the Constructor section.

• All the code modifications were done completely in the Repository file itself and configured the respective JDBC operations.

• For the Read operations utilized statement and result set to operate around.

• For the manipulations, utilized Prepared Statement itself.

• @Consumes annotation is used to accept the incoming POST request with the media type mentioned in the annotation section.

# REST API - @PUT Implementation

• For updating the data in the database, we can perform using the PUT method it is more similar to POST itself.

• For implementing @PUT try to implement the same way that was implemented for @POST but just the change the SQL query as well as the preparedstatement order.

# REST API - @DELETE Implementation

• For deleting a record, follow the same pattern of extracting the employee id from through the get method and then verify whether it is present or not.

• If it is retrieved follow the same pattern as with @PUT method write the SQL query and execute it parallely as the same way for @DELETE operation.

# REST API - SPRING Implementation

• I had created a spring starter project with the basic configurations saying as the name of the project, in the modules section do select spring web, spring data jpa(to interact with the database) and then create the project.

• Create the respective files to implement a connection between the database and the backend.

    1. Employee.java                    (A POJO class file that holds all the respective data)
    2. EmployeeResource.java            (A entity which is exposed by the API through its implementation)
    3. EmployeeRepository.java          (A Repository file that holds the connection to the database)
    4. application.properties           (A file where all the respective database credentials are stored)

• Annotations in Spring are used to provide instructions and configuration information to the Spring Framework. They help Spring identify classes, map HTTP requests, manage object dependencies and interact with databases.

• Some of the key annotations in SPRING Framework are provided below:

    1. @RestController - used to identify a Java class as a REST controller. It tells Spring that the class is responsible for handling incoming HTTP requests and returning responses directly to the client, usually in JSON format.
    
    2. @RequestMapping - used to map a particular URL path to a controller class or a controller method. Whenever a client sends a request to the specified URL with a matching HTTP method, Spring identifies the corresponding method and executes it. It can handle 
    any kind of HTTP methods(not restricted to one method).

    3. @Autowired - used for Dependency Injection. It instructs Spring to automatically provide an object of the required type to another class, instead of requiring the developer to manually create that object using the new keyword.
        
        • Dependency Injection - A technique where an external framework (Spring) provides the required objects instead of the class creating them itself using 'new' keyword. 

    4. @Entity - used to identify a Java class as an entity that can be mapped to a database table. The objects of this class represent records that can be stored and retrieved from a database.

    5. @Table - used to specify the database table associated with an entity class. It allows you to explicitly mention the table name instead of relying on the default table.

    6. @Id - used to identify the primary key field of an entity class.

• CrudRepository - It is a Spring Data interface that provides methods to perform basic database operations without requiring us to write SQL queries manually for every operation.

# ORM - OBJECT RELATIONAL MAPPING

• ORM (Object Relational Mapping) is a programming technique that connects Java objects with relational database tables. 

• It allows developers to perform database operations using Java objects rather than manually writing JDBC code and SQL queries for every operation.