/// =================================================================================
/// Author: Julian Miles
/// Date: 11/29/2026
///
/// Class: This is the adapter for the list view on main, it displays each profile in the order it appears in the db
/// =================================================================================
package com.example.julianmiles_homework03_program01;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class DefaultStudentListAdapter extends BaseAdapter
{
    Context context;
    ArrayList<Student> studentArrayList;
    ArrayList<Major> majorArrayList;

    public DefaultStudentListAdapter(Context c, ArrayList<Student> list, ArrayList<Major> majors)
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
        if(view == null)
        {/// if it doesn't know what to look like tell it
            LayoutInflater nInflater = (LayoutInflater) context.getSystemService(MainActivity.LAYOUT_INFLATER_SERVICE);
            view = nInflater.inflate(R.layout.studentlistviewcell, null);
        }
        TextView Uname = view.findViewById(R.id.unametv);
        TextView Fname = view.findViewById(R.id.fnametv);
        TextView Lname = view.findViewById(R.id.lnametv);
        TextView Email = view.findViewById(R.id.emailtv);
        TextView GPA = view.findViewById(R.id.gpatv);
        TextView Age = view.findViewById(R.id.agetv);
        TextView Major = view.findViewById(R.id.majortv);

        Student student = studentArrayList.get(position);

        Uname.setText(student.getUname());
        Fname.setText(student.getFname());
        Lname.setText(student.getLname());
        Email.setText(student.getEmail());
        GPA.setText("GPA: " + Double.toString(student.getGPA()));
        Age.setText("Age: "+ Integer.toString(student.getAge()));
        Major.setText("Major: "+majorArrayList.get(student.getMajorid()).getMajorPrefix());

        return view;
    }
}
