package com.example.EEIC.Repositories;

import com.example.EEIC.Entities.Like;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface LikeRepository extends JpaRepository<Like,Long> {
    @Query(
            "SELECT l FROM Like l WHERE l.user.id = :userId AND l.reel.reelId = :reelId "
    )
    Optional<Like> findByUserIdAndReelId(@Param("userId") Long userId,@Param("reelId") Long reelId);

     Long countByReel_ReelId(Long reelId);

     Set<Like> findAllByUserId(Long userId);

     @Query(
             "SELECT l.reel.reelId,count(l) FROM Like l WHERE l.reel.reelId IN :reelId GROUP BY l.reel.reelId"
     )
     List<Object[]> findLikesCount(@Param("reelId") List<Long> reelId);

     @Query(
             "SELECT l.reel.reelId FROM Like l WHERE l.user.id =:userId AND l.reel.reelId IN :reelIds"
     )
     List<Long> likedByUser(@Param("userId")Long userId,@Param("reelIds")List<Long> reelIds);
}
