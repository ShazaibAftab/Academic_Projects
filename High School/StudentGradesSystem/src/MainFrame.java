import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

public class MainFrame extends JFrame
{
    private final Database database;
    private final Color accent = new Color(35, 67, 102);
    private final JLabel status = new JLabel(" ");
    private JTable studentTable;
    private JTextField username;
    private JPasswordField password;
    private JComboBox<String> role;

    public MainFrame() throws SQLException
    {
        database = new Database();
        setTitle("Student Information System");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(900, 620));
        setSize(1060, 740);
        setLocationRelativeTo(null);
        showLogin();
    }

    private JPanel page(String title, String subtitle)
    {
        JPanel panel = new JPanel(new BorderLayout(16, 16));
        panel.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));
        JPanel heading = new JPanel(new GridLayout(0, 1, 0, 6));
        JLabel label = new JLabel(title);
        label.setFont(new Font("SansSerif", Font.BOLD, 26));
        label.setForeground(accent);
        heading.add(label);
        heading.add(new JLabel(subtitle));
        panel.add(heading, BorderLayout.NORTH);
        return panel;
    }

    private void display(JPanel panel)
    {
        setContentPane(panel);
        revalidate();
        repaint();
    }

    private JButton button(String text, Runnable action)
    {
        JButton button = new JButton(text);
        button.setName(text);
        button.addActionListener(e -> action.run());
        return button;
    }

    private void error(Exception e)
    {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Please check your entry", JOptionPane.ERROR_MESSAGE);
    }

    private JTable table(String[] columns, List<String[]> rows)
    {
        DefaultTableModel model = new DefaultTableModel(columns, 0)
        {
            @Override
            public boolean isCellEditable(int row, int column)
            {
                return false;
            }
        };
        for (String[] row : rows) model.addRow(row);
        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setAutoCreateRowSorter(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        return table;
    }

    private void showLogin()
    {
        JPanel panel = page("Student Information System", "Sign in to view your grades or manage student records.");
        JPanel form = new JPanel(new GridLayout(0, 2, 12, 16));
        username = new JTextField(22);
        username.setName("Username");
        password = new JPasswordField(22);
        password.setName("Password");
        role = new JComboBox<>(new String[]{"Student", "Administrator"});
        role.setName("Role");
        form.add(new JLabel("Username"));
        form.add(username);
        form.add(new JLabel("Password"));
        form.add(password);
        form.add(new JLabel("Account type"));
        form.add(role);
        JPanel centered = new JPanel(new GridBagLayout());
        centered.add(form);
        panel.add(centered, BorderLayout.CENTER);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(new JLabel("Local academic demonstration. Use fictional student information."), BorderLayout.WEST);
        JButton login = button("Sign in", this::login);
        bottom.add(login, BorderLayout.EAST);
        panel.add(bottom, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(login);
        display(panel);
    }

    private void login()
    {
        String user = username.getText().trim();
        String pass = new String(password.getPassword());
        try
        {
            boolean admin = role.getSelectedIndex() == 1;
            boolean valid = admin ? database.verifyLoginAdmins(user, pass) : database.verifyLoginStudents(user, pass);
            if (!valid)
            {
                throw new IllegalArgumentException("The username, password, or account type is incorrect.");
            }
            password.setText("");
            getRootPane().setDefaultButton(null);
            if (admin) showAdmin();
            else showStudent(database.getStudentID(user), false);
        }
        catch (SQLException | IllegalArgumentException e)
        {
            error(e);
        }
    }

    private String selectedStudent()
    {
        int row = studentTable.getSelectedRow();
        if (row < 0) throw new IllegalArgumentException("Select a student first.");
        return studentTable.getModel().getValueAt(studentTable.convertRowIndexToModel(row), 0).toString();
    }

    private void showAdmin()
    {
        try
        {
            JPanel panel = page("Student records", "Select a student to view grades, edit their profile, or manage enrolment.");
            studentTable = table(new String[]{"ID", "First name", "Last name", "Username", "Date of birth", "Address"}, database.getStudents());
            studentTable.setName("Students");
            panel.add(new JScrollPane(studentTable), BorderLayout.CENTER);
            JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
            actions.add(button("Add student", () -> studentForm(null)));
            actions.add(button("Edit profile", () -> withStudent(this::studentForm)));
            actions.add(button("View grades", () -> withStudent(id -> showStudent(id, true))));
            actions.add(button("Delete student", () -> withStudent(this::deleteStudent)));
            actions.add(button("Courses", this::courseForm));
            actions.add(button("Sign out", this::showLogin));
            JPanel bottom = new JPanel(new BorderLayout(0, 12));
            bottom.add(actions, BorderLayout.NORTH);
            bottom.add(status, BorderLayout.SOUTH);
            panel.add(bottom, BorderLayout.SOUTH);
            display(panel);
        }
        catch (SQLException e)
        {
            error(e);
        }
    }

    private void withStudent(java.util.function.Consumer<String> action)
    {
        try
        {
            action.accept(selectedStudent());
        }
        catch (IllegalArgumentException e)
        {
            error(e);
        }
    }

    private void studentForm(String id)
    {
        try
        {
            String[] values = id == null ? new String[]{"", "", "", "", "", ""} : database.getStudent(id);
            String[] labels = {"Student ID", "First name", "Last name", "Username", "Date of birth (YYYY-MM-DD)", "Address", "Password"};
            JTextField[] fields = new JTextField[labels.length];
            JPanel form = new JPanel(new GridLayout(0, 2, 12, 12));
            for (int i = 0; i < labels.length; i++)
            {
                fields[i] = i == 6 ? new JPasswordField(22) : new JTextField(values[i], 22);
                fields[i].setName(labels[i]);
                form.add(new JLabel(labels[i]));
                form.add(fields[i]);
            }
            fields[0].setEditable(id == null);
            if (id != null) fields[6].setToolTipText("Leave blank to keep the existing password.");
            while (JOptionPane.showConfirmDialog(this, form, id == null ? "Add student" : "Edit profile", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION)
            {
                try
                {
                    String pass = new String(((JPasswordField) fields[6]).getPassword());
                    if (id == null)
                    {
                        database.addStudent(fields[0].getText(), fields[1].getText(), fields[2].getText(), fields[3].getText(), pass, fields[4].getText(), fields[5].getText());
                    }
                    else
                    {
                        database.updateStudent(id, fields[1].getText(), fields[2].getText(), fields[3].getText(), pass, fields[4].getText(), fields[5].getText());
                    }
                    status.setText("Student record saved.");
                    showAdmin();
                    return;
                }
                catch (SQLException | IllegalArgumentException e)
                {
                    error(e);
                }
            }
        }
        catch (SQLException e)
        {
            error(e);
        }
    }

    private void deleteStudent(String id)
    {
        if (JOptionPane.showConfirmDialog(this, "Delete this student and all of their marks?", "Confirm deletion", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try
        {
            database.deleteStudent(id);
            status.setText("Student record deleted.");
            showAdmin();
        }
        catch (SQLException e)
        {
            error(e);
        }
    }

    private void courseForm()
    {
        try
        {
            List<String[]> courses = database.getCourses();
            JComboBox<String> selection = new JComboBox<>();
            selection.addItem("New course");
            for (String[] course : courses) selection.addItem(course[0] + " - " + course[1]);
            JTextField id = new JTextField();
            JTextField name = new JTextField();
            JTextField teacher = new JTextField();
            id.setName("Course ID");
            name.setName("Course name");
            teacher.setName("Teacher");
            selection.addActionListener(e ->
            {
                int index = selection.getSelectedIndex() - 1;
                String[] course = index < 0 ? new String[]{"", "", ""} : courses.get(index);
                id.setText(course[0]);
                name.setText(course[1]);
                teacher.setText(course[2]);
                id.setEditable(index < 0);
            });
            JPanel form = new JPanel(new GridLayout(0, 2, 12, 12));
            form.add(new JLabel("Select course"));
            form.add(selection);
            form.add(new JLabel("Course ID"));
            form.add(id);
            form.add(new JLabel("Course name"));
            form.add(name);
            form.add(new JLabel("Teacher"));
            form.add(teacher);
            while (JOptionPane.showConfirmDialog(this, form, "Courses (shared across students)", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION)
            {
                try
                {
                    if (selection.getSelectedIndex() == 0)
                    {
                        for (String[] course : courses)
                        {
                            if (course[0].equals(id.getText().trim())) throw new IllegalArgumentException("That course ID already exists. Select it to edit the course.");
                        }
                    }
                    database.saveCourse(id.getText(), name.getText(), teacher.getText());
                    status.setText("Course saved.");
                    return;
                }
                catch (SQLException | IllegalArgumentException e)
                {
                    error(e);
                }
            }
        }
        catch (SQLException e)
        {
            error(e);
        }
    }

    private void showStudent(String id, boolean admin)
    {
        try
        {
            String[] student = database.getStudent(id);
            List<String[]> marks = database.getMarks(id);
            double total = 0;
            int count = 0;
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            for (String[] row : marks)
            {
                if (row[3] == null) continue;
                double value = Double.parseDouble(row[3]);
                total += value;
                count++;
                dataset.addValue(value, "Mark", row[1] + " (" + row[0] + ")");
            }
            String average = count == 0 ? "No marks recorded" : String.format("Average: %.2f%%", total / count);
            JPanel panel = page(student[1] + " " + student[2], "Student " + id + "  |  " + student[3] + "  |  " + average);
            JTable marksTable = table(new String[]{"Course ID", "Course", "Teacher", "Mark (%)"}, marks);
            marksTable.setName("Marks");
            ChartPanel chart = new ChartPanel(ChartFactory.createBarChart("Course marks", "Course", "Mark (%)", dataset, PlotOrientation.VERTICAL, false, true, false));
            chart.getChart().setBackgroundPaint(Color.WHITE);
            chart.getChart().getCategoryPlot().setBackgroundPaint(Color.WHITE);
            chart.getChart().getCategoryPlot().setRangeGridlinePaint(new Color(220, 225, 230));
            org.jfree.chart.renderer.category.BarRenderer renderer = (org.jfree.chart.renderer.category.BarRenderer) chart.getChart().getCategoryPlot().getRenderer();
            renderer.setBarPainter(new org.jfree.chart.renderer.category.StandardBarPainter());
            renderer.setShadowVisible(false);
            renderer.setSeriesPaint(0, accent);
            chart.getChart().getCategoryPlot().getRangeAxis().setRange(0, 100);
            JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(marksTable), chart);
            split.setResizeWeight(0.45);
            split.setDividerLocation(240);
            panel.add(split, BorderLayout.CENTER);
            JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
            if (admin)
            {
                actions.add(button("Add or update mark", () -> markForm(id)));
                actions.add(button("Remove enrolment", () ->
                {
                    int selected = marksTable.getSelectedRow();
                    if (selected < 0)
                    {
                        error(new IllegalArgumentException("Select a course first."));
                        return;
                    }
                    String courseID = marksTable.getValueAt(selected, 0).toString();
                    if (JOptionPane.showConfirmDialog(this, "Remove this course and its mark from the student?", "Confirm removal", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
                    try
                    {
                        database.removeMark(id, courseID);
                        showStudent(id, true);
                    }
                    catch (SQLException e)
                    {
                        error(e);
                    }
                }));
                actions.add(button("Back to students", this::showAdmin));
            }
            else
            {
                actions.add(button("Sign out", this::showLogin));
            }
            panel.add(actions, BorderLayout.SOUTH);
            display(panel);
        }
        catch (SQLException | IllegalArgumentException e)
        {
            error(e);
        }
    }

    private void markForm(String studentID)
    {
        try
        {
            List<String[]> courses = database.getCourses();
            if (courses.isEmpty()) throw new IllegalArgumentException("Add a course from the Courses button first.");
            JComboBox<String> selection = new JComboBox<>();
            for (String[] course : courses) selection.addItem(course[0] + " - " + course[1]);
            JTextField mark = new JTextField();
            mark.setName("Mark");
            JPanel form = new JPanel(new GridLayout(0, 2, 12, 12));
            form.add(new JLabel("Course"));
            form.add(selection);
            form.add(new JLabel("Mark (0-100)"));
            form.add(mark);
            while (JOptionPane.showConfirmDialog(this, form, "Student mark", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION)
            {
                try
                {
                    database.saveMark(studentID, courses.get(selection.getSelectedIndex())[0], mark.getText());
                    showStudent(studentID, true);
                    return;
                }
                catch (SQLException | IllegalArgumentException e)
                {
                    error(e);
                }
            }
        }
        catch (SQLException | IllegalArgumentException e)
        {
            error(e);
        }
    }

    @Override
    public void dispose()
    {
        try
        {
            database.close();
        }
        catch (SQLException e)
        {
            System.err.println("Could not close the database: " + e.getMessage());
        }
        super.dispose();
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
            try
            {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                UIManager.put("Label.font", new Font("SansSerif", Font.PLAIN, 14));
                UIManager.put("Button.font", new Font("SansSerif", Font.PLAIN, 14));
                UIManager.put("TextField.font", new Font("SansSerif", Font.PLAIN, 14));
                new MainFrame().setVisible(true);
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null, "Could not start: " + e.getMessage());
            }
        });
    }
}
