# Student Management App

A web-based student management application built with **Java Servlets, JDBC and MySQL**, with a plain **HTML, CSS and JavaScript** front end. It follows a layered DAO / DTO structure: the pages call servlets, the servlets call the DAO, and the DAO talks to MySQL.

## Features

- **Sign up** with password confirmation. Phone number and email must be unique.
- **Log in** with phone number and password. The server keeps the student logged in with an HTTP session.
- **Forgot password** using the registered email and phone number.
- **Student profile page** that shows the logged-in student's details.
- **Update details** (name, branch, location).
- **Delete account** with a confirmation step.
- **Admin page** for the student with `sid = 1` (the first student to sign up). The admin can view all other students and delete any of them. Other students are sent back to their profile if they try to open it.
- Success and error messages on every action, and automatic redirects:
  - sign up, then the login page
  - log in, then the profile page (students) or the admin page (admin)
  - delete account or log out, then the login page

## Tech Stack

- Java (Servlets, Jakarta EE 10 / Tomcat 10.1)
- JDBC
- MySQL and MySQL Connector/J
- HTML, CSS, JavaScript (`fetch`)
- Eclipse IDE, MySQL Workbench

## Project Structure

```
StudentManagement/
├── schema.sql                               # database and table creation script
└── src/main/
    ├── java/com/dcl/
    │   ├── dto/Student.java                 # POJO with getters/setters
    │   ├── dao/
    │   │   ├── StudentDao.java              # DAO interface
    │   │   └── StudentDaoImp.java           # JDBC implementation
    │   ├── connect/Connect.java             # creates the database connection
    │   └── serv/                            # servlets (JSON responses)
    │       ├── Json.java                    # JSON and session helper
    │       ├── SignupServlet.java           # POST /signup
    │       ├── LoginServlet.java            # POST /login
    │       ├── ForgotServlet.java           # POST /forgot
    │       ├── ProfileServlet.java          # GET  /profile
    │       ├── UpdateServlet.java           # POST /update
    │       ├── DeleteServlet.java           # POST /delete
    │       ├── StudentsServlet.java         # GET /students, POST /students (admin only)
    │       └── LogoutServlet.java           # POST /logout
    └── webapp/
        ├── index.html                       # login page (first page)
        ├── signup.html
        ├── forgot.html
        ├── profile.html
        ├── admin.html
        ├── style.css
        ├── app.js                           # calls the servlets and handles redirects
        └── WEB-INF/
            ├── web.xml
            └── lib/mysql-connector-j-*.jar
```

## Database Schema

Defined in [`schema.sql`](schema.sql):

| Column   | Type         | Notes                        |
|----------|--------------|------------------------------|
| sid      | INT          | Primary key, auto-increment  |
| sname    | VARCHAR(45)  | Not null                     |
| phone    | BIGINT       | Not null, unique             |
| email    | VARCHAR(45)  | Not null, unique             |
| branch   | VARCHAR(45)  | Not null                     |
| location | VARCHAR(45)  | Not null                     |
| password | VARCHAR(45)  | Not null                     |
| date     | DATETIME     | Set to the signup time       |

## API Endpoints

All endpoints return JSON, for example `{"ok": true}` or `{"ok": false, "message": "..."}`.

| Method | URL         | Parameters                                                    | Access        |
|--------|-------------|---------------------------------------------------------------|---------------|
| POST   | `/signup`   | `sname`, `phno`, `email`, `branch`, `location`, `password`, `confirm` | Public |
| POST   | `/login`    | `phno`, `password`                                            | Public        |
| POST   | `/forgot`   | `email`, `phno`                                               | Public        |
| GET    | `/profile`  | none                                                          | Logged in     |
| POST   | `/update`   | `sname`, `branch`, `location`                                 | Logged in     |
| POST   | `/delete`   | none                                                          | Logged in     |
| POST   | `/logout`   | none                                                          | Logged in     |
| GET    | `/students` | none                                                          | Admin (sid 1) |
| POST   | `/students` | `sid` (deletes that student)                                  | Admin (sid 1) |

## Setup

1. Install **JDK 17 or later**, **MySQL** (running on `localhost:3306`) and **Apache Tomcat 10.1**.
2. Run [`schema.sql`](schema.sql) in MySQL Workbench (or `mysql -u root -p < schema.sql`) to create the `studentapp` database and `student` table.
3. Open `src/main/java/com/dcl/connect/Connect.java` and set the database URL, username and password for your machine.
4. Make sure the MySQL Connector/J jar is in `src/main/webapp/WEB-INF/lib`. Tomcat only sees jars in that folder.
5. In Eclipse, import the project as a Dynamic Web Project and add it to a Tomcat 10.1 server (Servers tab, then Add and Remove). Clean the server and start it.
6. Open `http://localhost:8080/StudentManagement/index.html`.

## How to Use

1. Click **Sign up** and register. **The first student to sign up gets `sid = 1` and becomes the admin.**
2. Log in with your phone number and password.
3. Students see their profile and can update or delete their details. The admin is taken to the admin page, which lists all students and lets the admin delete any of them.

## Known Limitations

- Passwords are stored in plain text, and "Forgot password" shows the password on screen. A production version would hash passwords (for example with BCrypt), widen the `password` column, and use a reset link instead.
- Database credentials are written directly in `Connect.java`. A production version would read them from environment variables or a config file.
- `StudentDaoImp` opens a new database connection each time it is created and does not close it. A connection pool would be better.
- Admin rights are tied to `sid = 1` rather than to a role column in the database.
- Students cannot change their phone number, email or password after signing up.

## Author

Roshan
GitHub: [Roshanshetty04](https://github.com/Roshanshetty04)
