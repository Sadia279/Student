//package studentmanagement;

import javax.swing.*;

public class AttendancePage extends JFrame {

    JTextField txtId, txtName;
    JCheckBox cbPresent, cbAbsent;
    JButton btnSubmit;

    public AttendancePage() {
        setTitle("Attendance");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel l1 = new JLabel("Student ID:");
        l1.setBounds(50, 40, 100, 25);
        add(l1);

        txtId = new JTextField();
        txtId.setBounds(150, 40, 150, 25);
        add(txtId);

        JLabel l2 = new JLabel("Name:");
        l2.setBounds(50, 80, 100, 25);
        add(l2);

        txtName = new JTextField();
        txtName.setBounds(150, 80, 150, 25);
        add(txtName);

        cbPresent = new JCheckBox("Present");
        cbPresent.setBounds(150, 120, 100, 25);
        add(cbPresent);

        cbAbsent = new JCheckBox("Absent");
        cbAbsent.setBounds(150, 150, 100, 25);
        add(cbAbsent);

        ButtonGroup bg = new ButtonGroup();
        bg.add(cbPresent);
        bg.add(cbAbsent);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(140, 190, 100, 30);
        add(btnSubmit);

        btnSubmit.addActionListener(e -> submitAttendance());
    }

    private void submitAttendance() {
        String status = cbPresent.isSelected() ? "Present" : "Absent";
        JOptionPane.showMessageDialog(this,
                "Attendance Saved\nStatus: " + status);
    }

    public static void main(String[] args) {
        new AttendancePage().setVisible(true);
    }
}