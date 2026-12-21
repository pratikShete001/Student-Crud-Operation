package com.example.CrudOperations.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import com.example.CrudOperations.entity.Student;

@Component
public interface StudentRepository extends JpaRepository<Student,Long> {

	Optional<Student> findByIdAndDeletedFalse(Long id);
    List<Student> findByDeletedIsFalse(); // or findByDeletedFalse()
	
}
