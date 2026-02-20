package com.spring.boot.resturantbackend.repositories;

import com.spring.boot.resturantbackend.models.Chef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChefRepo extends JpaRepository<Chef, Long> {
    List<Chef> findAllByOrderByIdAsc();
    List<Chef> findAllByOrderByNameAsc();
    Optional<Chef> findByName(String name);
    boolean existsByName(String name);
}
