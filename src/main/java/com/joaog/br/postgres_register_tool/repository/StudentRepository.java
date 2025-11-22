package com.joaog.br.postgres_register_tool.repository;

import com.joaog.br.postgres_register_tool.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
