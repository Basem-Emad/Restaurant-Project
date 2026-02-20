package com.spring.boot.resturantbackend.repositories;

import com.spring.boot.resturantbackend.models.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepo extends JpaRepository<Order, Long> {
    Optional<Order> findByCode(String code);
    List<Order> findAllByAccountId(Long accountId);
    List<Order> findAllByAccountIdOrderByIdDesc(Long accountId);
    List<Order> findAllByOrderByIdDesc();
    boolean existsByCode(String code);

    @Query("SELECT SUM(o.totalPrice) FROM Order o WHERE o.account.id = :accountId")
    Double sumTotalPriceByAccountId(Long accountId);

    @Query("SELECT COUNT(o) FROM Order o WHERE o.account.id = :accountId")
    Long countByAccountId(Long accountId);
}
