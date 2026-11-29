/// =================================================================================
/// Author: Julian Miles
/// Date: 11/29/2026
///
/// Class: This is for the page used to add new Students
/// =================================================================================
package com.example.julianmiles_homework03_program01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class AddStudent extends AppCompatActivity {
    ArrayList<Student> studentArrayList;
    ArrayList<Major> majorArrayList;
    Student addStudent;
    String username;
    String fname;
    String lname;
    String email;
    int age;
    double gpa;
    int major;
    EditText unameET;
    EditText fnameET;
    EditText lnameET;
    EditText emailET;
    EditText ageET;
    EditText gpaET;
    TextView errorText;
    Spinner majorSpinner;
    Button addButton;
    Button returnButton;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        dbHelper = new DatabaseHelper(this);
        studentArrayList = (ArrayList<Student>) getIntent().getSerializableExtra("studentList");
        majorArrayList = (ArrayList<Major>) getIntent().getSerializableExtra("majorList");
        /// thers only getextra for non object arrays, making the class serializabel alows this to be done to recieve the arraylists
        setupUI();

    }
    private void setupUI()
    {
        unameET = findViewById(R.id.unameET);
        fnameET = findViewById(R.id.fnameET);
        lnameET = findViewById(R.id.lnameET);
        emailET = findViewById(R.id.emailET);
        ageET = findViewById(R.id.ageET);
        gpaET = findViewById(R.id.gpaET);
        errorText = findViewById(R.id.errorText);

        majorSpinner = findViewById(R.id.MajorSpinner);
        setupSpinner();
        addButton = findViewById(R.id.addStudentBTN);
        returnButton = findViewById(R.id.addStudentToMainBTN);
        setupButtons();
    }
    private void setupSpinner()
    {
        ArrayAdapter<Major> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,majorArrayList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        majorSpinner.setAdapter(adapter);
    }
    private void setupButtons()
    {
        addButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                addNewStudent();
            }
        });
        returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AddStudent.this, MainActivity.class);
                intent.putExtra("studentList", studentArrayList);
                intent.putExtra("majorList", majorArrayList);
                startActivity(intent);
            }
        });
    }
    private void addNewStudent()
    {
        String numberHolder;
        // for gpa and age the string is held here while we check to see if the input is parsable, aka valid number input
        username = unameET.getText().toString().trim();
        fname = fnameET.getText().toString().trim();
        lname = lnameET.getText().toString().trim();
        email = emailET.getText().toString().trim();
        numberHolder = null;// reset incase this is called multiple times
        numberHolder = ageET.getText().toString().trim();
        if (!numberHolder.isEmpty()){//if there is an entry
            try{// try to parse
                age = Integer.parseInt(numberHolder);
            }
            catch(NumberFormatException e){// if the input was invalid display error & cancle
                errorText.setText("GPA AND AGE MUST BE A VALID NUMBER!");
                return;
            }
        }
        else {
            errorText.setText("PLEASE FILL ALL FIELDS!");
            return;
        }
        numberHolder = null;// reset so its no longer holding the int age
        numberHolder = gpaET.getText().toString().trim();
        if (!numberHolder.isEmpty()){//if there is an entry
            try{
                gpa = Double.parseDouble(numberHolder);
            }
            catch(NumberFormatException e){
                errorText.setText("GPA AND AGE MUST BE A VALID NUMBER!");
                return;
            }
        }
        else {
            errorText.setText("PLEASE FILL ALL FIELDS!");
            return;
        }
        major = majorSpinner.getSelectedItemPosition();//major has id as the primary key, everything stays in order so position = id
        if (major == -1)
        {
            errorText.setText("PLEASE SELECT A VALID MAJOR");
            return;
        }
        if(username.isEmpty()||fname.isEmpty()||lname.isEmpty()||email.isEmpty())
        {//make sure all fields ar filled, age & gpa have already been checked
            errorText.setText("PLEASE FILL ALL FIELDS!");
            return;
        }//Username is the primary key, Allow No duplicates
        for(int i = 0; i < studentArrayList.size(); i++)
        {
            if(username.equals(studentArrayList.get(i).getUname()))
            {// if duplicate
                errorText.setText("USERNAMES MUST BE UNIQUE, THIS ONE IS TAKEN!");
                return;
            }
        }
        //error checks should have been done, now add the new student
        //first to the arraylist
        Student newStudent = new Student(fname,lname,username,email,age,gpa,major);
        studentArrayList.add(newStudent);
        dbHelper.addStudentToDB(fname,lname,username,email,age,gpa,major);
        unameET.setText("");
        fnameET.setText("");
        lnameET.setText("");
        emailET.setText("");
        ageET.setText("");
        gpaET.setText("");
    }
}