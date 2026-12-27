# Introduction

Fundamentals [Client-Server Architecture]

• Client - Is a user or system that request a specific resource or service from another entity known as Server.
• Internet - Is a global communication system that links together thousands of individual networks. It allows exchange of information between two or more computers on a network.
• Server - Is responsible to process a single request or more than one request at a time.
• Web Server - Software program or server computer equipped to offer World Wide Web access.

• There are two types of responses:-
    • Static Response - A response that is fixed irrespective of the users that are using the webpage.
    • Dynamic Response - A repsonse that is flexible and showcase dynamic results for multiple users accordingly on the webpage.

# Servlets

• Servelts are defined as software program that are residing on the server machine which handles the incoming HTTPS requests to server.
• They are used to generate dynamic responses to the client request.

<img width="743" height="356" alt="Screenshot 2026-11-05 130220" src="https://github.com/user-attachments/assets/8b3feb25-9cd8-450d-8cb1-c6dbdca843ed" />

• Usually, for Java programs holds a main() method such that the JVM can access it run the program but for Servlets there is no requirement for the main() method since the servlet container within the server will execute the Servlet program.

• The server that holds the Servlet Container and is responsible for executing the Servlet Programs is known as "Apache TomCat" Server.

## From here the entire implementation is done in Eclipse IDE JEE Version.

# Static Web Page

    • Install Apache Tom Cat Server with the latest version on your local machine.
    • Click on New, Select Dynamic Web Project.
    • Select the Apache Tom Cat Server that is installed on your machine.
    • While Confguring the project, you shall have a content Directory which utilize the path that is present or replace it with "WebApp".
    • Then from the Package Explorer Navigate to the WebApp folder, Right Click upon it.
    • Select New and then select HTML file, name it as index.html
    • In the HTML file, you shall create a marquee tag and then save it.
    • Right Click on the HTML file and then run it through the Server it shall redirect you to the webpage running on that Server.
    • After the respective checks are done, dont forget to stop the server as it shouldn't perform any conflicts to the upcoming        WebApplication that to be runned on the server.

# Dynamic Web Page

    • Create a Project known as Dynamic Web Page and then configure it with the content directory.
    • Build a HTML file that includes a form that holds a username, city and sign in button.
    • Using Servlet when a user clicks Sign in then it should dynamically produce the output.
    • In order to perform like the above point, hover to src and create a servlet program that handles only POST request.
    • Take a reference of the Program from the source code.

# Servlet Life Cycle

    • A Servlet Life Cycle does hold various methods to perform its operation.
    • A very first thing is that, An object will be created internally for the class by the Servlet Container itself.
    • The LifeCycle holds three crucial methods, they are init(), service(), destroy()
        • First, the class will be loaded and then instantiated.
        • Second, the init() method will be executed by the Servlet Container internally and whatever the initializations that need to be done for the data will be performed and included in this method. This method will be called only once.
        • Third, Any kind of request from the client that reaches the server will execute the service() logic it can execute multiple number of times.
        • Fourth, It is similar to a normal Java Program once the program is executed the JVM will shut down and which is exacty similar to the Servlet, as well as the Server or the Servlet Container will shut down. This method will be called only once.
    • Each thread is associated to each client request for the service() to perform its operation.

# doGet & doPost

    • doGet is the method where in once the user submit the details the respective details will be seen on the url of the server.
    • In the form tag if there is no method mentioned then by default it is confirmed as doGet request.
    • doPost is the method where in once the user submit the details the respective details will be not available on the screen and are hidden. 

• It is not recommended to include the HTML tags using the PrintWriter class within the Servlet Program itself, Since the Servlet is used to be the controller of the code and the logic but not the viewing part of the WebPage.

• Usually, In a Normal Servlet Program you can include the respective HTML through PrintWriter class to dynamically showcase the name or information provided by the user on the webpage. But on the other hand including the HTML tags in the servlet program is not much recommended.

• To avoid this discrepancy, there enters the concept entitled as "JSP" Java Server Pages.

# Request Dispatching

    • It is the process of dispatching the request recevied from one servlet program to another servlet program.
    • A client sends an request through HTTP protocol to the server and the server which handles the servlet program, accepts it and    then disptaches it to the consecutive servlet program and then the response is sent back to the client.
    • There are two kinds of request dispatch either through "Forward" or "Include".
        1. Forward : A request that is being routed from the client to a Servlet and then it is dispatched to the second servlet through the forward dispatch mechanism and the second servlet response is provided to the client.
        2. Include : A request that is being routed from the client to a Servlet and then it is dispatched to the second servlet but the response from the second servlet is sent back to the first servlet and then the response is sent back to the client through the include dispatch mechanism.

