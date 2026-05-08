# Retailer Rewards API

Spring Boot REST API that calculates reward points for each customer by month and in total over a sample three-month transaction period.

## Reward Rules

- 2 points for every whole dollar spent over $100 in a transaction
- 1 point for every whole dollar spent over $50 up to $100 in a transaction
- Example: `$120 = (20 * 2) + (50 * 1) = 90 points`

## Run

```powershell
mvn spring-boot:run
```

## Endpoint

```http
GET http://localhost:8080/api/rewards
```

Sample response:

```json
[
  {
    "customerId": "C001",
    "customerName": "Ava Johnson",
    "monthlyRewards": [
      { "month": "2026-01", "points": 115 },
      { "month": "2026-02", "points": 5 },
      { "month": "2026-03", "points": 250 }
    ],
    "totalPoints": 370
  }
]
```

## Test

```powershell
mvn test
```
