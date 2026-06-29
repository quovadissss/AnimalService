package com.lab.vetcare_v2.repositories;

import com.lab.vetcare_v2.models.Owner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OwnerRepo extends JpaRepository<Owner, Long> {

    boolean existsByUserId(Long userId);
    @Query("SELECT o.ownerId FROM Owner o WHERE o.userId = :userId")
    List<Long> getOwnerIdsByUserId(@Param("userId") Long userId);
}
