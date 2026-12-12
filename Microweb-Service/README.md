# Microservices (Product & Category)

## 1. Database Setup

### Category Database

```sql
CREATE DATABASE categorydb;
USE categorydb;

CREATE TABLE mycategory (
    cid INT PRIMARY KEY,
    cname VARCHAR(100),
    cdesc VARCHAR(255)
);

INSERT INTO mycategory VALUES
(1, 'Electronics', 'Electronic Products'),
(2, 'Clothing', 'Clothing Products'),
(3, 'Books', 'Educational Books');
```

### Product Database

```sql
CREATE DATABASE productdb;
USE productdb;

CREATE TABLE myproduct (
    pid INT PRIMARY KEY,
    pname VARCHAR(100),
    qty INT,
    price DOUBLE,
    mfgdate DATE,
    cid INT
);

INSERT INTO myproduct VALUES
(101, 'Laptop', 10, 55000, '2026-01-10', 1),
(102, 'Mobile', 20, 25000, '2026-02-15', 1),
(103, 'T-Shirt', 50, 599, '2026-03-01', 2);
```

## 2. Execution Order

1. Create both databases and tables in MySQL.
2. Configure database credentials in both `application.properties` files.
3. Run `CategoryServiceApplication.java`.
4. Run `ProductServiceApplication.java`.


## Execution Order:
1. Category Microservice run karo.
2. Product Microservice run karo.
3. Browser/Postman mein API URLs test karo.

## 3. API URLs

**Category Microservice**
```text
http://localhost:9191/category/101
http://localhost:9191/categoryproduct/101
```

**Product Microservice**
```text
http://localhost:9090/products/category/101
```

## 4. Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API


