package com.example.employee.logo.repository;

import com.example.employee.logo.entity.FilterState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilterStateRepository extends JpaRepository<FilterState, Long> {

    FilterState findFirstByOrderByIdAsc();
}