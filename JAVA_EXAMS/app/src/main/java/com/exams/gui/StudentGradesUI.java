package com.exams.gui;

import com.exams.dao.GradesDao;
import com.exams.dao.StudentDao;
import com.exams.model.Grades;
import com.exams.model.Student;

import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

public class StudentGradesUI extends JFrame 
{
    private StudentDao studentDao;
    private GradesDao gradesDao;
    private JTextField studentNameField;
    private JTextField gradeValueField;
    private JTextArea outputArea;
    private JComboBox<Integer> studentIdComboBox;
    private Color darkBg;
    private Color darkerBg;
    private Color lightFg;
    private Color accent;

    public StudentGradesUI() 
    {
        this.darkBg = new Color(0x2b2b2b);
        this.darkerBg = new Color(0x3c3c3c);
        this.lightFg = Color.WHITE;
        this.accent = new Color(0x4c4c4c);
        this.studentDao = new StudentDao();
        this.gradesDao = new GradesDao();
        initializeUI();
        loadStudents();
    }

    private void initializeUI() 
    {
        setTitle("Student Grades Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setExtendedState(JFrame.MAXIMIZED_BOTH); 
        getContentPane().setBackground(darkBg);

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        inputPanel.setBackground(darkBg);

        inputPanel.add(new JLabel("Student Name:"));
        ((JLabel) inputPanel.getComponent(0)).setForeground(lightFg);
        studentNameField = new JTextField();
        studentNameField.setBackground(darkerBg);
        studentNameField.setForeground(lightFg);
        studentNameField.setCaretColor(lightFg);
        inputPanel.add(studentNameField);

        inputPanel.add(new JLabel("Grade Value (0-20):"));
        ((JLabel) inputPanel.getComponent(2)).setForeground(lightFg);
        gradeValueField = new JTextField();
        gradeValueField.setBackground(darkerBg);
        gradeValueField.setForeground(lightFg);
        gradeValueField.setCaretColor(lightFg);
        inputPanel.add(gradeValueField);

        inputPanel.add(new JLabel("Select Student:"));
        ((JLabel) inputPanel.getComponent(4)).setForeground(lightFg);
        studentIdComboBox = new JComboBox<>();
        studentIdComboBox.setBackground(Color.WHITE);
        studentIdComboBox.setForeground(Color.BLACK);
        studentIdComboBox.setRenderer(new BasicComboBoxRenderer() 
        {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) 
            {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value != null) 
                {
                    setText(value.toString());
                }
                setBackground(isSelected ? Color.LIGHT_GRAY : Color.WHITE);
                setForeground(Color.BLACK);
                setOpaque(true);
                return this;
            }
        });
        inputPanel.add(studentIdComboBox);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(darkBg);
        JButton addStudentBtn = new JButton("Add Student");
        JButton addGradeBtn = new JButton("Add Grade");
        JButton listStudentsBtn = new JButton("List Students");
        JButton listGradesBtn = new JButton("List Grades for Student");
        JButton deleteStudentBtn = new JButton("Delete Selected Student");

        Color buttonBg = new Color(0x555555);
        addStudentBtn.setBackground(buttonBg);
        addStudentBtn.setForeground(Color.BLACK);
        addGradeBtn.setBackground(buttonBg);
        addGradeBtn.setForeground(Color.BLACK);
        listStudentsBtn.setBackground(buttonBg);
        listStudentsBtn.setForeground(Color.BLACK);
        listGradesBtn.setBackground(buttonBg);
        listGradesBtn.setForeground(Color.BLACK);
        deleteStudentBtn.setBackground(new Color(0x990000));
        deleteStudentBtn.setForeground(Color.BLACK);

