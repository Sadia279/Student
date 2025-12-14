//package studentmanagement;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CourseList extends JFrame {

    JTable table;

    public CourseList() {
        setTitle("Course List");
        setSize(450, 300);
        setLocationRelativeTo(null);
       
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        

        String[] columns = {"Course Code", "Course Name"};

        String[][] data = {
                {"CSE101", "Introduction to Programming(IP)"},
                {"CSE102", "Data Structures(DS)"},
                {"CSE201", "Database Management System(DBMS)"},
                {"CSE202", "Operating Systems(OS)"},
                {"CSE203", "Computer Networks(CS)"}
        };

        DefaultTableModel model = new DefaultTableModel(data, columns);
        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        add(sp);
    }

    public static void main(String[] args) {
        new CourseList().setVisible(true);
    }
}