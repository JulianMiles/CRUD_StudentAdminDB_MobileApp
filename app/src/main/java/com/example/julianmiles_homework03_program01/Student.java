/// =================================================================================
/// Author: Julian Miles
/// Date: 11/29/2026
///
/// Class: This is used to store the db data in an arraylist
/// =================================================================================
package com.example.julianmiles_homework03_program01;

import java.io.Serializable;

public class Student implements Serializable {
    ////////////////////^^^ implements serializable lets this get passed using .putExtra
    String Fname;
    String Lname;
    String Uname;
    String Email;
    int Age;
    double GPA;
    int majorId;

    public Student(String F, String L, String U, String E, int A, double G, int M)
    {
        this.Fname = F;
        this.Lname = L;
        this.Uname = U;
        this.Email = E;
        this.Age = A;
        this.GPA = G;
        this.majorId = M;
    }
    public String getFname()
    {
        return Fname;
    }
    public String getLname()
    {
        return Lname;
    }
    public String getUname()
    {
        return Uname;
    }
    public String getEmail()
    {
        return Email;
    }
    public int getAge()
    {
        return Age;
    }
    public double getGPA()
    {
        return GPA;
    }
    public int getMajorid()
    {
        return majorId;
    }




}
