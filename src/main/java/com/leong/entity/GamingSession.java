package com.leong.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "gaming_sessions")
public class GamingSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long session_id;

    @Getter
    @Setter
    @ManyToOne
    @JoinColumn(name = "gameId")
    private Game game;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = true)
    private LocalDateTime endTime;

    @Column(nullable = true)
    private Integer durationMinutes;

    @Column(nullable = true, length = 500)
    private String notes;

    @CreationTimestamp
    private LocalDateTime createdAt;

}
