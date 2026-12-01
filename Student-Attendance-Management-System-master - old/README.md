# Student Attendance Management System (SAMS)

A Java Swing Desktop Application for managing student attendance, converted to run seamlessly with **MySQL (via XAMPP)**.

---

## 🚀 Quick Start (1-Click Run)

1. **Make sure MySQL is running in XAMPP:**
   - Open **XAMPP Control Panel**.
   - Ensure the **MySQL** module is started (green).

2. **Run the Application:**
   - Double-click **`run.bat`** in this project folder.
   - The GUI window will open.

3. **Login Credentials:**
   - **Username:** `admin`
   - **Password:** `adminpass`

---

## 🛠️ Requirements & Setup Details

### 1. Java (JDK)
- Installed at: `C:\Users\aksha\jdk-17` (Amazon Corretto JDK 17 LTS).
- `JAVA_HOME` and system `PATH` are already configured.

### 2. Database (MySQL / XAMPP)
- **Database Name:** `sams_db`
- **Host:** `localhost:3306`
- **User:** `root`
- **Password:** *(empty)*
- **Schema File:** [`setup_mysql.sql`](setup_mysql.sql)
  *(Already imported into your local MySQL! If you ever reinstall or reset your database, run `mysql -u root < setup_mysql.sql` or import it via phpMyAdmin).*

### 3. Centralized Connection
All database calls are managed through [`src/sams/DBConnection.java`](src/sams/DBConnection.java). If you ever change your MySQL port, username, or password, you only need to edit it in that single file.

---

## 💻 Running in Apache NetBeans (Optional)

If you prefer opening the project in **NetBeans**:
1. Open NetBeans.
2. Go to **File > Open Project** and choose this project folder.
3. The project libraries (`AbsoluteLayout.jar` and `mysql-connector-j-8.3.0.jar`) are included in the `lib/` folder.
4. Right-click the project > **Run** (or press **F6**).
