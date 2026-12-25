package com.zaid.crudSpringBootDemo.repository;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;

import com.zaid.crudSpringBootDemo.Entity.Student;

//@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {


    //findBy + fieldName + condition

    Optional<Student> findByIdAndDeletedIsFalse(Long id);

    List<Student> findByDeletedIsFalse();

    boolean existsByEmail(String emailId);
}
