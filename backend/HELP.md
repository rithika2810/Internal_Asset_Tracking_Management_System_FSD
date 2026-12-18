# Backend Help

## Requirements
- Java 17 or newer
- Maven 3.8+ (or use the included `mvnw` / `mvnw.cmd` launcher)
- MongoDB local service or Docker

## Start MongoDB with Docker
From the backend folder:
```bash
docker compose up -d mongodb
```

## Configure environment
Copy `.env.example` to `.env` and set:
- `MONGODB_URI`: MongoDB connection string
- `JWT_SECRET`: long secret used to sign JWTs
- `JWT_EXPIRATION_MS`: token lifetime in milliseconds

Never commit `.env` or production secrets to Git.

## Run backend
Windows:
```powershell
.\mvnw.cmd spring-boot:run
```
macOS/Linux:
```bash
./mvnw spring-boot:run
```

If Maven is installed and the wrapper is not configured on your machine, use:
```bash
mvn spring-boot:run
```

## Verify
```bash
mvn test
mvn package
```
Backend base URL: `http://localhost:8080`
