package com.hema.Studentportal.service;

import java.util.List;
import com.hema.Studentportal.model.Student;

public interface Studentservice {

    Student createStudent(Student s);

    List<Student> getAllStudent();

    Student getStudentById(Integer sid);

    Student updateStudent(Integer sid, Student s);

    Student deleteStudentById(Integer id);

    Student getStudentByFname(String fname);
}
