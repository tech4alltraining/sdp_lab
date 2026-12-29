package com.example.studentrecords;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

/** The only class in the app that knows about the database. */
public class StudentDbHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "college.db";
    private static final int DB_VERSION = 1;

    private static final String TABLE = "students";
    private static final String COL_ADMISSION = "admission_no";
    private static final String COL_NAME = "name";
    private static final String COL_BRANCH = "branch";

    public StudentDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    /** Called once, when the database file does not exist yet. */
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " ("
                + "_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_ADMISSION + " TEXT NOT NULL UNIQUE, "
                + COL_NAME + " TEXT NOT NULL, "
                + COL_BRANCH + " TEXT NOT NULL)");
    }

    /** Called when DB_VERSION is higher than the version of the file on the phone. */
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Nothing yet: version 1 is the first one.
    }

    /** Returns true if the record was saved. */
    public boolean insert(Student student) {
        ContentValues values = new ContentValues();
        values.put(COL_ADMISSION, student.admissionNo);
        values.put(COL_NAME, student.name);
        values.put(COL_BRANCH, student.branch);
        long rowId = getWritableDatabase().insert(TABLE, null, values);
        return rowId != -1;                               // -1 is the only sign of failure
    }

    /** Returns every student, in order of name. */
    public List<Student> getAll() {
        List<Student> students = new ArrayList<>();
        String[] columns = {COL_ADMISSION, COL_NAME, COL_BRANCH};
        try (Cursor cursor = getReadableDatabase().query(
                TABLE, columns, null, null, null, null, COL_NAME)) {
            while (cursor.moveToNext()) {
                students.add(new Student(
                        cursor.getString(0), cursor.getString(1), cursor.getString(2)));
            }
        }
        return students;
    }
}
