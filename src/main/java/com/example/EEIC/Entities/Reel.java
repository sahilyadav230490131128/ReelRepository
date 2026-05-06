package com.example.EEIC.Entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.repository.cdi.Eager;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "reels")
public class Reel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="reel_id")
    private Long reelId;
    @Column(name = "video_url")
    private String videoUrl;
    @Column(name="caption")
    private String caption;
    @Column(name="created_at")
    private LocalDateTime createdAt;
    @Enumerated(EnumType.STRING)
    private Visibility visibility;
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;
    @OneToMany(mappedBy = "reel",cascade = {CascadeType.PERSIST})
    private Set<Like> likes = new HashSet<>();
    @OneToMany(mappedBy = "reel")
    private List<Comment> comments = new ArrayList<>();

    public void addLikes(Like like)
    {
        likes.add(like);
    }


}
