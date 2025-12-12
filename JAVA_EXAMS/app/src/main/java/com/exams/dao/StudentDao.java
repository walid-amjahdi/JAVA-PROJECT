package com.exams.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.exams.model.Student;

public class StudentDao 
{
    static public final String USER = "root";
    static public final String PASSWORD = "w1a1l1i1d1";
    static public final String URL = "jdbc:mysql://localhost:3306/JAVA_EXAMS";

    public void addStudent(Student student) throws SQLException
    {
        String query = "insert into student (nameStudent) values (?)" ;
        try (
            Connection con = DriverManager.getConnection(URL,USER,PASSWORD) ;
            PreparedStatement pStmnt = con.prepareStatement(query);
        ){        
            pStmnt.setString(1,student.getNameStudent());
            pStmnt.executeUpdate();
        }

    }
    public Student getStudent(int id) throws SQLException
    {
        String query = "select * from student where idStudent=?" ;
        try (
            Connection con = DriverManager.getConnection(URL,USER,PASSWORD) ;
            PreparedStatement pStmnt = con.prepareStatement(query);
        )
        {
            pStmnt.setInt(1, id);
            ResultSet rs = pStmnt.executeQuery();
            if(rs.next())
            {
                Student student = new Student(id,rs.getString("nameStudent"));
                return student ;
            }

            return null ;
        }

    }

    public ArrayList<Student> getStudentsList() throws SQLException
    {
        ArrayList<Student> studentList = new ArrayList<>();
        String query  = "select * from student";
        try(
            Connection con = DriverManager.getConnection(URL,USER,PASSWORD);
            PreparedStatement ps = con.prepareStatement(query);
        )
        {
            ResultSet rs = ps.executeQuery();
            while (rs.next())
            {
                studentList.add(new Student(rs.getInt("idStudent"),rs.getString("nameStudent")));
            }
            return studentList ;
        }
    }

    public void deleteStudent(int idStudent) throws SQLException
    {
        String query1 = "delete from grades where idStudent  = ? ";
        String query2 = "delete from student where idStudent  = ? ";
        try(
            Connection con = DriverManager.getConnection(URL,USER,PASSWORD);
            PreparedStatement ps1 = con.prepareStatement(query1);
            PreparedStatement ps2 = con.prepareStatement(query2);
        )
        {
            ps1.setInt(1, idStudent);
            ps1.executeUpdate(); 
            ps2.setInt(1, idStudent);
            ps2.executeUpdate();
        }
    }


    
}
