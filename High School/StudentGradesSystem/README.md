# Student Grades System

A Java Swing application for student profiles, courses, and grades, stored in SQLite. Students can view their own grades and chart. Administrators can add, edit, and delete students, manage courses, and update marks.

## Run

Requires JDK 17 or newer and a graphical desktop. From this folder on Windows:

```text
mkdir build
javac -encoding UTF-8 -cp "lib/*" -d build src/*.java
java -cp "build;lib/*" MainFrame
```

On macOS/Linux, use `java -cp "build:lib/*" MainFrame` for the last command.

The SQLite JDBC, JFreeChart, and JCommon runtime jars are included in `lib/`.

On first launch, the application creates `BL_SIS.db` with fictional demo records. Choose the matching account type when signing in:

- Student: `demo_student` / `demo_student_password`
- Administrator: `demo_admin` / `demo_admin_password`

Use a positive student ID when adding a student. Dates use YYYY-MM-DD; marks must be between 0 and 100. Leave the password blank during a profile edit to keep it unchanged. New passwords are hashed. Existing plaintext passwords in an older database remain readable for compatibility.

Changes save directly to the database. Course names and teachers are shared across enrolled students; marks belong to individual students. Back up your database before making changes. This is a local academic demo, not a production student-records service.
