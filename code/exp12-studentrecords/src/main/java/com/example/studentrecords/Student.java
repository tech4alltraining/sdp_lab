package com.example.studentrecords;

/** One row of the students table. */
public class Student {

    final String admissionNo;
    final String name;
    final String branch;

    Student(String admissionNo, String name, String branch) {
        this.admissionNo = admissionNo;
        this.name = name;
        this.branch = branch;
    }

    /** The list on the screen shows this text. */
    @Override
    public String toString() {
        return admissionNo + "  " + name + "\n" + branch;
    }
}
