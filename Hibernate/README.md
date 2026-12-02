# Hibernate Projects

## 📌 About Hibernate

Hibernate is a Java-based ORM (Object Relational Mapping) framework used to simplify database operations.

It maps Java objects to database tables and reduces repetitive JDBC code.

This repository contains my Hibernate learning projects and practical implementations.

## 🛠️ Technologies Used

- Java
- Hibernate ORM
- JDBC
- MySQL
- Maven
- Eclipse IDE
- XML
- Java Annotations



## ⚙️ Requirements & Setup

Before working with Hibernate, make sure the following software is installed:

1. Java JDK
2. Eclipse IDE / IntelliJ IDEA
3. MySQL Server
4. Maven
5. Required Hibernate dependencies

## 📦 Maven Configuration

### 1. Maven Local Repository (.m2)

Maven maintains a local repository on the developer's machine to store downloaded dependencies and JAR files.

Default location:

```text
C:\Users\YourUsername\.m2\repository
```

Whenever we add a dependency in `pom.xml`, Maven checks whether the required dependency is already available in the local repository.

### 2. Maven Dependency Resolution Process

Maven follows a specific process to download and manage project dependencies.

**Step-by-step process:**

1. First, Maven checks the required dependency in the Local Repository (`.m2/repository`).
2. If the dependency is available locally, Maven uses it directly.
3. If the dependency is not available locally, Maven searches in the configured remote repositories.
4. By default, Maven uses the **Maven Central Repository** to download dependencies.
5. After downloading, Maven stores the dependency in the local `.m2/repository` for future use.

**Dependency Flow:**

```text
       pom.xml
          |
          v
   Local Repository
      (.m2)
          |
     Dependency
      Available?
       /     \
     YES      NO
      |        |
      v        v
  Use Local   Remote Repository
     JAR            |
                    v
              Maven Central
                    |
                    v
             Download JAR
                    |
                    v
             Store in .m2
```



**Note:** Maven Central is a public repository for Java libraries and dependencies. It is not Google Search. Google can help us find dependency information, but Maven downloads dependencies from configured repositories.

### 3. Maven Proxy Configuration (If Required)

If you are working behind a corporate proxy or restricted network, Maven may not be able to download dependencies directly.

In that case, configure the proxy in the Maven `settings.xml` file.

Default file location:

```text
C:\Users\YourUsername\.m2\settings.xml
```

Example proxy configuration:

```xml
<settings>
    <proxies>
        <proxy>
            <id>corporate-proxy</id>
            <active>true</active>
            <protocol>http</protocol>
            <host>proxy.example.com</host>
            <port>808</port>
            <nonProxyHosts>localhost|127.0.0.1</nonProxyHosts>
        </proxy>
    </proxies>
</settings>
```

Steps:
1. Open the `.m2` folder.
2. Create or open `settings.xml`.
3. Configure the proxy details inside the `<proxies>` section.
4. Save the file.
5. Reload the Maven project.

**Note:** Replace the proxy host and port with the details provided by your organization. If you are using a normal internet connection without a proxy, this configuration is generally not required.

## 🔄 Hibernate Mapping Approaches

Hibernate supports two commonly used approaches for mapping Java classes with database tables.

### Approach 1: XML-Based Mapping

In this approach, mapping information is maintained in XML files instead of annotations.

Steps:
1. Create a Java POJO class.
2. Create an XML mapping file (`.hbm.xml`).
3. Configure database properties in `hibernate.cfg.xml`.
4. Register the mapping resource.
5. Create SessionFactory and perform database operations.

Example:

```xml
<hibernate-configuration>
    <session-factory>
        <mapping resource="com/model/Product.hbm.xml"/>
    </session-factory>
</hibernate-configuration>
```

### Approach 2: Annotation-Based Mapping

In this approach, mapping information is defined directly inside Java model/entity classes using annotations.

Common annotations:

- `@Entity` - Marks a class as an entity.
- `@Table` - Specifies the database table name.
- `@Id` - Defines the primary key.
- `@GeneratedValue` - Defines primary key generation strategy.
- `@Column` - Specifies column details.
- `@Transient` - Excludes a field from persistent mapping.

Example:

```java
@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int pid;

    @Column(name = "pname")
    private String pname;

    private double price;
}
```

Register the annotated class in `hibernate.cfg.xml`:

```xml
<hibernate-configuration>
    <session-factory>
        <mapping class="com.model.Product"/>
    </session-factory>
</hibernate-configuration>
```

**Difference:**

- XML-Based Mapping: Mapping information is maintained in separate XML files.
- Annotation-Based Mapping: Mapping information is maintained directly inside Java entity classes.

## 🗄️ Database Configuration

Hibernate database configuration is generally maintained in `hibernate.cfg.xml`.

Important properties:

- JDBC Driver Class
- Database URL
- Database Username
- Database Password
- Hibernate Dialect
- Hibernate Show SQL
- Hibernate DDL Auto

Example:

```xml
<property name="hibernate.connection.driver_class">
    com.mysql.cj.jdbc.Driver
</property>

<property name="hibernate.connection.url">
    jdbc:mysql://localhost:3306/hibernate_db
</property>

<property name="hibernate.connection.username">
    root
</property>

<property name="hibernate.connection.password">
    your_password
</property>

<property name="hibernate.show_sql">true</property>

<property name="hibernate.hbm2ddl.auto">update</property>
```

**Note:** Configure your database credentials locally. Never upload actual passwords to GitHub.

## 📚 Concepts Covered

- Introduction to Hibernate
- ORM Architecture
- Hibernate Configuration
- Maven Dependencies
- Maven Local Repository (.m2)
- Maven Central Repository
- Maven Proxy Configuration
- Hibernate Architecture
- SessionFactory
- Session
- Transaction Management
- POJO Classes
- XML-Based Mapping
- Annotation-Based Mapping
- Entity Mapping
- CRUD Operations
- Hibernate Query Language (HQL)
- Database Connectivity

## 🚀 How to Run

1. Clone the repository.
2. Import the required project into Eclipse or IntelliJ IDEA.
3. Configure Maven dependencies through `pom.xml`.
4. Configure proxy settings if required.
5. Create the required MySQL database.
6. Update database credentials in `hibernate.cfg.xml`.
7. Verify entity mappings.
8. Reload Maven dependencies.
9. Run the main Java class.

## 🎯 Learning Objective

The objective of these projects is to understand Hibernate ORM, Maven dependency management, database connectivity, mapping approaches, and practical implementation of database operations using Java.

## 👨‍💻 Author

**Pankaj Kumar Sah**

GitHub: https://github.com/pankajsahcse