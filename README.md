# Webbshop

A simple web shop built as a Java servlet/JSP application, packaged as a WAR and backed by a PostgreSQL database.

## Features

- Browse items in the shop, organized by category
- Shopping cart with cart lines
- Place orders (order history view)
- User registration and login with permission levels (regular users and admins)
- Admin view for managing the shop

## Tech Stack

- **Java** (Jakarta Servlet 6.0) with a single front-controller servlet (`presentation/Controller`)
- **JSP + JSTL** views (`shop.jsp`, `cart.jsp`, `orders.jsp`, `register.jsp`, `admin.jsp`, `index.jsp`)
- **Maven** build, packaged as a WAR (`webshop.war`)
- **PostgreSQL** via JDBC (`org.postgresql:postgresql`)

## Architecture

```
src/main/java/
├── presentation/   Front-controller servlet dispatching requests
├── application/    Domain model (Item, Cart, Order, User, ...) and business logic (Model)
└── database/       JDBC data access (DBManager, DBItem, DBOrder, DBUser, ...)
src/main/webapp/    JSP views and static assets
```

The controller servlet maps incoming requests to actions on the `Model`, which uses the `database` layer for persistence.

## Getting Started

1. Configure the database connection in `src/main/java/database/DBManager.java` (JDBC URL, username, password) — these are **not** meant to be committed; use environment-specific configuration in real deployments.
2. Build the WAR:

   ```bash
   mvn package
   ```

3. Deploy `target/webshop.war` to a servlet container such as Apache Tomcat, then open the app's index page.

## Note

The repository currently contains hardcoded database credentials in `DBManager.java`. These should be moved to environment variables or an external config file and rotated, since anything committed to git should be considered exposed.

## Authors

- **Kaleb Marx** (kalebm@kth.se) — co-author
- **Tim Sergelstam** (ttse@kth.se) — co-author
