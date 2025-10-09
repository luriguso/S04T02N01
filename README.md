# CRUD exercise with H2

## 📄 Description

This project is a **CRUD (Create, Read, Update, Delete) API** built with **Spring Boot** and an **H2 in-memory database**.  
It manages a simple entity called **Fruit**, which includes basic attributes such as name and quantity (in kilos).

The application follows the **MVC (Model–View–Controller)** pattern and uses **Spring Data JPA** for database persistence.  
It also includes a **Global Exception Handler** to manage errors in a centralized and consistent way, following good API design practices.

---

## 💻 Technologies Used

- **Java 21**
- **Spring Boot** (latest stable version)
    - Spring Web
    - Spring Data JPA
    - Spring Boot DevTools
- **H2 Database** (in-memory)
- **Maven** (dependency management)
- **Lombok** (for boilerplate code reduction)
- **Jakarta Persistence API (JPA)**
- **ResponseEntity** for standardized API responses

---

## 📋 Requirements

Before running the project, ensure you have the following installed:

- **Java JDK 21**
- **Maven 3.8+**
- **An IDE** such as IntelliJ IDEA, Eclipse, or VS Code
- **Internet connection** (to download dependencies)

---

## 🛠️ Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/luriguso/S04T02N01.git
   ```

2. **Navigate into the project directory:**
   ```bash
   cd S04T02N01
   ```

3. **Build the project with Maven:**
   ```bash
   mvn clean install
   ```

---

## ▶️ Execution

1. **Run the Spring Boot application:**
   ```bash
   mvn spring-boot:run
   ```

2. The application will start at:  
   👉 [http://localhost:8080](http://localhost:8080)

3. **Available Endpoints:**

   | HTTP Method | Endpoint | Description |
      |--------------|-----------|-------------|
   | **POST** | `/fruit/add` | Adds a new fruit |
   | **PUT** | `/fruit/update/{id}` | Updates an existing fruit |
   | **DELETE** | `/fruit/delete/{id}` | Deletes a fruit by ID |
   | **GET** | `/fruit/getOne/{id}` | Retrieves a single fruit by ID |
   | **GET** | `/fruit/getAll` | Retrieves all fruits |

4. **H2 Database Console:**  
   Access the in-memory database via:  
   👉 [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
    - **JDBC URL:** `jdbc:h2:mem:testdb`
    - **User:** `sa`
    - **Password:** *(leave empty)*

---

## 🌐 Deployment

To deploy this project in a production environment:

1. Replace the H2 configuration with a persistent database (e.g., MySQL or PostgreSQL) by updating `application.properties`.
2. Build a production JAR:
   ```bash
   mvn clean package
   ```
3. Run the generated JAR file:
   ```bash
   java -jar target/S04T02N01-0.0.1-SNAPSHOT.jar
   ```

---

## ⚙️ Package Structure

```
cat.itacademy.s04.t02.n01
│
├── controllers        # REST controllers (e.g. FruitController)
├── model              # JPA entity classes (e.g. Fruit)
├── repository         # JPA repositories (e.g. FruitRepository)
├── services           # Service layer logic (e.g. FruitService)
└── exception          # Global exception handling
```

---

## ⚠️ Important

This exercise emphasizes:
- Correct usage of **HTTP status codes** and **ResponseEntity** in REST APIs.
- Centralized error handling using **GlobalExceptionHandler**.
- Clean architecture following **Spring Boot best practices**.

---

# 🤝 CONTRIBUTIONS
Contributions are welcome! Follow these steps:

1️⃣ Fork the repository
2️⃣ Create a feature branch:

bash
Copiar
Editar
git checkout -b feature/YourFeature
3️⃣ Commit your changes:

bash
Copiar
Editar
git commit -m "Add feature: Custom runtime annotations"
4️⃣ Push to your fork:

bash
Copiar
Editar
git push origin feature/YourFeature
5️⃣ Open a Pull Request

