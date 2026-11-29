/// =================================================================================
/// Author: Julian Miles
/// Date: 11/29/2026
///
/// Class: This is 'searchStudentList's list view
/// =================================================================================
package com.example.julianmiles_homework03_program01;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class searchedStudentListAdapter extends BaseAdapter {
    Context context;
    ArrayList<Student> studentArrayList;
    ArrayList<Major> majorArrayList;

    public searchedStudentListAdapter(Context c, ArrayList<Student> list, ArrayList<Major> majors)
    {
        context = c;
        studentArrayList = list;
        majorArrayList = majors;
    }

    @Override
    public int getCount() {
        return studentArrayList.size();
    }

    @Override
    public Object getItem(int position) {
        return studentArrayList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }


    @Override
    public View getView(int position, View view, ViewGroup parent) {
        if (view == null) {/// if it doesn't know what to look like tell it
            LayoutInflater nInflater = (LayoutInflater) context.getSystemService(MainActivity.LAYOUT_INFLATER_SERVICE);
            view = nInflater.inflate(R.layout.sortedstudentlistviewcell, null);
        }
        TextView searchUname = view.findViewById(R.id.searchUnameTV);
        TextView searchName = view.findViewById(R.id.searchNameTV);
        TextView searchGpa = view.findViewById(R.id.searchGpaTV);
        TextView searchMajor = view.findViewById(R.id.searchMajorTV);

        Student student = studentArrayList.get(position);

        searchUname.setText("Username: " + student.getUname());
        searchName.setText("Name: "+student.getFname() + " " + student.getLname().toString());
        searchGpa.setText("GPA: " + Double.toString(student.getGPA()));
        searchMajor.setText("Major: "+majorArrayList.get(student.getMajorid()).getMajorPrefix());

        return view;
    }
}
