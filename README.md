# Referral Demo

Simple Spring Boot 3 project demonstrating a referral feature with a unique constraint.

## Features
- Referral entity with unique constraint on candidate email and company ID.
- Service level validation to prevent duplicate referrals.
- POST /referrals endpoint.

## Requirements
- Java 17
- Maven

## How to Run
```bash
./mvnw spring-boot:run
```

## API Usage
POST /referrals
```json
{
  "userId": 1,
  "candidateEmail": "candidate@example.com",
  "companyId": 5
}
```
