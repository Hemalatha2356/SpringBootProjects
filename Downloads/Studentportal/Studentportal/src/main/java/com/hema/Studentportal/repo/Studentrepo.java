package com.hema.Studentportal.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hema.Studentportal.model.Student;
@Repository
public interface Studentrepo extends JpaRepository<Student, Integer> {

    Student findBySname(String sname);

}