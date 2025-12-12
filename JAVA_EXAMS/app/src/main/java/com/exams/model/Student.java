package com.exams.model;


public class Student 
{
    private int idStudent;
    private String nameStudent;

    public Student() 
    {}

    public Student(String nameStudent, String email) 
    {
    this.nameStudent = nameStudent;
    }

    public Student(int idStudent, String nameStudent) 
    {
        this.idStudent = idStudent;
        this.nameStudent = nameStudent;
    }

    public int getIdStudent() 
    {
        return idStudent;
    }

    public void setIdStudent(int idStudent) 
    {
        this.idStudent = idStudent;
    }

    public String getNameStudent() 
    {
        return nameStudent;
    }

    public void setNameStudent(String nameStudent) 
    {
        this.nameStudent = nameStudent;
    }

}
