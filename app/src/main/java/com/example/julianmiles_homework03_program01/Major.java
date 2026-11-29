/// =================================================================================
/// Author: Julian Miles
/// Date: 11/29/2026
///
/// Class: This is used to store the db data in an arraylist
/// =================================================================================
package com.example.julianmiles_homework03_program01;

import java.io.Serializable;

public class Major implements Serializable {
    ////////////////////^^^ implements serializable lets this get passed using .putExtra
    int majorID;
    String majorName;
    String majorPrefix;
    public Major(int id, String name, String prefix)
    {
        this.majorID = id;
        this.majorName = name;
        this.majorPrefix = prefix;
    }
    int getMajorID()
    {
        return majorID;
    }
    String getMajorName()
    {
        return majorName;
    }
    String getMajorPrefix()
    {
        return majorPrefix;
    }

    @Override //this overide lets the basic arrayadapter work without making a custom adapter,
    public String toString()
    { /// it now will always return majorname as the string for the spinner
        return majorName;
    }


}
