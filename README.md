# Compare App

App that can be used to compare different things.

## Structure

This repo contains a Java Spring backend and a frontend.

### Backend

The backend files are split into the following folders:

- config: Spring config (Beans, Security, CORS, etc.)
- controller: REST Controllers (API layer)
- dto: Data Transfer Objects (request/response models)
- exception: Custom exceptions & global handlers
- model: Entity classes (JPA @Entity)
- repository: Spring Data JPA Repositories
- service: Business logic / Services
- util: Utility/helper classes (e.g., mappers, validators)
