package com.hema.Studentportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hema.Studentportal.model.Student;
import com.hema.Studentportal.repo.Studentrepo;
@Service
public class StudentServiceImpl implements Studentservice{
	

	@Autowired
	Studentrepo studentrepo;
	@Override
	public Student createStudent(Student s) {
		
		return studentrepo.save(s);
	}

	@Override
	public List<Student> getAllStudent() {
		return studentrepo.findAll();
	}

	@Override
	public Student getStudentById(Integer sid) {
		return studentrepo.findById(sid).orElseThrow();
	}

	@Override
	public Student deleteStudentById(Integer sid) {

	    Student student = studentrepo.findById(sid).orElseThrow();

	    studentrepo.deleteById(sid);

	    return student;
	}
	@Override
	public Student getStudentByFname(String name) {
	    return studentrepo.findBySname(name);
	}
	
	@Override
	public Student updateStudent(Integer sid, Student s) {

	    Student oldStudent = studentrepo.findById(sid).orElseThrow();

	    oldStudent.setSname(s.getSname());
	    oldStudent.setLname(s.getLname());
	    oldStudent.setAge(s.getAge());
	    oldStudent.setTotal_marks(s.getTotal_marks());

	    return studentrepo.save(oldStudent);
	}

}
