package com.example.placement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.placement.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long> {
}
