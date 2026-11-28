
# SpringEcom - Full Stack E-Commerce Application

A full-stack E-Commerce application developed using React, Spring Boot, and PostgreSQL. The application allows users to browse products, search products, and manage product information.

## 🚀 Technologies Used

### Frontend
- React.js
- JavaScript
- HTML
- CSS
- Bootstrap
- Axios

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- REST APIs
- Maven

### Database
- PostgreSQL

### Tools
- VS Code
- Eclipse IDE
- Postman
- Git and GitHub

## 📂 Project Structure

```text
SpringEcom/
│
├── frontend/
│   ├── src/
│   ├── public/
│   └── package.json
│
├── backend/
│   ├── src/
│   └── pom.xml
│
├── .gitignore
└── README.md
```

## ✨ Features

- Add new products
- View all products
- View product details by ID
- Delete products
- Search products by name, brand, category, and description
- Upload product images
- REST API integration between React and Spring Boot
- PostgreSQL database integration

## ⚙️ Installation and Setup

### 1. Clone the repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
cd SpringEcom
```

### 2. Backend Setup

- Open the backend folder in Eclipse or your preferred Java IDE.
- Configure PostgreSQL database credentials.
- Run the Spring Boot application.

Backend URL:

```text
http://localhost:8080
```

### 3. Frontend Setup

Open a terminal inside the frontend folder:

```bash
cd frontend
npm install
npm run dev
```

Use the command supported by your package.json scripts if your project uses a different React setup.

### 4. Database Configuration

Configure your PostgreSQL database connection in:

```text
backend/src/main/resources/application.properties
```

Update the database URL, username, and password.

## 🔗 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/products | Get all products |
| GET | /api/product/{id} | Get product by ID |
| POST | /api/product | Add a product |
| DELETE | /api/product/{id} | Delete a product |
| GET | /api/products/search?keyword=value | Search products |

## 👨‍💻 Author

Kishore Batchala

GitHub: [YOUR_GITHUB_PROFILE_URL](https://github.com/Kishorbatchala)
