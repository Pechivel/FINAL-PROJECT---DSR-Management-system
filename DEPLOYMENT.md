# Deployment Instructions for DSR Management System

## Prerequisites
- Java 21+
- Node.js 18+ and npm
- MySQL 8.0+ Server

## 1. Database Setup
1. Log into your MySQL server as root.
2. Execute the `schema.sql` file located in the root directory to create the `dsr_db` and tables.
   ```bash
   mysql -u root -p < schema.sql
   ```
3. Execute the `sample_data.sql` file to populate initial locations and roles.
   ```bash
   mysql -u root -p < sample_data.sql
   ```

## 2. Backend (Spring Boot) Deployment
1. Navigate to the `backend-dsr` directory.
2. Update `src/main/resources/application.properties` with your database credentials (username/password) if different from `root`/`root`.
3. Build the application:
   ```bash
   mvn clean package -DskipTests
   ```
4. Run the generated `.jar` file:
   ```bash
   java -jar target/dsr-system-0.0.1-SNAPSHOT.jar
   ```
5. The backend API will be running on `http://localhost:8080`.

## 3. Frontend (Angular) Deployment
1. Navigate to the `frontend-dsr` directory.
2. Install dependencies:
   ```bash
   npm install
   ```
3. Ensure the environment variables in `src/environments/` point to `http://localhost:8080/api` (this was hardcoded for the demo scaffolding).
4. Build the production application:
   ```bash
   npm run build --prod
   ```
5. The generated output in the `dist/` folder can be hosted on Nginx, Apache, or any static file server.
6. For local testing, run:
   ```bash
   npm start
   ```
   and access `http://localhost:4200`

## 4. Default Credentials (from Sample Data)
- **Role**: DGP -> Username: `dgp_admin` | Password: `password`
- **Role**: CRB -> Username: `crb_avadi` | Password: `password`
- **Role**: Police Station -> Username: `sho_t2` | Password: `password`

## Security Considerations
- Change the `app.jwt.secret` property in production to a highly secure 256-bit key.
- Setup HTTPS / SSL certificates for the backend and frontend domains.
- Update CORS configuration in `WebSecurityConfig` and Controllers to restrict `*` access to specific trusted domains.
