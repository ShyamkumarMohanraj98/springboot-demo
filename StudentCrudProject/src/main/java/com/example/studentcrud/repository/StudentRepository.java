 package com.example.studentcrud.repository;

import com.example.studentcrud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> // why they give student and long they getiing entity that is student which convert the data to table and long whihc primary key
{
}