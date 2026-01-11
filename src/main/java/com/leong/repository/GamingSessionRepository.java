package com.leong.repository;

import com.leong.entity.GamingSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GamingSessionRepository extends JpaRepository<GamingSession, Long> {
}
