# Introduction

• Initial days, there has been traditional approach where in verbose JDBC code has been written to connect to a database and perform CRUD operations.

• To avoid the verbose code for performing operations, there comes a concept known as,

# HIBERNATE

• Hibernate is an ORM tool which is used to map Java objects to the relational database tables and perform respective CRUD operations.

• Suppose you create a POJO class that holds data and attributes, that respective POJO class need to be mapped as a database table.
    
• The attributes mentioned will be reflected as the column names in the database table.

• The objects created will be the set of records in the table.

# Hibernate - Implementation

## INSERT

• Assume you have a object created,

    Employee emp = new Employee();
      emp.setId(101);
      emp.setName("Abhinay");
      emp.setAge(23); 

• In order to store this object within the database by using Hibernate, you need a method called as save().

• To ensure that the resepctive save() need to be implemented we shall hold a session to perform it. A Session is an interface.

    Session session = null;

    session.save(emp);

• For handling a session or utlising it we shall need a SessionFactory to initialise the session. A SessionFactory is an interface.

    SessionFactory factory = null;

    Session session = factory.openSession();

    session.save(emp);

• With the help of any configuration itself, we shall be able to connect to a database. A Configuration is a class and an object can be created. This config helps us to a build a session factory to start a session.

    Configuration config = new Configuration();
    config.configure();

    SessionFactory factory = config.buildSessionFactory();

    Session session = factory.openSession();

    session.save(emp);

• Here the save() has been deprecated by the Hibernate and a replacement to it is the persistent() method.

    Configuration config = new Configuration();
    config.configure();

    SessionFactory factory = config.buildSessionFactory();

    Session session = factory.openSession();

    session.persistent(emp);

• The asset is ready for performing operations in a database but the respective connection details aren't set up to connect to a database.

• In order to connect to a database we shall need to create a file called as hibernate.cfg.xml. By using the respective XML try to present all the required fields of the database connection details to establish a connection.

    <session-factory>
        <property name="hiberanate.connection.driver_class></property>
        <property name="hiberanate.connection.url></property>
        <property name="hiberanate.connection.username></property>
        <property name="hiberanate.connection.password></property>
    </session-factory>

• Once the respective connection details are configured, there need to the a configuration set up for the annotated class for the control to identify the respective class as a table.

    Configuration config = new Configuration();
    config.addAnnotatedClass(com.abhinay.Employee.class);
    config.configure();

• Here, config.configure() handles us the hiberante.cfg.xml, incase in future if the filename is modified or any new name is given then in the configure() it needs to be mentioned.

    - Suppose let us take that the name of the file is hibernate1.cfg.xml, then it needs to be

        config.configure("hibernate1.cfg.xml");

• For all the respective operations performed through Hibernate for interacting with database, Transaction is something integrated with each of the thing.

• Transcation needs to be present in the code as well.

    Configuration config = new Configuration();
    config.addAnnotatedClass(com.abhinay.Employee.class);
    config.configure();

    SessionFactory factory = config.buildSessionFactory();
    Session session = factory.openSession();

    Transaction transaction = session.beginTransaction();

    session.persist(emp);

    transaction.commit();

• If the table is not created in the database then we have a method where in we can create the table and perform the operations as well through Hibernate.

    <property name = "hibernate.hbm2ddl.auto>create</property>
    <property name = "hibernate.hbm2ddl.auto>update</property>

    - If you use create, then the table will be created every time, when the code has run.
    - If you use udpate, then the table will not be created every time, when the code has run.

## FETCH

• In order to perform fetch the data, all you can do is that perform the session.find();

• You dont need a transaction as well over here.

    session.find(Employee.class, 101);

• There are two types of fetching here:-

        1. Lazy Fetching - It is a type of fetching strategy using through byId(Employee.class).getReference(101) this will execute a query when the data is being printed.

        2. Eager Fetching - It is a type of fetching strategy using through .find(Employee.class,103) this will execute a query even though the data is not being printed.

## UPDATE (UPSERT)

• In order to update the data we can perform by using the transaction and the session.

• The query will execute to update the record, incase the record is not found then it will insert the data.

    Transaction transaction = session.beginTransaction();
    session.merge(emp);
  	transaction.commit();

## DELETE

• In order to delete the data, we can perform by fetching the object and removing it.

    Transaction transaction = session.beginTransaction();

    Employee emp = session.find(Employee.class, 124);

    session.remove(emp);
  	transaction.commit();

• In order to change the column name and create new tables then, you can use @Table(name="")

• By the help of @Column(name=""), we can change the column name as well.

• Key Note: 

    @Entity
        - Marks a Java class as a persistent entity.
        - Default entity name is the Java class's simple name.
        - Can be overridden using the name attribute.
        - Entity name is used in JPQL queries. (If overriden such as @Entity(name="")) 

    @Table
        - Specifies the database table to which the entity is mapped.
        - If not specified, the table name is derived from the entity class name using the naming strategy.
        - Can be overridden using name. @Table(name="")
