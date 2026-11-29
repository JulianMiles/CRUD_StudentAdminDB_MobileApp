/// =================================================================================
/// Author: Julian Miles
/// Date: 11/29/2026
///
/// Class: This is for the page found when clicking a specific profile in main's listview
/// =================================================================================
package com.example.julianmiles_homework03_program01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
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

public class inspectandeditprofile extends AppCompatActivity {
    Student inspectedStudent;
    ArrayList<Major> majorArrayList;
    TextView inspectUname;
    EditText inspectFname;
    EditText inspectLname;
    EditText inspectEmail;
    EditText inspectAge;
    EditText inspectGpa;
    TextView inspectMajor;
    Button returnButton;
    Button editModeButton;
    Button confirmButton;
    Spinner editMajorSpinner;
    boolean isEditMode = false;
    DatabaseHelper dbHelper;

    TextView errorText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inspectandeditprofile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        inspectedStudent = (Student) getIntent().getSerializableExtra("inspectedStudent");
        majorArrayList = (ArrayList<Major>) getIntent().getSerializableExtra("majorList");
        dbHelper = new DatabaseHelper(this);
        setupUI();
    }
    private void setupUI()
    {
        inspectUname = findViewById(R.id.InspectUnameTV);
        inspectFname = findViewById(R.id.InspectFnameET);
        inspectLname = findViewById(R.id.InspectLnameET);
        inspectEmail = findViewById(R.id.InspectEmailET);
        inspectAge = findViewById(R.id.InspectAgeET);
        inspectGpa = findViewById(R.id.InspectGpaET);
        inspectMajor = findViewById(R.id.InspectMajorTV);
        editMajorSpinner = findViewById(R.id.editMajorSpinner);
        errorText = findViewById(R.id.inspectErrorTextTV);
        setEditable(inspectFname, false);
        setEditable(inspectLname, false);
        setEditable(inspectEmail, false);
        setEditable(inspectAge, false);
        setEditable(inspectGpa, false);
        setEditable(editMajorSpinner, false);
        editModeButton = findViewById(R.id.editModeBTN);
        editModeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onEditModePressed();
            }
        });
        returnButton = findViewById(R.id.inspectToMainBTN);
        returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(inspectandeditprofile.this, MainActivity.class);
                startActivity(intent);
            }
        });
        confirmButton = findViewById(R.id.confirmEditsBTN);
        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveProfileEdits();
            }
        });
        confirmButton.setEnabled(false);
        inspectUname.setText(inspectedStudent.getUname());
        inspectFname.setText(inspectedStudent.getFname());
        inspectLname.setText(inspectedStudent.getLname());
        inspectEmail.setText(inspectedStudent.getEmail());
        inspectAge.setText(Integer.toString(inspectedStudent.getAge()));
        inspectGpa.setText(Double.toString(inspectedStudent.getGPA()));
        inspectMajor.setText(majorArrayList.get(inspectedStudent.getMajorid()).getMajorName());
        ArrayAdapter<Major> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,majorArrayList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        editMajorSpinner.setAdapter(adapter);
        editMajorSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                inspectMajor.setText(majorArrayList.get(position).getMajorName());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }
    private void onEditModePressed()
    {
        if(isEditMode)
        {
            isEditMode = false;
            setEditable(inspectFname, false);
            setEditable(inspectLname, false);
            setEditable(inspectEmail, false);
            setEditable(inspectAge, false);
            setEditable(inspectGpa, false);
            setEditable(editMajorSpinner, false);
            confirmButton.setEnabled(false);
        }
        else
        {
            isEditMode = true;
            setEditable(inspectFname, true);
            setEditable(inspectLname, true);
            setEditable(inspectEmail, true);
            setEditable(inspectAge, true);
            setEditable(inspectGpa, true);
            setEditable(editMajorSpinner, true);
            confirmButton.setEnabled(true);
        }
    }
    private void setEditable(EditText text, boolean i)
    {//Toggle edit mode on the edit text given
        text.setClickable(i);
        text.setFocusable(i);
        text.setFocusableInTouchMode(i);
        text.setLongClickable(i);
    }
    private void setEditable(Spinner spinner, boolean i)
    {//overloaded to Toggle edit mode on the -Spinner- given
        spinner.setEnabled(i);
    }
    private void saveProfileEdits()
    {//most of this is reused from AddStudent.java addNewStudent()
        String numberHolder;
        String fname = inspectFname.getText().toString().trim();
        String lname = inspectLname.getText().toString().trim();
        String email = inspectEmail.getText().toString().trim();
        Double gpa;
        int age;
        numberHolder = null;// reset incase this is called multiple times
        numberHolder = inspectAge.getText().toString().trim();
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
        numberHolder = inspectGpa.getText().toString().trim();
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
        int major = editMajorSpinner.getSelectedItemPosition();//major has id as the primary key, everything stays in order so position = id
        if (major == -1)
        {
            errorText.setText("PLEASE SELECT A VALID MAJOR");
            return;
        }
        if(fname.isEmpty()||lname.isEmpty()||email.isEmpty())
        {//make sure all fields ar filled, age & gpa have already been checked
            errorText.setText("PLEASE FILL ALL FIELDS!");
            return;
        }
        errorText.setText("SUCCESS!");
        dbHelper.editProfile(fname,lname,inspectedStudent.getUname(), email, age, gpa, major);
    }
}