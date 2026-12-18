package com.zaid.crudSpringBootDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;

import com.zaid.crudSpringBootDemo.Entity.Student;

//@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
