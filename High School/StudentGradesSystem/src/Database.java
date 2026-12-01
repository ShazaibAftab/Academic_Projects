import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.security.SecureRandom;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class Database implements AutoCloseable
{
    private final Connection conn;

    public Database() throws SQLException
    {
        this("BL_SIS.db");
    }

    public Database(String filename) throws SQLException
    {
        boolean createDemo = !new java.io.File(filename).exists();
        conn = DriverManager.getConnection("jdbc:sqlite:" + filename);

        try (Statement stmt = conn.createStatement())
        {
            stmt.execute("PRAGMA foreign_keys = ON");
            stmt.execute("PRAGMA busy_timeout = 5000");
            stmt.execute("CREATE TABLE IF NOT EXISTS tblStudents (StuID INTEGER PRIMARY KEY AUTOINCREMENT, FirstName TEXT, LastName TEXT, UserName TEXT, Password TEXT, DOB TEXT, Address TEXT)");
            stmt.execute("CREATE TABLE IF NOT EXISTS tblAdmins (UserID TEXT PRIMARY KEY, FirstName TEXT, LastName TEXT, Password TEXT, DOB TEXT)");
            stmt.execute("CREATE TABLE IF NOT EXISTS tblCourses (CourseID INTEGER PRIMARY KEY, CourseName TEXT, CourseTeacher TEXT)");
            stmt.execute("CREATE TABLE IF NOT EXISTS tblMarks (StuID INTEGER REFERENCES tblStudents(StuID), ClassID INTEGER REFERENCES tblCourses(CourseID), Marks REAL)");
        }

        if (createDemo)
        {
            addStudent("1", "Demo", "Student", "demo_student", "demo_student_password", "2005-01-01", "Demo address");
            try (PreparedStatement stmt = conn.prepareStatement("INSERT INTO tblAdmins VALUES (?, ?, ?, ?, ?)"))
            {
                stmt.setString(1, "demo_admin");
                stmt.setString(2, "Demo");
                stmt.setString(3, "Admin");
                stmt.setString(4, hashPassword("demo_admin_password"));
                stmt.setString(5, "2000-01-01");
                stmt.executeUpdate();
            }
            saveCourse("1", "Programming", "Demo Teacher");
            saveMark("1", "1", "80");
        }
    }

    private static String required(String value, String label)
    {
        if (value == null || value.trim().isEmpty())
        {
            throw new IllegalArgumentException(label + " is required.");
        }
        return value.trim();
    }

    private static int positiveID(String value)
    {
        try
        {
            int id = Integer.parseInt(value.trim());
            if (id > 0) return id;
        }
        catch (NumberFormatException e)
        {
            // The same validation message is used for non-numeric and negative IDs.
        }
        throw new IllegalArgumentException("IDs must be positive integers.");
    }

    private static String hashPassword(String password)
    {
        try
        {
            byte[] salt = new byte[16];
            new SecureRandom().nextBytes(salt);
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 120000, 256);
            byte[] hash = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            spec.clearPassword();
            return "pbkdf2$120000$" + Base64.getEncoder().encodeToString(salt) + "$" + Base64.getEncoder().encodeToString(hash);
        }
        catch (java.security.GeneralSecurityException e)
        {
            throw new IllegalStateException("Password hashing is unavailable.", e);
        }
    }

    private static boolean passwordMatches(String supplied, String stored)
    {
        if (stored == null || supplied == null) return false;
        if (!stored.startsWith("pbkdf2$"))
        {
            return MessageDigest.isEqual(supplied.getBytes(java.nio.charset.StandardCharsets.UTF_8), stored.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        }
        try
        {
            String[] parts = stored.split("\\$");
            int iterations = Integer.parseInt(parts[1]);
            if (parts.length != 4 || iterations < 1 || iterations > 1000000) return false;
            byte[] salt = Base64.getDecoder().decode(parts[2]);
            byte[] expected = Base64.getDecoder().decode(parts[3]);
            PBEKeySpec spec = new PBEKeySpec(supplied.toCharArray(), salt, iterations, 256);
            byte[] actual = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            spec.clearPassword();
            return MessageDigest.isEqual(actual, expected);
        }
        catch (java.security.GeneralSecurityException | IllegalArgumentException | IndexOutOfBoundsException e)
        {
            return false;
        }
    }

    public boolean verifyLoginStudents(String username, String password) throws SQLException
    {
        return verifyLogin(username, password, false);
    }

    public boolean verifyLoginAdmins(String username, String password) throws SQLException
    {
        return verifyLogin(username, password, true);
    }

    private boolean verifyLogin(String username, String password, boolean admin) throws SQLException
    {
        String query = admin ? "SELECT Password FROM tblAdmins WHERE UserID = ?" : "SELECT Password FROM tblStudents WHERE UserName = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query))
        {
            stmt.setString(1, username.trim());
            try (ResultSet rs = stmt.executeQuery())
            {
                return rs.next() && passwordMatches(password, rs.getString(1));
            }
        }
    }

    private List<String[]> query(String sql, String parameter) throws SQLException
    {
        List<String[]> rows = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement(sql))
        {
            if (parameter != null) stmt.setString(1, parameter);
            try (ResultSet rs = stmt.executeQuery())
            {
                int columns = rs.getMetaData().getColumnCount();
                while (rs.next())
                {
                    String[] row = new String[columns];
                    for (int i = 0; i < columns; i++) row[i] = rs.getString(i + 1);
                    rows.add(row);
                }
            }
        }
        return rows;
    }

    public List<String[]> getStudents() throws SQLException
    {
        return query("SELECT StuID, FirstName, LastName, UserName, DOB, Address FROM tblStudents ORDER BY StuID", null);
    }

    public String[] getStudent(String id) throws SQLException
    {
        List<String[]> rows = query("SELECT StuID, FirstName, LastName, UserName, DOB, Address FROM tblStudents WHERE StuID = ?", id);
        if (rows.isEmpty()) throw new IllegalArgumentException("Student not found.");
        return rows.get(0);
    }

    public String getStudentID(String username) throws SQLException
    {
        List<String[]> rows = query("SELECT StuID FROM tblStudents WHERE UserName = ?", username);
        if (rows.isEmpty()) throw new IllegalArgumentException("Student not found.");
        return rows.get(0)[0];
    }

    public List<String[]> getCourses() throws SQLException
    {
        return query("SELECT CourseID, CourseName, CourseTeacher FROM tblCourses ORDER BY CourseID", null);
    }

    public List<String[]> getMarks(String studentID) throws SQLException
    {
        return query("SELECT CourseID, CourseName, CourseTeacher, Marks FROM tblCourses JOIN tblMarks ON CourseID = ClassID WHERE StuID = ? ORDER BY CourseID", studentID);
    }

    public void addStudent(String id, String first, String last, String username, String password, String dob, String address) throws SQLException
    {
        saveStudent(id, first, last, username, required(password, "Password"), dob, address, true);
    }

    public void updateStudent(String id, String first, String last, String username, String password, String dob, String address) throws SQLException
    {
        saveStudent(id, first, last, username, password, dob, address, false);
    }

    private void saveStudent(String id, String first, String last, String username, String password, String dob, String address, boolean create) throws SQLException
    {
        int number = positiveID(id);
        first = required(first, "First name");
        last = required(last, "Last name");
        username = required(username, "Username");
        if (dob != null && !dob.trim().isEmpty())
        {
            try
            {
                java.time.LocalDate.parse(dob.trim());
            }
            catch (java.time.format.DateTimeParseException e)
            {
                throw new IllegalArgumentException("Use YYYY-MM-DD for the date of birth.");
            }
        }
        try (PreparedStatement stmt = conn.prepareStatement("SELECT StuID FROM tblStudents WHERE UserName = ? AND StuID <> ?"))
        {
            stmt.setString(1, username);
            stmt.setInt(2, number);
            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next()) throw new IllegalArgumentException("That student username is already in use.");
            }
        }
        String query = create ? "INSERT INTO tblStudents (FirstName, LastName, UserName, DOB, Address, Password, StuID) VALUES (?, ?, ?, ?, ?, ?, ?)" : "UPDATE tblStudents SET FirstName=?, LastName=?, UserName=?, DOB=?, Address=?, Password=COALESCE(?, Password) WHERE StuID=?";
        try (PreparedStatement stmt = conn.prepareStatement(query))
        {
            stmt.setString(1, first);
            stmt.setString(2, last);
            stmt.setString(3, username);
            stmt.setString(4, dob == null ? "" : dob.trim());
            stmt.setString(5, address == null ? "" : address.trim());
            stmt.setString(6, password == null || password.isEmpty() ? null : hashPassword(password));
            stmt.setInt(7, number);
            if (stmt.executeUpdate() != 1) throw new SQLException("Student was not saved.");
        }
    }

    public void deleteStudent(String id) throws SQLException
    {
        positiveID(id);
        conn.setAutoCommit(false);
        try
        {
            try (PreparedStatement stmt = conn.prepareStatement("DELETE FROM tblMarks WHERE StuID = ?"))
            {
                stmt.setString(1, id);
                stmt.executeUpdate();
            }
            try (PreparedStatement stmt = conn.prepareStatement("DELETE FROM tblStudents WHERE StuID = ?"))
            {
                stmt.setString(1, id);
                if (stmt.executeUpdate() != 1) throw new SQLException("Student not found.");
            }
            conn.commit();
        }
        catch (SQLException e)
        {
            conn.rollback();
            throw e;
        }
        finally
        {
            conn.setAutoCommit(true);
        }
    }

    public void saveCourse(String id, String name, String teacher) throws SQLException
    {
        int number = positiveID(id);
        name = required(name, "Course name");
        teacher = required(teacher, "Teacher");
        try (PreparedStatement stmt = conn.prepareStatement("INSERT INTO tblCourses (CourseID, CourseName, CourseTeacher) VALUES (?, ?, ?) ON CONFLICT(CourseID) DO UPDATE SET CourseName=excluded.CourseName, CourseTeacher=excluded.CourseTeacher"))
        {
            stmt.setInt(1, number);
            stmt.setString(2, name);
            stmt.setString(3, teacher);
            stmt.executeUpdate();
        }
    }

    public void saveMark(String studentID, String courseID, String value) throws SQLException
    {
        positiveID(studentID);
        positiveID(courseID);
        double mark;
        try
        {
            mark = Double.parseDouble(value.trim());
        }
        catch (NumberFormatException e)
        {
            throw new IllegalArgumentException("Enter a numeric mark from 0 to 100.");
        }
        if (!Double.isFinite(mark) || mark < 0 || mark > 100)
        {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        conn.setAutoCommit(false);
        try
        {
            try (PreparedStatement stmt = conn.prepareStatement("DELETE FROM tblMarks WHERE StuID = ? AND ClassID = ?"))
            {
                stmt.setString(1, studentID);
                stmt.setString(2, courseID);
                stmt.executeUpdate();
            }
            try (PreparedStatement stmt = conn.prepareStatement("INSERT INTO tblMarks (StuID, ClassID, Marks) VALUES (?, ?, ?)"))
            {
                stmt.setString(1, studentID);
                stmt.setString(2, courseID);
                stmt.setDouble(3, mark);
                stmt.executeUpdate();
            }
            conn.commit();
        }
        catch (SQLException e)
        {
            conn.rollback();
            throw e;
        }
        finally
        {
            conn.setAutoCommit(true);
        }
    }

    public void removeMark(String studentID, String courseID) throws SQLException
    {
        try (PreparedStatement stmt = conn.prepareStatement("DELETE FROM tblMarks WHERE StuID = ? AND ClassID = ?"))
        {
            stmt.setString(1, studentID);
            stmt.setString(2, courseID);
            stmt.executeUpdate();
        }
    }

    @Override
    public void close() throws SQLException
    {
        conn.close();
    }
}
