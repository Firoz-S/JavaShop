# Java Full-Stack E-Commerce Project

This is a Spring Boot + Thymeleaf e-commerce website starter with:

- User signup and login
- Persistent user/profile data (MongoDB)
- Home page with product listing
- Category filtering
- Product search
- Product details with rating/review count and similar products
- Add to cart
- Checkout flow (demo)
- Admin dashboard (view users + manage products)
- MongoDB-backed data with seeded sample data

## Tech Stack

- Java 17
- Spring Boot 3
- Spring MVC + Thymeleaf
- Spring Security
- Spring Data MongoDB
- React (CDN widgets in UI)
- MongoDB

## Run Locally

```bash
mvn spring-boot:run
```

Then open:

- App: http://localhost:8081

MongoDB must be running locally at:

`mongodb://localhost:27017/javashop`

## Main Endpoints

- `/` - Home page
- `/signup` - Register new user
- `/login` - Login page
- `/products/category/{categoryId}` - Products by category
- `/?q=phone` - Search products
- `/products/{productId}` - Product detail with images, reviews, similar items
- `/cart` - View cart
- `/profile` - User profile page
- `/admin` - Admin dashboard (authenticated users)

## Default Admin User

- Email: `admin@javashop.com`
- Password: `admin123`
