package com.example.cabinet_project.repository;

import com.example.cabinet_project.model.Complainant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplainantRepository extends JpaRepository<Complainant, Integer> {

}