# Session

    • Until now we had seen dispatching request from one servlet to another servlet but incase there need to be data dispatching from servlet to another servlet. How is that possible?
    • "SESSION", this comes in place, using this we can even dispatch data from one servlet to another servlet.
    • The respective implementation steps are below:-

        1. Create a sample frontend page with a sample form that holds your name, city and sign up button.
        2. Head to the First Servlet Program.
        3. Get the requests in your servlet by the getParameter() and store it in String.
        4. Create a HttpSession local variable, that holds the request with the Session.(request.getSession()).
        5. Using the local variable, set the attributes such as the data that need to be dispatched over the servlets.
        6. Head to the Second Servlet Program.
        7. Create a HttpSession local variable, that states the server to not create an another Session rather than use the session that was created earlier in the First Servlet program.
        8. Get the Attribute data from the respective first Servlet and then utilize it in the Second Servlet.
    
    Note: Mostly, We do observe webpages showcasing Session Timeout. In order to perform it there is a method that will be showcasing it for us as the session.setLastInactiveMaxInterval(<time in seconds>);
    • This method ensure the time in seconds set to 0 or less than 0 indicates that the session shouldn't perform any kind of timeout.
    • The integer value that need to be entered in the interval method is seconds.

# Registration Page

    • Here is the small implementation of the entire end-to-end process from the User:Entry-Servlet-Database.
    • User:Entry - Created a html file that holds a simple Form Details with a Sign Up Button to redirect.
    • Servlet - Created a servlet that was integrated by handling the parameter requests from the users and storing it in the database.
    • Database - It stores the data recevied from the user at front-end to the tables at backend.

# JSP (Java Server Pages)

    • It is defined as a combination of handling the features and capabilites of both HTML and Servlet within it and can perform dynamic responsiveness.
    • Initially, By using PrintWriter class we are able to display the respective HTML client side integrated within the servlet program itself. This kind of approach is not a recommended approach since over the time when the amount of backend servlet logic and also the respective frontend visualization will become huge and would be difficult to handle it.
    • HTML is a static responsive language to present, to overcome it and perform the respective dynamic responsiveness we will use,

    • JSP is utilised to ensure both the servlet program and the the dynamic responses to the client will occur accurately.

    • There may be a question stating that, dont include the HTML tags in Servlet Program but Perform Servlet Program logic in JSP where in JSP performs the features of both HTML and Servlet. Why this way?

    • Integrating a static web page response in a Servlet Program wouldn't be efficient to perform rather than integrating a dynamic response with the Servlet Program in JSP.

    • Some Key Fundamentals of JSP that is required to understand and build the Servlet Program in it are listed below:-

        1. Scriptlet Tag :- Used to write Java code or business logic inside a JSP page. The code written is translated into the       jspService() method of the generated servlet.
            
            --> It is denoted by <% ... %> 

        2. Declaration Tag :- Used to declare variables and methods at the servlet class level. Variables declared here become instance variables. They are declared outside the jspService() method.

            --> It is denoted by <%! ... %>

        3. Directive Tag :- Provides instructions to the JSP container regarding how the JSP page should be processed. There are three main directives:

            1. Page	    Defines page-level configurations and imports Java packages
            2. Include	Includes another file during translation
            3. Taglib	Declares a tag library

            --> It is denoted by <%@ ... %>
    
        4. Expression Tag :- Used to evaluate an expression and print its result directly to the response. You don't need to write out.println() inside an expression tag.

            --> It is denoted by <%= ... %>

    • Differences between Servlet & JSP

        Servlet
            • It is written in Java.
            • The code is directly compiled by the Servlet Container.
            • Here we shall declare classes, objects and incase if you want to print get the PrintWriter etc.
            • Any change performed in the code, does require re-deployment upon the server.

        Java Server Pages
            • It is written in HTML.
            • The Servlet Code written using tags are not direcly compiled rather, first the code within the tags are converted into Servlet Program and then being executed by the Servlet Container.
            • Everything are in the format of implict objects in the JSP.
            • Any change performed in the code, doesn't require re-deployment due to the advantage of HTML in it.

# MVC (Model View Controller)

    • In the earlier phase, where a respective Registration Page was developed and deployed that holds all the respective code related to the Database Connectivity and operations that are performed at database end and also the respective Handling requests done within a single Code file.
    • This kind of approach is not a suitable one, as once a huge application is built completely then the code base wouldn't be that appropriate to handle.
    
    • The concept of MVC comes in place over here,

        1. MODEL - It is responsible for all the database connectivty code and also the operations such as fetch, delete, update, insert within this module. It holds JDBC.
        2. VIEW -  It is responsible for displaying the data and taking user input. It holds either JSP or HTML.
        3. CONTROLLER - It is responsible for managing the user inputs and updating the model. It acts a middle man between the model and the view modules. It holds Servlets.

    Note: Model and View modules cannot interact directly, With the help of Controller itself they can connect and interact about the operations.

    <img width="1190" height="612" alt="Screenshot 2026-12-27 132239" src="https://github.com/user-attachments/assets/64656683-92af-4db9-825a-922c3bef405b" />
