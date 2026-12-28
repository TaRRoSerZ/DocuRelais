# DocuRelais

Belgian small businesses send invoices and payslips by email, post and Peppol, and lose track of what was sent and what failed.

DocuRelais brings it all together: upload a document, choose a recipient, and the application sends it through the right channel and tracks its status.

> Work in progress. Delivery channels will be simulated in the first version.

## Tech stack

- Java 21, Spring Boot, Spring Data JPA, Bean Validation
- PostgreSQL 17 with Docker Compose
- JUnit 5, Mockito

## Getting started

You need Java 21 and Docker.

**1. Clone the project**

```bash
git clone https://github.com/TaRRoSerZ/DocuRelais.git
cd DocuRelais
```

**2. Create your `.env` file**

```bash
cp .env.example .env
```

Then set your own username and password in `.env`.

**3. Start the database**

```bash
docker compose up -d
```

**4. Start the application**

```bash
cd backend
./mvnw spring-boot:run
```

The API runs on `http://localhost:8080`.

On Windows (cmd), use `copy` instead of `cp`, and `mvnw` instead of `./mvnw`.

## Running the tests

The database must be running. From the `backend` folder:

```bash
./mvnw test
```

## API

| Method | Path | Description |
|---|---|---|
| POST | `/recipients` | Create a recipient |
| GET | `/recipients/{id}` | Get a recipient |

Example body for `POST /recipients`:

```json
{
  "name": "Lena",
  "channel": "EMAIL",
  "destination": "lena@example.com"
}
```

Channels: `EMAIL`, `POSTAL`, `PEPPOL`. An invalid email address or Peppol ID returns a `400`.

More examples in [`backend/request.http`](backend/request.http).

## Design choices

- **Packages by feature**, with the code of each feature in one place.
- **Business logic independent of the database**: `RecipientService` depends on the `RecipientRepository` interface, and an adapter connects it to JPA.

## Roadmap

- [x] Create and read recipients, with validation
- [x] Store recipients in PostgreSQL
- [ ] Upload PDF documents (local storage, then AWS S3)
- [ ] Send documents through the right channel
- [ ] Track status and retry failed deliveries
- [ ] React frontend
