/// =================================================================================
/// Author: Julian Miles
/// Date: 11/29/2026
///
/// Class: This is for all the functions relating to reading or editing the db
/// =================================================================================
package com.example.julianmiles_homework03_program01;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.nfc.Tag;
import android.os.Debug;
import android.util.Log;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper
{
    private static final String database_name = "Schcool.db";
    private static final String student_table_name = "Students";
    private static final String major_table_name = "Majors";

    public DatabaseHelper(Context c)
    {
        //database constructor
        super(c, database_name, null,2);
    }


    @Override
    public void onCreate(SQLiteDatabase db)
    {///TABLES GO HERE================================
        db.execSQL("CREATE TABLE "+ major_table_name + " (majorId integer primary key autoincrement not null, name varchar(50), prefix varchar(50));");
        db.execSQL("CREATE TABLE "+ student_table_name + " (username varchar(50) primary key, fname varchar(50), lname varchar(50), email varchar(50), age integer, gpa REAL, majorId integer, foreign key (majorId) references " + major_table_name + " (majorId));");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        db.execSQL("DROP TABLE IF EXISTS " + major_table_name + ";");
        db.execSQL("DROP TABLE IF EXISTS " + student_table_name + ";");

        onCreate(db);

    }
    public int countRecordsFromTable(String tableName)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        int numRows = (int) DatabaseUtils.queryNumEntries(db, tableName);

        db.close();///REMEMBER TO CLOSE =====================
        return numRows;

    }
    public String getStudent_table_name()
    {
        return student_table_name;
    }
    public String getMajor_table_name()
    {
        return major_table_name;
    }
    public void initializeAllTables()
    {
        initializeMajors();
        initializeStudents();
    }
    private void initializeMajors()
    {
        /// add the starter data if there is no data
        if(countRecordsFromTable(major_table_name) == 0)
        {
            //writable version
            SQLiteDatabase db = this.getWritableDatabase();
            db.execSQL("INSERT INTO "+ major_table_name + " (name, prefix) VALUES ('Philosophy', 'PHIL');");
            db.execSQL("INSERT INTO "+ major_table_name + " (name, prefix) VALUES ('Math', 'MATH');");
            db.execSQL("INSERT INTO "+ major_table_name + " (name, prefix) VALUES ('Biology', 'BIOL');");

            db.close();/// CLOSE
        }
    }
    private void initializeStudents()
    {
        if(countRecordsFromTable(student_table_name) == 0)
        {
            SQLiteDatabase db = this.getWritableDatabase();
            db.execSQL("INSERT INTO " + student_table_name + " (username, fname, lname, email, age, gpa, majorId) VALUES ('Aeusirneighm','John','Provi','JP@outlook.com',47,3.2,2)");
            db.execSQL("INSERT INTO " + student_table_name + " (username, fname, lname, email, age, gpa, majorId) VALUES ('CampfireFan121','Kole','Char','BurntWood@outlook.com',23,3.8,1)");
            db.execSQL("INSERT INTO " + student_table_name + " (username, fname, lname, email, age, gpa, majorId) VALUES ('JujuB98','Juju','Bryan','juju231@outlook.com', 20, 2.0, 2)");

            db.close();/// CLOSE
        }
    }
    public ArrayList<Major> depackMajorArrayList()
    {///copies the database into an arraylist
        ArrayList<Major> majorList = new ArrayList<>();
        Major addMajor;
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT majorId, name, prefix FROM " + major_table_name, null);
        cursor.moveToFirst();//give starting point
        /// cursor has a job, ask for all 3 things, wherever he goes he will get that information without having to be asked
        for (int i = 0; i < DatabaseUtils.queryNumEntries(db, major_table_name); i++)
        {//for the number of majors
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("majorId"));
            String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            String prefix = cursor.getString(cursor.getColumnIndexOrThrow("prefix"));
            addMajor = new Major(id,name,prefix);
            majorList.add(addMajor);
            cursor.moveToNext();
        }
        cursor.close();// also remember to close cursors, along with db
        db.close();
        return majorList;
    }
    public ArrayList<Student> depackStudentArrayList()
    {///copies the database into an arraylist
        ArrayList<Student> studentList = new ArrayList<>();
        Student addStudent;
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT username, fname, lname, email, age, gpa, majorId FROM " + student_table_name, null);
        cursor.moveToFirst();//give starting point
        /// cursor has a job, ask for all 3 things, wherever he goes he will get that information without having to be asked
        for (int i = 0; i < DatabaseUtils.queryNumEntries(db, student_table_name); i++)
        {//for the number of majors
            String username = cursor.getString(cursor.getColumnIndexOrThrow("username"));
            String fname = cursor.getString(cursor.getColumnIndexOrThrow("fname"));
            String lname = cursor.getString(cursor.getColumnIndexOrThrow("lname"));
            String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));
            int age = cursor.getInt(cursor.getColumnIndexOrThrow("age"));
            double gpa = cursor.getDouble(cursor.getColumnIndexOrThrow("gpa"));
            int majorId = cursor.getInt(cursor.getColumnIndexOrThrow("majorId"));
            addStudent = new Student(fname,lname,username,email,age,gpa,majorId);
            studentList.add(addStudent);
            cursor.moveToNext();
        }
        cursor.close();
        db.close();
        return studentList;
    }
    public void addStudentToDB(String f,String l,String u,String e,int a,double g,int m)
    {
        SQLiteDatabase db = this.getWritableDatabase();///
        ContentValues values = new ContentValues();
        values.put("username", u);// using values is so much easier than doing 1 long line seperated by "', '" between each letter
        values.put("fname", f);
        values.put("lname", l);
        values.put("email", e);
        values.put("age", a);
        values.put("gpa", g);
        values.put("majorId", m);

        long result = db.insert(student_table_name, null, values);
        Log.d("DATABASE", "Insert result: " + result);

        db.close();
    }
    public void addMajorToDB(String major, String prefix)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", major);
        values.put("prefix", prefix);
        long result = db.insert(major_table_name, null, values);
        Log.d("DATABASE", "Insert result: " + result);
        db.close();
    }
    public void deleteProfile(String uname)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(student_table_name, "username = ?", new String[]{uname});
        db.close();
    }
    public void editProfile(String f,String l,String u,String e,int a,double g,int m)
    {
        SQLiteDatabase db = this.getWritableDatabase();///
        ContentValues values = new ContentValues();
        //values.put("username", u); no editing primary
        values.put("fname", f);
        values.put("lname", l);
        values.put("email", e);
        values.put("age", a);
        values.put("gpa", g);
        values.put("majorId", m);
        db.update(student_table_name, values, "username = ?", new String[]{u});
        db.close();
    }
    public void removeMajorErrors(int id)
    {
        SQLiteDatabase db = this.getWritableDatabase();///
        ContentValues values = new ContentValues();
        db.delete(major_table_name, "majorId = ?", new String[]{String.valueOf(id)});
        db.close();
    }
}
