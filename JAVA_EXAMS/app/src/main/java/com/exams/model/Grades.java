package com.exams.model;

    
public class Grades 
{
    private int idGrade;       
    private int idStudent;     
    private float gradeValue;  

   
    public Grades(int idStudent, float gradeValue) 
    {
        this.idStudent = idStudent;
        this.gradeValue = gradeValue;
    }

   
    public Grades(int idGrade, int idStudent, float gradeValue) 
    {
        this.idGrade = idGrade;
        this.idStudent = idStudent;
        this.gradeValue = gradeValue;
    }

    public int getIdGrade() 
    {
        return idGrade;
    }

    public void setIdGrade(int idGrade) 
    {
        this.idGrade = idGrade;
    }

    public int getIdStudent() 
    {
        return idStudent;
    }

    public void setIdStudent(int idStudent) 
    {
        this.idStudent = idStudent;
    }

    public float getGradeValue() 
    {
        return gradeValue;
    }

    public void setGradeValue(float gradeValue) 
    {
        this.gradeValue = gradeValue;
    }


}
