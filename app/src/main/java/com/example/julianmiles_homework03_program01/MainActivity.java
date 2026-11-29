/// =================================================================================
/// Author: Julian Miles
/// Date: 11/29/2026
/// Program: An app for managing a DB for students and majors
/// Class: This is the home page, it diplays all profiles and leads to every other page
/// =================================================================================
package com.example.julianmiles_homework03_program01;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {

    DatabaseHelper dbHelper;
    ListView studentListView;
    DefaultStudentListAdapter DSLadapter;
    ArrayList<Student> studentArrayList;
    ArrayList<Major> majorArrayList;
    Button toNewStudentButton;
    Button toNewMajorButton;
    Button toSearchButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new DatabaseHelper(this);
        dbHelper.initializeAllTables();
        //dbHelper.removeMajorErrors(4);
        // these copy the database into arrays for easier use by other functions
        majorArrayList = dbHelper.depackMajorArrayList();
        studentArrayList = dbHelper.depackStudentArrayList();
        // set the display for the listview showing all students in the copied arraylist
        studentListView = findViewById(R.id.studentslv);
        DSLadapter = new DefaultStudentListAdapter(this, studentArrayList, majorArrayList);
        studentListView.setAdapter(DSLadapter);
        ///Log.d("Major Table count: ", dbHelper.countRecordsFromTable(dbHelper.getMajor_table_name()) + "");
        setAllOnClickListeners();
    }
    private void setAllOnClickListeners()
    {
        toNewStudentButton = findViewById(R.id.toNewStudentBTN);
        toNewStudentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddStudent.class);
                intent.putExtra("studentList", studentArrayList);
                intent.putExtra("majorList", majorArrayList);
                startActivity(intent);
            }
        });
        toNewMajorButton = findViewById(R.id.toNewMajorBTN);
        toNewMajorButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, addMajor.class);
                intent.putExtra("studentList", studentArrayList);
                intent.putExtra("majorList", majorArrayList);
                startActivity(intent);
            }
        });
        toSearchButton = findViewById(R.id.toSearchBTN);
        toSearchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, searchStudentList.class);
                intent.putExtra("studentList", studentArrayList);
                intent.putExtra("majorList", majorArrayList);
                startActivity(intent);
            }
        });
        // THIS ONE INSPECTS THE INDEX ===========
        /// ------------------------------------ use AdapterView instead of View
        studentListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(MainActivity.this, inspectandeditprofile.class);
                // only need to give the singular student not the whole list
                intent.putExtra("inspectedStudent", studentArrayList.get(position));
                intent.putExtra("majorList", majorArrayList);
                startActivity(intent);
            }
        });
        // THIS ONE DELETES THE INDEX ===========
        studentListView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Student selectedStudent = studentArrayList.get(position);
                dbHelper.deleteProfile(selectedStudent.getUname());
                studentArrayList.remove(position);
                DSLadapter.notifyDataSetChanged();
                return true;
            }
        });


    }
}