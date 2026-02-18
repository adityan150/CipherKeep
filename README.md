# CipherKeep : Secure Secret Management System

This project focuses on building a **Secure Secret Management System** using **Java** and **Spring Boot**. The system provides robust features for managing sensitive data (secrets) with an emphasis on security, version control, access control, and detailed audit trails.

## Features

1. **Encryption and Decryption**
    - Secure storage of secrets with encryption.
    - Authorized decryption for permitted users.

2. **Role-Based Access Control (RBAC)**
    - Granular access control with roles:
        - **Admin**: Full access to manage secrets, users, and audit controls.
        - **Owner**: Owns specific secrets and assigns permissions to other users.
        - **User**: Accesses secrets based on permissions granted.

3. **CRUD Operations**
    - Create, Read, Update, and Delete secrets via REST APIs.

4. **Version Control**
    - Maintain up to 10 versions of a secret.
    - Archive older versions for audit and recovery.

5. **Pagination, Search, and Sorting**
    - Efficient listing of secrets with pagination.
    - Search secrets based on metadata.
    - Sort secrets by attributes like creation date or modification date.

6. **Audit Trail**
    - Detailed logs of all operations on secrets.
    - Ensure logs encrypt sensitive data.

7. **Re-encryption Cron Job**
    - Automatically re-encrypt secrets older than 10 days.


## Prerequisites

1. **Java 17**
2. **Maven**
3. **Docker**

## Getting Started

1. Clone the repository

2. Build the jar
    ```
    mvn clean package -DskipTests
    ```


3. Run docker compose up
    ```
    docker compose up --build
    ```

4. Access Swagger API documentation:
   ```
   http://localhost:8080/swagger-ui/index.html
   ```

5. Stop by running docker compose down
    ```
    docker compose down
    ```

## Project Structure

- `controller`: Handles REST API endpoints.
- `service`: Contains business logic.
- `repository`: Handles database interactions.
- `entity`: Contains entity classes for database tables.
- `config`: Configurations for security, encryption, and application settings.

## Future Enhancements

1. Add support for external secret stores (e.g., AWS Secrets Manager, Azure Key Vault).
2. Enhance reporting with analytics dashboards.
3. Implement secret expiration and notifications.
