/// =================================================================================
/// Author: Julian Miles
/// Date: 11/29/2026
///
/// Class: This is for the page used to add new majors
/// =================================================================================
package com.example.julianmiles_homework03_program01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class addMajor extends AppCompatActivity {
    ArrayList<Student> studentArrayList;
    ArrayList<Major> majorArrayList;
    EditText majorNameET;
    EditText prefixNameET;
    Button addMajorButton;
    Button returnButton;
    TextView errorText;
    String newMajorName;
    String newMajorPrefix;
    Major addMajor;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_major);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        dbHelper = new DatabaseHelper(this);
        studentArrayList = (ArrayList<Student>) getIntent().getSerializableExtra("studentList");
        majorArrayList = (ArrayList<Major>) getIntent().getSerializableExtra("majorList");
        setupUI();

    }
    private void setupUI()
    {
        majorNameET = findViewById(R.id.majorNameET);
        prefixNameET = findViewById(R.id.majorPrefixET);
        errorText = findViewById(R.id.addMajorErrorText);
        addMajorButton = findViewById(R.id.addNewMajorBTN);
        addMajorButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addNewMajor();
            }
        });
        returnButton = findViewById(R.id.addMajorToMainBTN);
        returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(addMajor.this, MainActivity.class);
                intent.putExtra("studentList", studentArrayList);
                intent.putExtra("majorList", majorArrayList);
                startActivity(intent);
            }
        });
    }
    private void addNewMajor()
    {
        newMajorName = majorNameET.getText().toString().trim();
        newMajorPrefix = prefixNameET.getText().toString().trim();
        if(newMajorName.isEmpty()||newMajorPrefix.isEmpty())
        {
            errorText.setText("PLEASE FILL ALL FIELDS!");
            return;
        }
        for(int i = 0; i < majorArrayList.size(); i++)
        {
            if(newMajorPrefix.equalsIgnoreCase(majorArrayList.get(i).getMajorName()))
            {// if duplicate
                errorText.setText("MAJORS MUST BE UNIQUE, THIS ONE IS TAKEN!");
                return;
            }
        }
        for(int i = 0; i < majorArrayList.size(); i++)
        {
            if(newMajorPrefix.equalsIgnoreCase(majorArrayList.get(i).getMajorPrefix()))
            {// if duplicate
                errorText.setText("PREFIXES MUST BE UNIQUE, THIS ONE IS TAKEN!");
                return;
            }
        }
        //error check done
        int newId = majorArrayList.size() + 1;
        addMajor = new Major(newId, newMajorName, newMajorPrefix);
        majorArrayList.add(addMajor);
        dbHelper.addMajorToDB(newMajorName,newMajorPrefix);
        prefixNameET.setText("");
        majorNameET.setText("");
    }

}