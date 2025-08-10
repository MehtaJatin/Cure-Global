package com.cure.global.consultant.repository;

import com.cure.global.consultant.entity.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QueryRepository extends JpaRepository<Query, Long> {
    // Custom query methods can be added here if needed
}
