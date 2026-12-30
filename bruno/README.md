# user-service API

Spring Boot service for users, roles and JWT login. Default port **8081** (`SERVER_PORT` overrides it).

## Quick start

1. Start MySQL and the service (see the project README).
2. Open this folder in Bruno with **Open Collection**.
3. Select the **local** environment.
4. Run the whole collection, or send requests in order: **Users** first, then **Roles**.

## Runtime variables (set automatically)

| Variable | Set by | Used by |
|---|---|---|
| `username`, `email`, `password` | Register user | Login, lookups, password change |
| `userUUID` | Get user by username | All user-specific requests |
| `token` | Login | Not required by any endpoint yet |
| `roleName`, `roleKey` | Create role | Get all roles, Modify role |
| `roleUUID` | Get all roles | All role-specific requests |

Each run creates a new user and role in the target database. Use a development database.

## Conventions

- Request and response bodies are JSON.
- Dates use `YYYY-MM-DD`. `sex` is `MALE` or `FEMALE`.
- Business errors usually return `400` as `{"message": "..."}`.
- Field validation errors return `400` as `{"message": {"field": "reason"}}`.
- Malformed JSON, a bad date or enum value, or a missing query parameter returns Spring's default `400` body.
- CORS allows all origins in the `dev` and `prod` profiles only.

## Known issues found in the source

These come from reading the code, not from running it.

1. **No authorization.** Anyone who can reach the service can change passwords (with the old one), change any email, and assign any role. The JWT is issued but never checked.
2. **Deactivated roles still appear in the login token** and in Get roles of a user. Get all users and Get all roles hide them.
3. **Bad `order` or `sortBy` on the list endpoints likely returns 500**, not 400, because the error is thrown outside the error handler.
4. **GET /test is likely broken**: `@Async` on a method that returns `String`.
5. **Modify role does not check duplicates** for name or key.
6. **Change email does not check duplicates** first, so the database error text may reach the client.
7. **Modify user replaces every editable field.** Omitted optional fields become null.
8. **Missing surnames can show as the text "null"** in role messages and in the token's `full_name`.

## Endpoints

| Method | Path | Request |
|---|---|---|
| POST | /api/v1/users/register | Register user |
| POST | /api/v1/users/user/login | Login |
| GET | /api/v1/users/user/{username} | Get user by username |
| GET | /api/v1/users/user/id/{userUUID} | Get user by UUID |
| GET | /api/v1/users/get-all | Get all users |
| PUT | /api/v1/users/modify/{userUUID} | Modify user |
| PATCH | /api/v1/users/change-email/{userUUID} | Change email |
| PATCH | /api/v1/users/change-password/{userUUID} | Change password |
| GET | /api/v1/users/test | Test endpoint |
| POST | /api/v1/users/roles/create | Create role |
| GET | /api/v1/users/roles/get-all | Get all roles |
| PATCH | /api/v1/users/roles/modify/{roleUUID} | Modify role |
| POST | /api/v1/users/roles/assign/{userUUID}/{roleUUID} | Assign role to user |
| GET | /api/v1/users/roles/user/{userUUID} | Get roles of a user |
| DELETE | /api/v1/users/roles/remove/{userUUID}/{roleUUID} | Remove role from user |
| PATCH | /api/v1/users/roles/deactivate/{roleUUID} | Deactivate role |

Full request and response details are in the **Docs** tab of each request.
