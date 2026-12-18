# Product Management Web Application

A full-stack Product Management Web Application developed using **React.js** for the frontend and **Spring Boot** for the backend. The application provides user authentication and complete product CRUD operations through REST APIs.

## 1. Project Overview

This application allows authenticated users to manage products through an interactive web interface.

Users must log in before accessing the application features.

## 2. Features

- User Login and Authentication
- Protected Routes
- Home Page
- Product Management
- View All Products
- View Product Details
- Add New Product
- Update Existing Product
- Delete Product
- React Router Navigation
- REST API Integration
- Spring Security Basic Authentication
- CORS Configuration

## 3. Technologies Used

### Frontend
- React.js
- JavaScript (ES6+)
- HTML5
- CSS3
- Tailwind CSS
- Axios
- React Router DOM
- Vite

### Backend
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- REST API

### Database
- MySQL 

### Development Tools
- Visual Studio Code
- Eclipse / Spring Tool Suite
- Postman
- Git and GitHub
- Node.js and npm

## 4. Login Credentials

For the current development configuration:

| Field | Value |
|---|---|
| Username | admin |
| Password | admin123 |

**Note:** These are development credentials configured in Spring Boot's `application.properties`. Change them before deploying the application.

## 5. System Requirements

- Java JDK 17 or compatible version required by the backend
- Node.js (LTS version)
- npm
- MySQL (if using MySQL database)
- Visual Studio Code or another code editor
- Eclipse / STS for Spring Boot
- Postman (optional, for API testing)
- Git (optional)

## 6. Project Setup

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Frontend Setup

Navigate to the React project directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the React application:

```bash
npm run dev
```

Frontend URL:

```text
http://localhost:5173
```

### Step 3: Backend Setup

1. Open the Spring Boot project in Eclipse or STS.
2. Configure the database connection in `application.properties` if using MySQL.
3. Make sure the Spring Security configuration is present.
4. Run the Spring Boot application.

Backend URL:

```text
http://localhost:9090
```

## 7. Backend Configuration

Example `application.properties`:

```properties
server.port=9090

spring.security.user.name=admin
spring.security.user.password=admin123
```

Configure your database properties separately if your backend uses MySQL.

## 8. REST API Endpoints

Base URL:

```text
http://localhost:9090/product
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/getproducts` | Get all products |
| POST | `/addproduct` | Add a new product |
| PUT | `/updateproducts/{pid}` | Update product |
| DELETE | `/delete/{pid}` | Delete product |

All product endpoints require authentication.

## 9. Frontend Folder Structure

```text
src/
│
├── components/
│   ├── Login.jsx
│   └── MyNavbar.jsx
│
├── pages/
│   ├── Home.jsx
│   ├── Product.jsx
│   ├── About.jsx
│   ├── Form.jsx
│   └── EditForm.jsx
│
├── services/
│   └── ProductServices.js
│
├── App.jsx
├── main.jsx
└── index.css
```

## 10. Authentication Flow

1. User opens the application.
2. Login page is displayed.
3. User enters username and password.
4. React sends credentials to the protected Spring Boot API.
5. Spring Security validates the credentials.
6. On successful authentication, the user is redirected to the Home page.
7. Authenticated users can access product management features.

## 11. Important Notes

- Frontend and backend must be running simultaneously.
- Backend API URL must match the URL configured in `ProductServices.js`.
- CORS must allow the React frontend origin.
- Spring Security protects backend API endpoints.
- React protected routes control frontend navigation; they do not replace backend security.
- The current Basic Authentication and sessionStorage implementation is intended for learning and development. Use HTTPS and a more secure authentication design before production deployment.

## 12. Future Enhancements

- User Registration
- Role-Based Authentication
- JWT Authentication
- Search and Filter Products
- Pagination
- Product Image Upload
- Dashboard and Reports

---

**Developed as a Full-Stack Product Management Web Application using React.js and Spring Boot.**