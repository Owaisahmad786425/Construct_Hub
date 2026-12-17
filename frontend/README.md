# Construct Hub frontend

Start the backend using the [project setup guide](../README.md). In this folder, double-click `Start.cmd` on Windows or run `node server.mjs` and open [the sign-in page](http://127.0.0.1:5173/). Keep the terminal open. Restart the frontend after editing `index.html`.

The local server forwards only the user routes to Spring Boot. Sessions use a JWT in tab memory and end on refresh or sign out. Registration creates a customer. Sign in again after a role change to get a fresh token.

Admins can find a user by ID and switch between customer and provider. The current Spring Security configuration blocks the **Show all users** request to `GET /users/all`. Use **Find user** instead.
