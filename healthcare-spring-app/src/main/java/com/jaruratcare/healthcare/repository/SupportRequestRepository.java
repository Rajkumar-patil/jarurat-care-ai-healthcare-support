package com.jaruratcare.healthcare.repository;

import com.jaruratcare.healthcare.model.SupportRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupportRequestRepository extends JpaRepository<SupportRequest, Long> {
}
