//package Student;

import javax.swing.*;
import java.awt.*;

public class ResultPage extends JFrame {

    JTextField txtID, txtName, txtMarks;
    JButton btnPublish;

    public ResultPage() {

        setTitle("Publish Result");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Publish Student Result", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(80, 20, 250, 30);
        add(title);

        // Student ID
        JLabel lblID = new JLabel("Student ID:");
        lblID.setBounds(50, 80, 100, 25);
        add(lblID);

        txtID = new JTextField();
        txtID.setBounds(160, 80, 150, 25);
        add(txtID);

        // Student Name
        JLabel lblName = new JLabel("Student Name:");
        lblName.setBounds(50, 120, 100, 25);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(160, 120, 150, 25);
        add(txtName);

        // Total Marks
        JLabel lblMarks = new JLabel("Total Marks:");
        lblMarks.setBounds(50, 160, 100, 25);
        add(lblMarks);

        txtMarks = new JTextField();
        txtMarks.setBounds(160, 160, 150, 25);
        add(txtMarks);

        // Button
        btnPublish = new JButton("Publish Result");
        btnPublish.setBounds(120, 220, 150, 35);
        add(btnPublish);

        btnPublish.addActionListener(e -> publishResult());
    }

    private void publishResult() {
        int marks = Integer.parseInt(txtMarks.getText());

        String grade;
        if (marks >= 80) grade = "A";
        else if (marks >= 70) grade = "B";
        else if (marks >= 60) grade = "C";
        else if (marks >= 50) grade = "D";
        else grade = "F";

        String status = (marks >= 50) ? "PASS" : "FAIL";

        JOptionPane.showMessageDialog(this,
                "Student ID: " + txtID.getText() +
                "\nStudent Name: " + txtName.getText() +
                "\nMarks: " + marks +
                "\nGrade: " + grade +
                "\nStatus: " + status,
                "Result Published",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        new ResultPage().setVisible(true);
    }
}