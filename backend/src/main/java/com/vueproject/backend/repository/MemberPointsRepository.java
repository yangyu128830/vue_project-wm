package com.vueproject.backend.repository;

import com.vueproject.backend.entity.MemberPoints;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberPointsRepository extends JpaRepository<MemberPoints, Long> {
    MemberPoints findByUserId(Long userId);
}