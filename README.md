# E2EE Journal Application Backend

A personal journal web application backend built with Spring Boot that allows users to securely create, update, delete, and view journal entries. It utilizes MongoDB for data persistence and Redis Cloud for caching, improving application performance for frequently accessed data like weather information and quotes.

---

## Features

- **User Authentication & Authorization**  
  Uses Spring Security with BCrypt password encoding. Multiple roles supported (`USER`, `ADMIN`) with role-based access control.

- **Journal Entry Management**  
  Authenticated users can create, read, update, and delete personal journal entries. Entries store title, content, and timestamp.

- **Caching with Redis Cloud**  
  Integrates Redis Cloud for caching weather and quotes API responses to optimize network calls and improve response times.

- **Weather and Quotes Integration**  
  Displays current weather data and daily inspirational quotes fetched from external APIs, cached via Redis.

- **Email Scheduler for Sentiment Analysis**  
  Scheduled service analyzes user journal content sentiment weekly and emails the report (sentiment analysis service currently a stub).

- **MongoDB for Data Persistence**  
  Uses MongoDB with Spring Data for storing users and journal entries.

---

## Technologies Used

- Java 8
- Spring Boot
- Spring Security
- Spring Data MongoDB
- Spring Data Redis (Lettuce client)
- Redis Cloud (Managed Redis instance)
- Lombok
- Maven
- REST API integrations with external weather and quotes services

---
## External APIs Used

- For Weather: [Weatherstack API](https://weatherstack.com/documentation)
- For Quotes: [API Ninjas Quotes API](https://api-ninjas.com/api/quotes)

---

## Getting Started

### Prerequisites

- Java 8 or higher
- Maven
- A running MongoDB instance or MongoDB Atlas cluster
- Redis Cloud account with connection details
- API keys for weather and quotes services

### Configuration

Edit `src/main/resources/application.properties` and configure:

```


# MongoDB connection

spring.data.mongodb.uri=your_mongodb_uri
spring.data.mongodb.database=journaldb

# Redis Cloud connection

spring.redis.host=host
spring.redis.port=port
spring.redis.username=your_username
spring.redis.password=your_password
spring.redis.ssl.enabled=true

#JavaMailSender Configurations

spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

# External API keys

weather.api.key=your_weather_api_key
quotes.api.key=your_quotes_api_key

```

### Build and Run

```

mvn clean install
mvn spring-boot:run

```

The application will start on `http://localhost:8080`.

---

## API Endpoints

### Public

- `GET /public/health-check` - Check API health
- `POST /public/create-user` - Register new user

### User

- `GET /user` - Greet authenticated user with weather and quote
- `PUT /user` - Update user details (username, password)

### Journal Entries (Authenticated)

- `GET /journal` - Get all journal entries of logged-in user
- `GET /journal/id/{id}` - Get a specific journal entry by ID
- `POST /journal` - Create a new journal entry
- `PUT /journal/id/{id}` - Update a journal entry by ID
- `DELETE /journal/id/{id}` - Delete a journal entry by ID

### Admin (Role: ADMIN)

- `GET /admin/all-users` - List all users
- `POST /admin/create-admin-user` - Create a new admin user
- `GET /admin/init-app-cache` - Initialize app-level cache entries

---

## Important Notes

- Passwords are securely hashed with BCrypt.
- Redis cache is used mainly for weather data to reduce API call overhead.
- Scheduled weekly email service to send sentiment report is planned but currently incomplete.
- MongoDB references between users and journal entries use `@DBRef`.

---

## Future Improvements

- Implement actual sentiment analysis service logic.
- Add pagination, search, and filtering for journal entries.
- Improve error handling with standardized API error responses.
- Add frontend UI or integrate with mobile clients.
- Enhance security with JWT authentication or OAuth2.



---

## Author

Created by:
- Name: [Inderdeep Singh](https://github.com/the-november-man)
- Email: [khera.inderdeep@gmail.com](mailto:khera.inderdeep@gmail.com)

---

Feel free to ask if you need help adding sample requests, detailed error codes, etc!