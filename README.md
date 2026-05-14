# Customer Rewards API

A Spring Boot REST API that calculates customer reward points based on transaction history over a three-month period.

## Problem Statement

A retailer offers reward points to customers:

- 2 points for every dollar spent over $100
- 1 point for every dollar spent between $50 and $100

Example:

- Purchase of $120:
    - 2 × 20 = 40
    - 1 × 50 = 50
    - Total = 90 points

The application calculates:
- Monthly reward points
- Total reward points per customer

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven

---

## Features

- In-memory H2 database
- Sample transaction dataset

---

## API Endpoint

### Get Rewards

```http
GET /reward/calculate
```

---

## Sample Response

```json
[
    {
        "customerId": 1,
        "customerName": "Neha",
        "monthlyRewards": [
            {
                "month": "JANUARY",
                "points": 90
            },
            {
                "month": "FEBRUARY",
                "points": 25
            },
            {
                "month": "MARCH",
                "points": 250
            }
        ],
        "totalPoints": 365
    },
    {
        "customerId": 2,
        "customerName": "Janhavi",
        "monthlyRewards": [
            {
                "month": "JANUARY",
                "points": 45
            },
            {
                "month": "FEBRUARY",
                "points": 110
            },
            {
                "month": "MARCH",
                "points": 0
            }
        ],
        "totalPoints": 155
    }
]

```
## How to Run
```
1. take Clone of Repository
```write command for clone : 'git clone https://github.com/nehamarmat02/customer-reward-api.git'
```
2. Run Application
```bash
mvn spring-boot:run
```
3. connect H2 Database
### H2 Console URL
http://localhost:8080/h2-console

### JDBC URL
jdbc:h2:mem:rewardsdb

### Username
sa

### Password
Leave blank.

4. Open data.sql file - run queries
5. Run API using this URL - GET http://localhost:8080/reward/calculate

EOF