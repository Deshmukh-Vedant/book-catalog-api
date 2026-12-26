# Book Catalog API

Spring Boot REST API using Spring Data JPA and H2, with CRUD and pagination.

## Run
`.\mvnw.cmd spring-boot:run`

## Endpoints
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/books` | Create a book |
| GET | `/api/books?page=0&size=5` | List books, paged |
| GET | `/api/books/{id}` | Get one book |
| PUT | `/api/books/{id}` | Update a book |
| DELETE | `/api/books/{id}` | Delete a book |

## Sample body
```json
{ "title": "Clean Code", "author": "Robert C. Martin", "isbn": "9780132350884" }
```

Errors: 400 missing field, 404 not found, 409 duplicate ISBN.
