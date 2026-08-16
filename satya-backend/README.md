# Satya ki Rah — volunteer backend (Servlet + JDBC)

Plain Java. No Spring. Just a servlet talking to Postgres over JDBC.

## 1. Create the database and table

```sql
CREATE DATABASE satyakirah;

\c satyakirah

CREATE TABLE volunteers (
  id SERIAL PRIMARY KEY,
  name TEXT NOT NULL,
  phone TEXT NOT NULL,
  email TEXT,
  city TEXT NOT NULL,
  state TEXT NOT NULL,
  age INT,
  areas TEXT,
  availability TEXT NOT NULL,
  why TEXT NOT NULL,
  referral TEXT,
  submitted_at TIMESTAMP DEFAULT now()
);
```

## 2. Configure the connection

`DbUtil.java` reads these environment variables (falls back to local defaults if unset):

```
DB_URL=jdbc:postgresql://localhost:5432/satyakirah
DB_USER=skrapp
DB_PASSWORD=your_password
```

On the live server, set these before starting Tomcat, e.g. in `/opt/tomcat/bin/setenv.sh`:

```bash
export DB_URL="jdbc:postgresql://localhost:5432/satyakirah"
export DB_USER="skrapp"
export DB_PASSWORD="your_password"
```

## 3. Build and deploy

```bash
mvn clean package
scp target/volunteers.war root@your-server-ip:/opt/tomcat/webapps/
```

Tomcat auto-deploys it. The API is now live at:

```
http://your-server-ip:8080/volunteers/volunteers
```

## 4. Endpoints

| Method | URL                              | Purpose                          |
|--------|-----------------------------------|-----------------------------------|
| POST   | /volunteers                      | Submit a new volunteer signup    |
| GET    | /volunteers                      | List all volunteers (admin use)  |
| GET    | /volunteers?mode=count           | Just the live headcount          |

**POST body example:**

```json
{
  "name": "Aarav Sharma",
  "phone": "9876543210",
  "email": "aarav@example.com",
  "city": "Jaipur",
  "state": "Rajasthan",
  "age": 24,
  "areas": ["Education", "Environment"],
  "availability": "Weekends only",
  "why": "I want to help my community directly.",
  "referral": "Instagram"
}
```

## 5. Before going properly live

- Change `ALLOWED_ORIGIN` in `VolunteerServlet.java` from `"*"` to your real form's domain.
- Put nginx + certbot in front of Tomcat for HTTPS.
- Consider a simple API key check on POST if you want to stop spam signups.

## 6. Connect the join form

In the HTML form's JavaScript, replace the `window.storage` calls with:

```js
fetch('https://api.satyakirah.org/volunteers', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify(entry)
});
```
