package com.example.EEIC.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name="reel_like",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id","reel_id"})
)
public class Like {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="like_id")
    private Long likeId;
    @Column(name="created_at")
    private LocalDateTime createdAt;
    @ManyToOne
    @JoinColumn(name="reel_id")
    private Reel reel;
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

}