        addStudentBtn.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                addStudent();
            }
        });

        addGradeBtn.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                addGrade();
            }
        });

        listStudentsBtn.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                listStudents();
            }
        });

        listGradesBtn.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                listGrades();
            }
        });

        deleteStudentBtn.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                deleteStudent();
            }
        });

        buttonPanel.add(addStudentBtn);
        buttonPanel.add(addGradeBtn);
        buttonPanel.add(listStudentsBtn);
        buttonPanel.add(listGradesBtn);
        buttonPanel.add(deleteStudentBtn);

        JPanel northPanel = new JPanel(new BorderLayout(0, 10));
        northPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        northPanel.setBackground(darkBg);
        northPanel.add(inputPanel, BorderLayout.NORTH);
        northPanel.add(buttonPanel, BorderLayout.SOUTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setBackground(darkerBg);
        outputArea.setForeground(lightFg);
        outputArea.setCaretColor(lightFg);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.getViewport().setBackground(darkerBg);
        scrollPane.setBackground(darkBg);
        scrollPane.getVerticalScrollBar().setBackground(darkBg);
        scrollPane.getHorizontalScrollBar().setBackground(darkBg);

        add(northPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadStudents() 
    {
        try {
            List<Student> students = studentDao.getStudentsList();
            studentIdComboBox.removeAllItems();
            for (Student s : students) 
            {
                studentIdComboBox.addItem(s.getIdStudent());
            }
        } catch (SQLException ex) {
            showError("Error loading students: " + ex.getMessage());
        }
    }

    private void addStudent() 
    {
        String name = studentNameField.getText().trim();
        if (name.isEmpty()) 
        {
            showError("Student name cannot be empty.");
            return;
        }
        try {
            Student student = new Student();
            student.setNameStudent(name);
            studentDao.addStudent(student);
            List<Student> students = studentDao.getStudentsList();
            int newId = students.get(students.size() - 1).getIdStudent();
            outputArea.append("Student '" + name + "' (ID: " + newId + ") added successfully.\n");
            studentNameField.setText("");
            loadStudents(); // Refresh combo box
        } catch (SQLException ex) {
            showError("Error adding student: " + ex.getMessage());
        } catch (IndexOutOfBoundsException ex) {
            showError("Error retrieving new student ID.");
        }
    }

    private void addGrade() 
    {
        Integer selectedId = (Integer) studentIdComboBox.getSelectedItem();
        if (selectedId == null) 
        {
            showError("Please select a student from the dropdown.");
            return;
        }
        String gradeText = gradeValueField.getText().trim();
        if (gradeText.isEmpty()) 
        {
            showError("Grade value cannot be empty.");
            return;
        }
        try {
            float gradeValue = Float.parseFloat(gradeText);
            if (gradeValue < 0 || gradeValue > 20) 
            {
                showError("Grade must be between 0 and 20.");
                return;
            }
            Grades grade = new Grades(selectedId, gradeValue);
            gradesDao.addGrade(grade);
            outputArea.append("Grade " + gradeValue + " added for Student ID " + selectedId + ".\n");
            gradeValueField.setText("");
        } catch (NumberFormatException ex) {
            showError("Invalid grade value. Please enter a number between 0 and 20.");
        } catch (SQLException ex) {
            showError("Error adding grade: " + ex.getMessage());
        }
    }

    private void listStudents() 
    {
        try {
            List<Student> students = studentDao.getStudentsList();
            StringBuilder sb = new StringBuilder("Students:\n");
            for (Student s : students) {
                float avg = gradesDao.calculateAverage(s.getIdStudent());
                sb.append("ID: ").append(s.getIdStudent()).append(", Name: ").append(s.getNameStudent())
                  .append(", Average: ").append(String.format("%.2f", avg)).append("\n");
            }
            if (students.isEmpty()) {
                sb.append("No students found.");
            }
            outputArea.setText(sb.toString());
        } catch (SQLException ex) {
            showError("Error listing students: " + ex.getMessage());
        }
    }

    private void listGrades() 
    {
        Integer selectedId = (Integer) studentIdComboBox.getSelectedItem();
        if (selectedId == null) {
            showError("Please select a student.");
            return;
        }
        try {
            List<Grades> grades = gradesDao.getGradesByStudent(selectedId);
            Student student = studentDao.getStudent(selectedId);
            String studentName = student != null ? student.getNameStudent() : "Unknown";
            StringBuilder sb = new StringBuilder("Grades for Student ID " + selectedId + " (" + studentName + "):\n");
            double sum = 0;
            int passed = 0;
            for (Grades g : grades) 
            {
                sb.append("ID: ").append(g.getIdGrade()).append(", Value: ").append(g.getGradeValue()).append("\n");
                sum += g.getGradeValue();
                if (g.getGradeValue() >= 10) {
                    passed++;
                }
            }
            float avg = grades.isEmpty() ? 0 : (float) sum / grades.size();
            if (grades.isEmpty()) 
            {
                sb.append("No grades found.\n");
            } else {
                sb.append("\nTotal exams: " + grades.size() + "\n");
                sb.append("Number of passed exams (>=10): " + passed + "\n");
                sb.append("Average: " + String.format("%.2f", avg) + "\n");
            }
            outputArea.setText(sb.toString());
        } catch (SQLException ex) {
            showError("Error listing grades: " + ex.getMessage());
        }
    }

    private void deleteStudent() 
    {
        Integer selectedId = (Integer) studentIdComboBox.getSelectedItem();
        if (selectedId == null) 
        {
            showError("Please select a student to delete.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to delete Student ID " + selectedId + "?", 
                "Confirm Delete", 
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            try {
                studentDao.deleteStudent(selectedId);
                outputArea.append("Student ID " + selectedId + " deleted successfully.\n");
                loadStudents(); // Refresh combo box
            } catch (SQLException ex) {
                showError("Error deleting student: " + ex.getMessage());
            }
        }
    }

    private void showError(String message) 
    {
        UIManager.put("OptionPane.background", darkBg);
        UIManager.put("Panel.background", darkBg);
        UIManager.put("OptionPane.messageForeground", lightFg);
        UIManager.put("OptionPane.buttonAreaBorder", null);
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new StudentGradesUI().setVisible(true);
        });
    }
}