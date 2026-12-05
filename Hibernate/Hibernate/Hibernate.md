# Introduction

• Initial days, there has been traditional approach where in verbose JDBC code has been written to connect to a database and perform CRUD operations.

• To avoid the verbose code for performing operations, there comes a concept known as,

# HIBERNATE

• Hibernate is an ORM tool which is used to map Java objects to the relational database tables and perform respective CRUD operations.

• Suppose you create a POJO class that holds data and attributes, that respective POJO class need to be mapped as a database table.
    
• The attributes mentioned will be reflected as the column names in the database table.

• The objects created will be the set of records in the table.

# Hibernate - Implementation

• Assume you have a object created,

    • 

• In order to perform operations with the database by using Hibernate, you need a session.

    • Session session = null;

• For handling a session or utlising it we shall need a 