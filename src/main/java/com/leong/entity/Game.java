package com.leong.entity;

import com.leong.enums.BacklogPriority;
import com.leong.enums.Platform;
import com.leong.enums.GameStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="games")
@Getter
@Setter
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Platform platform;

    @Column(nullable = true)
    private String genre;

    @Column(nullable = true)
    private String coverImageUrl;

    @Column(nullable = true, unique = true)
    private Long steamAppId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private GameStatus gameStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private BacklogPriority backlogPriority;

    @Column(nullable = false)
    @CreationTimestamp
    private LocalDate dateAdded;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @CreationTimestamp
    private LocalDateTime updatedAt;
}
