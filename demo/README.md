# Accounts API (Spring Boot + MongoDB Atlas)

## Prerequisites
- Java 21
- Maven (or use the included `./mvnw`)
- A MongoDB Atlas cluster

## MongoDB Atlas setup
1) Create a cluster (free tier is fine).
2) Create a database user with read/write permissions.
3) Add your IP to Network Access (or `0.0.0.0/0` for dev only).
4) Copy the connection string from Atlas ("Connect" -> "Drivers").
5) Set env vars:

```bash
export MONGODB_URI="mongodb+srv://<user>:<password>@<cluster>.mongodb.net/?retryWrites=true&w=majority"
export MONGODB_DATABASE="manipdb"
```

## Run the API
```bash
./mvnw spring-boot:run
```

The API listens on `http://localhost:8080`.

## Quick test
```bash
curl -s http://localhost:8080/api/v1/accounts

curl -s -X POST http://localhost:8080/api/v1/accounts \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Amina","lastName":"Z.","cin":"C123","accountNumber":"ACCT-1001","agency":"Casa","amount":5000}'
```

## Notes
- CORS is currently open for `http://localhost:4200` (Angular dev server).
