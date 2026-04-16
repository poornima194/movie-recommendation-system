# Movie Recommendation System

## Overview
This project is a Movie Recommendation and Analytics System built using Spring Boot, MySQL, and JavaScript. It simulates a basic streaming platform backend with features like user management, movie tracking, ratings, and analytics.

---

## Features

### User Management
- Add, update, and delete users  
- View all users  

### Movie Management
- Add and delete movies  
- View movie list  

### Ratings System
- Users can rate movies  
- Ratings are stored and used for analytics  

### Analytics and Reports
- Top Rated Movies  
- Most Popular Genres  
- Trending Movies  
- User Activity Statistics  
- Recommendation System  

### Charts
- Bar chart for movie ratings  
- Pie chart for genre popularity  

---

## Tech Stack
- Backend: Spring Boot (Java)  
- Frontend: HTML, CSS, JavaScript, Bootstrap  
- Database: MySQL  
- Visualization: Chart.js  

---

## Database Schema

### Tables
- Users (user_id, name, age)  
- Movies (movie_id, title, genre)  
- Ratings (id, user_id, movie_id, rating)  
- Watch_History (id, user_id, movie_id, watch_date)  

---

## Setup Instructions

### Clone Repository
```bash
git clone https://github.com/your-username/movie-recommendation-system.git
cd movie-recommendation-system
```

### Configure Database

Create database in MySQL:
```sql
CREATE DATABASE movie_system;
```

Update `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/movie_system
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

### Run Backend
```bash
./mvnw spring-boot:run
```

---

## Project Outcome
- Built a recommendation-ready database system  
- Implemented analytics and reporting features  
- Designed an interactive dashboard UI  
- Integrated frontend, backend, and database  

---

## Demovideo
[Watch Demo]([https://drive.google.com/file/d/YOUR_FILE_ID/view](https://drive.google.com/drive/folders/179vsfxb7s0O-h5wn5bVepHNRowurWUV2?usp=sharing))
