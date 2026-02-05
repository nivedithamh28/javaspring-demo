# Simple Java Backend Application

This is a simple Java backend application built with Spring Boot. It manages a collection of items with a RESTful API and an in-memory database.

## Prerequisites

- Java 21
- Maven

## How to Run

1.  **Clone the repository** (if applicable) or navigate to the project directory.

2.  **Build the application:**

    ```bash
    mvn clean install
    ```

3.  **Run the application:**

    ```bash
    mvn spring-boot:run
    ```

    Or run the JAR file after build:

    ```bash
    java -jar target/demo-0.0.1-SNAPSHOT.jar
    ```

## Usage

Once the application is running, you can access the following:

-   **Frontend Demo:** [http://localhost:8080](http://localhost:8080)
-   **API Endpoints:**
    -   `GET /api/items`: List all items
    -   `POST /api/items`: Add a new item
    -   `GET /api/items/{id}`: Get an item by ID
    -   `PUT /api/items/{id}`: Update an item
    -   `DELETE /api/items/{id}`: Delete an item

## API Examples

**Add an Item:**

```bash
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Laptop",
    "description": "High performance laptop",
    "price": 999.99
  }'
```

**Get All Items:**

```bash
curl http://localhost:8080/api/items
```

**Update an Item:**

```bash
curl -X PUT http://localhost:8080/api/items/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Gaming Laptop",
    "description": "Updated description",
    "price": 1200.50
  }'
```

**Delete an Item:**

```bash
curl -X DELETE http://localhost:8080/api/items/1
```

## Hosting

Since this uses an in-memory database (ArrayList), all data will be lost when the application restarts. For a production environment, you would typically connect this to a database like PostgreSQL or MySQL.

To deploy this application, you can use services like:
-   **Render / Railway / Heroku:** Great for Java Spring Boot apps. You will need to build the Docker image or use their native buildpacks.
