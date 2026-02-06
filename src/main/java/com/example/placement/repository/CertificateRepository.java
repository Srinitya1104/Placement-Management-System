package com.example.placement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.placement.entity.Certificate;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {
}
