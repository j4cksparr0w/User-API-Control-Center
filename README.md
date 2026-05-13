# IIS Users Application

A student project for the course **Interoperability of Information Systems**.

The project implements a backend and frontend system for managing users.  
The assigned topic is based on the MockAPI.io endpoint for custom users.

## Project Topic

- API group: MockAPI.io
- Assigned number: 21
- Topic: Custom Users
- Endpoint: `https://{project-id}.mockapi.io/api/v1/users`
- Main entity: `AppUser`

The project implements a custom local REST API version of the assigned users endpoint.

## Main Features

- REST API for users
- GET, POST, PUT and DELETE methods
- JSON request validation
- JSON Schema validation
- XML import
- XSD validation
- SOAP web service
- XPath search over generated XML data
- Jakarta XML validation
- gRPC service for DHMZ weather temperature data
- JWT authentication
- Access token and refresh token
- HttpOnly cookies instead of localStorage
- Role-based authorization
- GraphQL query and mutation support
- Simple old-school web frontend

## Technologies Used

- Java
- Spring Boot
- Maven
- Spring Web
- Spring Data JPA
- H2 Database
- Spring Security
- JWT
- HttpOnly cookies
- Spring Web Services
- SOAP
- WSDL
- XPath
- XML
- XSD
- JSON Schema
- gRPC
- GraphQL
- Thymeleaf
- HTML
- CSS
- JavaScript

## User Entity

The main entity is `AppUser`.

Fields:

- `id`
- `firstName`
- `lastName`
- `email`
- `username`
- `role`

Available roles:

- `READ_ONLY`
- `FULL_ACCESS`

## Running the Application

The application is developed in **IntelliJ IDEA**.

Run the main Spring Boot class:

```text
IisUsersBackendApplication
```

The web application runs on:

```text
http://localhost:8080
```

The gRPC server runs on:

```text
9090
```

## Configuration

Main configuration file:

```text
src/main/resources/application.properties
```

Important configuration values:

```properties
server.port=8080
spring.datasource.url=jdbc:h2:file:./data/iis_users_db
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true

app.jwt.secret=ThisIsMySimpleJwtSecretKeyForIisProject2026
app.cookie.secure=false
app.api.mode=custom
```

The value `app.cookie.secure=false` is used only for local HTTP testing.  
In a production HTTPS environment, it should be set to `true`.

The value `app.api.mode=custom` means that the application uses the custom local REST API implementation.

## Test Users

### Administrator

```text
username: admin
password: admin123
role: FULL_ACCESS
```

The administrator can use all application features.

### Reader

```text
username: reader
password: reader123
role: READ_ONLY
```

The reader can only read data and cannot create, update or delete users.

## Security

JWT tokens are not stored in `localStorage` or `sessionStorage`.

The application uses:

- access token
- refresh token
- HttpOnly cookies
- SameSite cookie setting
- Secure cookie option for production environments

The access token is stored as an HttpOnly cookie, so it cannot be accessed directly by JavaScript.

## REST API

Base endpoint:

```text
/api/users
```

### Get all users

```http
GET /api/users
```

### Get user by ID

```http
GET /api/users/{id}
```

### Create user

```http
POST /api/users
```

### Update user

```http
PUT /api/users/{id}
```

### Delete user

```http
DELETE /api/users/{id}
```

The REST API supports role-based authorization:

- `READ_ONLY` can use GET methods
- `FULL_ACCESS` can use GET, POST, PUT and DELETE methods

## JSON and XML Import

The application supports importing users using JSON and XML.

### JSON Import

```http
POST /api/users/import/json
```

JSON data is validated using the JSON Schema file:

```text
src/main/resources/schemas/user-schema.json
```

If validation is successful, the user is saved to the database.

### XML Import

```http
POST /api/users/import/xml
```

XML data is validated using the XSD file:

```text
src/main/resources/schemas/user.xsd
```

If validation is successful, the user is saved to the database.

## SOAP and XPath

The SOAP endpoint is available at:

```text
/ws
```

The WSDL document is available at:

```text
/ws/users.wsdl
```

The SOAP service receives a search term and searches users using XPath.

Before the XPath search, the application generates an XML file from database users:

```text
data/users.xml
```

The generated XML file is then searched using XPath expressions.

## Jakarta XML Validation

The application validates the generated XML file:

```text
data/users.xml
```

Validation endpoint:

```http
GET /api/users/xml/validate
```

The XML file is validated against:

```text
src/main/resources/schemas/users-generated.xsd
```

## gRPC and DHMZ Weather Data

The application includes a gRPC service for retrieving temperature data from DHMZ XML data.

DHMZ XML source:

```text
https://vrijeme.hr/hrvatska_n.xml
```

The REST endpoint that calls the gRPC client is:

```http
GET /api/weather/grpc/{city}
```

Example:

```http
GET /api/weather/grpc/zagreb
```

If multiple cities match the search term, all matching results are returned.

## GraphQL

GraphQL endpoint:

```http
POST /graphql
```

GraphiQL test interface:

```text
http://localhost:8080/graphiql
```

Example query:

```graphql
query {
  users {
    id
    firstName
    lastName
    email
    username
    role
  }
}
```

Example mutation:

```graphql
mutation {
  createUser(input: {
    firstName: "Graphql"
    lastName: "Frontend"
    email: "graphql.frontend@example.com"
    username: "graphqlfrontend"
    role: "READ_ONLY"
  }) {
    id
    firstName
    lastName
    email
    username
    role
  }
}
```

GraphQL mutations require the `FULL_ACCESS` role.

## Frontend Pages

The frontend is a simple web application made with Thymeleaf, HTML, CSS and JavaScript.

Available pages:

```text
/login
/users-page
/soap-page
/weather-page
/xml-validation-page
/import-page
/graphql-page
```

Frontend features:

- login
- logout
- users table
- add user
- update user
- delete user
- SOAP search
- DHMZ weather search through gRPC
- XML validation
- JSON import
- XML import
- GraphQL query and mutation testing

The frontend design is intentionally simple, old-school and administrative.

## Course Manual Connection

The project uses concepts covered in the course material:

- XML
- JSON
- document validation
- REST API
- SOAP
- WSDL
- XPath
- security of web services
- data exchange between different systems

The REST part uses the HTTP methods GET, POST, PUT and DELETE.

The SOAP part uses XML messages and a WSDL service description.

The XML and JSON import features validate data before saving it to the database.

The security part uses JWT tokens and protected HttpOnly cookies.

## Demonstration Steps

1. Start the application in IntelliJ IDEA.
2. Open `http://localhost:8080/login`.
3. Log in as `admin / admin123`.
4. Open the USERS page and demonstrate GET, POST, PUT and DELETE.
5. Open the IMPORT page and demonstrate JSON and XML import.
6. Open the SOAP SEARCH page and demonstrate XPath search.
7. Open the XML VALIDATION page and validate the generated XML file.
8. Open the WEATHER page and retrieve DHMZ temperature data using gRPC.
9. Open the GRAPHQL page and run a query and mutation.
10. Log out.
11. Log in as `reader / reader123`.
12. Show that the reader can read data but cannot create, update or delete users.

## Author

j4cksparr0w
