package com.exams.dao;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.exams.model.Grades;

public class GradesDao 
{

    public static final String URL = "jdbc:mysql://localhost:3306/JAVA_EXAMS";
    public static final String USER = "root";
    public static final String PASSWORD = "w1a1l1i1d1";

    public void addGrade(Grades grade) throws SQLException 
    {
        String query = "insert into grades (idStudent,grade) values (?,?)";
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(query)) 
        {
            ps.setInt(1, grade.getIdStudent());
            ps.setFloat(2, grade.getGradeValue());
            ps.executeUpdate();
        }
    }

    public ArrayList<Grades> getGradesByStudent(int idStudent) throws SQLException 
    {
        String query = "select idGrade,grade from grades where idStudent = ?";
        ArrayList<Grades> gradesList = new ArrayList<>();

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(query)) 
        {

            ps.setInt(1, idStudent);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) 
            {
                int idGrade = rs.getInt("idGrade");
                float gradeValue = rs.getFloat("grade");
                gradesList.add(new Grades(idGrade, idStudent, gradeValue));
            }
        }

        return gradesList;
    }

    public float calculateAverage(int idStudent) throws SQLException 
    {
        String query = "select avg(grade) as avgGrade from grades where idStudent = ?";
        float average = 0;

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(query)) 
        {

            ps.setInt(1, idStudent);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) 
            {
                average = rs.getFloat("avgGrade");
            }
        }

        return average;
    }
}
