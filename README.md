# Construct Hub

This repository contains the [Spring Boot user service](user-service/) and its [web frontend](frontend/). Users can register, sign in, edit their profile and change their password. Admins can look up users by ID and switch their roles between customer and provider.

## Run locally on Windows

1. Start PostgreSQL. For a fresh setup, configure the database connection and JWT key as described below.
2. Run `UserServiceApplication` in IntelliJ with JDK 21. Wait for Tomcat to start on port 8081.
3. With Node.js 20 or later installed, double-click [frontend/Start.cmd](frontend/Start.cmd). Keep its window and the Spring Boot service running.
4. Open [Construct Hub](http://127.0.0.1:5173/) and create an account or sign in.

To start the frontend from the repository root on any platform, run `node frontend/server.mjs`. It uses only Node.js built-in modules and forwards requests under `/users` to Spring Boot on port 8081.

## Backend configuration

Set these environment variables in the IntelliJ run configuration or the terminal that starts Spring Boot. Keep local credentials out of Git.

| Variable | Value |
| --- | --- |
| `SPRING_DATASOURCE_URL` | JDBC URL for an existing PostgreSQL database, e.g. `jdbc:postgresql://localhost:5432/construct_hub` |
| `SPRING_DATASOURCE_USERNAME` | PostgreSQL user for this database |
| `SPRING_DATASOURCE_PASSWORD` | PostgreSQL password |
| `JWT_SECRET` | Base64-encoded signing key containing at least 32 random bytes before encoding |

See the [frontend notes](frontend/README.md) for session behavior and the current admin user list limitation.
