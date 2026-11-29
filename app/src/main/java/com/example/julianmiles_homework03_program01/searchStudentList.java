/// =================================================================================
/// Author: Julian Miles
/// Date: 11/29/2026
///
/// Class: This page displays only the profiles that have mathing information to the filter given
/// some of the filter methods require specific syntax
/// fname, lname, fullname, majorname, majorprefix, all require the string to be typed out in its entirety
/// you cannot search for 'a' and see all profiles containing the letter for example
/// gpa range requires 2 doubles seperated by a '-' eg '3.0-4.0'
/// =================================================================================
package com.example.julianmiles_homework03_program01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class searchStudentList extends AppCompatActivity {
    ListView searchListView;
    searchedStudentListAdapter SSLadapter;
    ArrayList<Student> studentArrayList;
    ArrayList<Major> majorArrayList;
    EditText filterInput;
    ArrayList<Student> filteredList;

    Button searchButton;
    Button returnButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search_student_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        studentArrayList = (ArrayList<Student>) getIntent().getSerializableExtra("studentList");
        majorArrayList = (ArrayList<Major>) getIntent().getSerializableExtra("majorList");
        filteredList = new ArrayList<>(studentArrayList);
        setupUI();
    }
    private void setupUI()
    {
        searchListView = findViewById(R.id.searchStudentsLV);
        filterInput = findViewById(R.id.searchInputET);
        SSLadapter = new searchedStudentListAdapter(this, filteredList, majorArrayList);
        searchListView.setAdapter(SSLadapter);
        returnButton = findViewById(R.id.searchToMainBTN);
        returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(searchStudentList.this, MainActivity.class);
                startActivity(intent);
            }
        });
        searchButton = findViewById(R.id.searchsearchBTN);
        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterByInput();
            }
        });
    }
    private void filterByInput()
    {
        filteredList.clear();
        for (int i = 0; i < studentArrayList.size(); i++) {
            String fullName = studentArrayList.get(i).getFname() + " " + studentArrayList.get(i).getLname();
            String gpaText = String.valueOf(studentArrayList.get(i).getGPA());
            String ageText = String.valueOf(studentArrayList.get(i).getAge());
            String filter = filterInput.getText().toString().trim();
            String[] gpaRange = null;// clear it so that on continued use the second index will be empty when necessary
            gpaRange = filter.split("-",2);
            double lowerbound = -1;
            double upperbound = -1;
            if(gpaRange.length == 2)
            {
                try {
                    lowerbound = Double.parseDouble(gpaRange[0]);
                }
                catch (NumberFormatException e)
                {
                    lowerbound = -1;
                }
                try {
                    upperbound = Double.parseDouble(gpaRange[1]);
                }
                catch (NumberFormatException e)
                {
                    upperbound = -1;
                }
            }
            Student curStudent = studentArrayList.get(i);

            if(filter.equalsIgnoreCase(curStudent.getUname())|| filter.equalsIgnoreCase(curStudent.getFname())|| filter.equalsIgnoreCase(curStudent.getLname())|| filter.equalsIgnoreCase(fullName)||filter.equalsIgnoreCase(gpaText)||filter.equalsIgnoreCase(majorArrayList.get(studentArrayList.get(i).getMajorid()).getMajorName())||filter.equalsIgnoreCase(majorArrayList.get(studentArrayList.get(i).getMajorid()).getMajorPrefix()))
            {// check for direct matches
                filteredList.add(studentArrayList.get(i));
            } else if (gpaRange.length == 2 && lowerbound != -1 && upperbound != -1)
            {// if in valid format for gpa range sort
                if(studentArrayList.get(i).getGPA() > lowerbound && studentArrayList.get(i).getGPA() < upperbound)
                {// if within the given range
                    filteredList.add(studentArrayList.get(i));
                }
            }
        }
        SSLadapter.notifyDataSetChanged();
    }
}