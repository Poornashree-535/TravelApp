<<<<<<< HEAD
# Cab Booking System — Travel App

A minimal Spring Boot microservices project with two services:

- **fare-service** (port 8082) — calculates cab fares.
- **booking-service** (port 8081) — takes bookings, calls fare-service over REST, saves to an in-memory H2 database, and serves the HTML frontend.

## Prerequisites

- Java 17+
- Maven 3.8+ (or use your IDE's built-in Maven support)

## How to run

Open two terminals.

**Terminal 1 — start fare-service:**
```bash
cd fare-service
mvn spring-boot:run
```

**Terminal 2 — start booking-service:**
```bash
cd booking-service
mvn spring-boot:run
```

> Start fare-service first — booking-service calls it when you create a booking.

Then open **http://localhost:8081** in your browser.

- H2 console (to inspect the database): **http://localhost:8081/h2-console**
  JDBC URL: `jdbc:h2:mem:bookingdb`, username: `sa`, password: (blank)

## Testing with Postman

**Calculate a fare directly (fare-service):**
```
POST http://localhost:8082/fare/calculate
Content-Type: application/json

{
    "cabType": "SEDAN",
    "distance": 10
}
```

**Create a booking (booking-service — this internally calls fare-service):**
```
POST http://localhost:8081/bookings
Content-Type: application/json

{
    "passengerName": "Ananya",
    "fromLocation": "NMIT",
    "toLocation": "Yelahanka",
    "cabType": "SEDAN",
    "distance": 10
}
```

**List all bookings:**
```
GET http://localhost:8081/bookings
```

**Get one booking:**
```
GET http://localhost:8081/bookings/1
```

## Running the tests

From inside each service folder:
```bash
mvn test
```

## Viva talking points

- **Microservices:** booking-service and fare-service are two independently runnable Spring Boot apps with their own `pom.xml`, own port, and their own responsibility.
- **REST communication:** booking-service calls fare-service using `RestTemplate` via a plain HTTP POST to `/fare/calculate`. No shared code or shared database between them.
- **Layered design:** each service follows Controller → Service → (Repository) — standard Spring Boot structure.
- **Persistence:** booking-service uses Spring Data JPA with an in-memory H2 database — no external DB setup needed.
- **Testing:** JUnit 5 tests cover fare calculation logic (fare-service) and the booking creation flow with a mocked fare-service call (booking-service, using Mockito).

## Project structure

```
TravelApp/
├── fare-service/
│   ├── pom.xml
│   └── src/
│       ├── main/java/com/travel/fare/
│       │   ├── FareApplication.java
│       │   ├── FareController.java
│       │   ├── FareService.java
│       │   ├── FareRequest.java
│       │   └── FareResponse.java
│       ├── main/resources/application.properties
│       └── test/java/com/travel/fare/FareServiceTest.java
│
├── booking-service/
│   ├── pom.xml
│   └── src/
│       ├── main/java/com/travel/booking/
│       │   ├── BookingApplication.java
│       │   ├── Booking.java
│       │   ├── BookingController.java
│       │   ├── BookingService.java
│       │   ├── BookingRepository.java
│       │   ├── FareRequest.java
│       │   └── FareResponse.java
│       ├── main/resources/
│       │   ├── application.properties
│       │   └── static/
│       │       ├── index.html
│       │       ├── book.html
│       │       ├── bookings.html
│       │       └── style.css
│       └── test/java/com/travel/booking/BookingServiceTest.java
│
└── README.md
```
=======
# TravelApp
>>>>>>> 00a544f1c19dc7226629c5193f45595915265e5a
