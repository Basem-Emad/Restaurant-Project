package com.spring.boot.resturantbackend.repositories;

import com.spring.boot.resturantbackend.models.ContactInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContactInfoRepo extends JpaRepository<ContactInfo, Long> {
    Optional<ContactInfo> findByEmail(String email);
    List<ContactInfo> findAllByAccountIdOrderByIdDesc(Long accountId);
    List<ContactInfo> findAllByOrderByIdDesc();
    boolean existsByEmail(String email);
}
