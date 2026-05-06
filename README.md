# GoChat Backend (Java)

The GoChat backend is a robust Java Web Application that handles user authentication, data persistence, and real-time communication via WebSockets.

## ⚙️ Features

- **Hibernate ORM**: Efficient database management and object-relational mapping.
- **RESTful Endpoints**: Dedicated controllers for Sign In, Sign Up, and data loading.
- **Real-time Engine**: WebSocket implementation for instant message broadcasting.
- **Security**: Server-side validation and session handling.
- **Scalability**: Designed to run on enterprise-grade application servers like GlassFish/Payara.

## 🛠️ Technology Stack

- **Language**: Java 8+
- **Framework**: Java EE / Jakarta EE
- **ORM**: [Hibernate 3.0+](https://hibernate.org/)
- **Database**: [MySQL](https://www.mysql.com/)
- **Application Server**: [GlassFish](https://javaee.github.io/glassfish/) or [Payara Server](https://www.payara.fish/)
- **Build Tool**: Apache Ant (NetBeans project)

## 🚀 Setup & Installation

### Prerequisites
- [JDK 8](https://www.oracle.com/java/technologies/downloads/#java8) or higher.
- [MySQL Server](https://dev.mysql.com/downloads/installer/).
- [GlassFish Server](https://glassfish.org/download) (or Payara).
- [NetBeans IDE](https://netbeans.apache.org/) (Recommended for development).

### Steps
1.  **Database Configuration**:
    - Create a MySQL database named `bunny_chat`.
    - Run the provided SQL scripts (if any) or allow Hibernate to generate the schema.
    - Update the database credentials in `src/java/hibernate.cfg.xml`:
      ```xml
      <property name="hibernate.connection.username">your_username</property>
      <property name="hibernate.connection.password">your_password</property>
      ```

2.  **Server Deployment**:
    - Open the project in NetBeans.
    - Add your GlassFish/Payara server to the IDE.
    - Right-click the project and select **Clean and Build**.
    - Select **Run** to deploy the application to the server.

3.  **WebSocket Endpoint**:
    - The WebSocket server is available at: `ws://<your-ip-address>:8080/SmartChat/DeviceWebSocketServer`

## 📂 Folder Structure

- `src/java/controller/`: API endpoints and logic.
- `src/java/entity/`: Hibernate entity classes mapped to database tables.
- `src/java/model/`: Business logic and data access objects.
- `web/`: Web application assets and configuration (`WEB-INF`).

---

[Back to Main Project](../../README.md)
