import java.sql.*;
import java.io.*;
import java.util.Properties;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentJDBC extends JFrame {

    Connection con;
    JTextField rollField, nameField, attendanceField;
    JTable table;
    DefaultTableModel model;

    public StudentJDBC() {

        try {
            Properties p = new Properties();
            FileInputStream f = new FileInputStream("db.properties");
            p.load(f);
            f.close();

            con = DriverManager.getConnection(
                p.getProperty("db.url"),
                p.getProperty("db.user"),
                p.getProperty("db.password")
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            return;
        }

        setTitle("Student Attendance System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel(
            "STUDENT ATTENDANCE",
            SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel input = new JPanel(new GridLayout(3, 2, 10, 10));

        input.add(new JLabel("RTU Roll No:"));
        rollField = new JTextField();
        input.add(rollField);

        input.add(new JLabel("Name:"));
        nameField = new JTextField();
        input.add(nameField);

        input.add(new JLabel("Attendance:"));
        attendanceField = new JTextField();
        input.add(attendanceField);

        JButton add = new JButton("New Entry");
        JButton view = new JButton("See All Data");
        JButton update = new JButton("Update Attendance");
        JButton delete = new JButton("Delete Entry");
        JButton exit = new JButton("Exit");

        JPanel buttons = new JPanel();
        buttons.add(add);
        buttons.add(view);
        buttons.add(update);
        buttons.add(delete);
        buttons.add(exit);

        model = new DefaultTableModel(
            new String[]{"RTU Roll No", "Name", "Attendance"}, 0
        );

        table = new JTable(model);

        JPanel top = new JPanel(new BorderLayout());
        top.add(title, BorderLayout.NORTH);
        top.add(input, BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        add.addActionListener(e -> addStudent());
        view.addActionListener(e -> viewStudents());
        update.addActionListener(e -> updateAttendance());
        delete.addActionListener(e -> deleteStudent());

        exit.addActionListener(e -> {
            try {
                con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            System.exit(0);
        });

        setVisible(true);
    }

    void addStudent() {
        try {
            String roll = rollField.getText();
            String name = nameField.getText();
            double att = Double.parseDouble(
                attendanceField.getText()
            );

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO student VALUES (?, ?, ?)"
            );

            ps.setString(1, roll);
            ps.setString(2, name);
            ps.setDouble(3, att);

            ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(this, "Student added!");
            clear();
            viewStudents();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void viewStudents() {
        try {
            model.setRowCount(0);

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM student");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("rtu_roll_no"),
                    rs.getString("name"),
                    rs.getDouble("attendance")
                });
            }

            rs.close();
            st.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void updateAttendance() {
        try {
            String roll = rollField.getText();
            double att = Double.parseDouble(
                attendanceField.getText()
            );

            PreparedStatement ps = con.prepareStatement(
                "UPDATE student SET attendance=? " +
                "WHERE rtu_roll_no=?"
            );

            ps.setDouble(1, att);
            ps.setString(2, roll);

            int rows = ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(
                this,
                rows > 0
                    ? "Attendance updated!"
                    : "Student not found!"
            );

            clear();
            viewStudents();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void deleteStudent() {
        try {
            String roll = rollField.getText();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM student WHERE rtu_roll_no=?"
            );

            ps.setString(1, roll);

            int rows = ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(
                this,
                rows > 0
                    ? "Student deleted!"
                    : "Student not found!"
            );

            clear();
            viewStudents();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void clear() {
        rollField.setText("");
        nameField.setText("");
        attendanceField.setText("");
    }

    public static void main(String[] args) {
        new StudentJDBC();
    }
}