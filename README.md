# RideNest — Vehicle Rental Management System

Academic project using Java 24, Spring Boot 3.5.7, Spring MVC, JSP/JSTL (no Thymeleaf), Spring Data JPA/Hibernate, MySQL, Maven, HTML/CSS and JavaScript-friendly JSP forms.

## Run locally
1. Start MySQL Server.
2. Open `src/main/resources/application.properties` and replace `CHANGE_ME` with your MySQL root password.
3. Open this folder in VS Code and run `mvnd spring-boot:run` (or `mvn spring-boot:run`).
4. Open `http://localhost:8081/`.

The app creates `vehicle_rental_marketplace_db` automatically if the MySQL user has permission. Hibernate creates/updates the tables. No demo accounts or demo records are created automatically. Register accounts through the application; owners can add their own vehicle listings after registration and verification.

## Demo accounts

## Implemented modules
- Three roles: OWNER, CUSTOMER and ADMIN; BCrypt password hashing; disabled accounts cannot log in.
- Owner profile verification and admin verification of vehicle listings.
- Vehicle listing with multiple local image uploads stored under `./uploads/vehicles/` using UUID filenames, first image primary, and make-primary/delete/reorder actions.
- Search/filter by type, location, maximum daily price and availability dates.
- Booking requests with overlap and availability-block checks, rental-day and amount calculation, owner accept/reject, customer cancellation, booking status progression, and notifications.
- Vehicle detail pages with average rating, review count, star display, image gallery and reviews.
- Customers may review their completed bookings once; ratings are recalculated and stored.
- Admin dashboard for owner/vehicle verification, blocking/unblocking non-admin users, and booking reports.
- Demo seeder: 2 admins, 3 owners, 5 customers, 8 vehicles and 30 seeded completed-booking reviews.

## Notes and limitations
- Seeded vehicle photos use public Unsplash image URLs. Owner-uploaded photos are saved locally and served through `/uploads/**`.
- Demo seeding runs only when the `users` table is empty. If you previously ran an older version, this newer version uses a new `users` table but reuses `vehicles` and `bookings` table names. Back up your database before changing schema. This version uses a separate `vehicle_rental_marketplace_db` schema so it does not collide with the earlier starter schema.
- This is a classroom project, not a production marketplace. Before real deployment, add Spring Security authorization/CSRF, stricter image content validation, transaction-safe booking concurrency controls, secure credential configuration, and audit logs.
