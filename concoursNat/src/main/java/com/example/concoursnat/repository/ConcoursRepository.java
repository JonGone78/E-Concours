package com.example.concoursnat.repository;

import com.example.concoursnat.entity.Concours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConcoursRepository extends JpaRepository<Concours, Long> {
}
