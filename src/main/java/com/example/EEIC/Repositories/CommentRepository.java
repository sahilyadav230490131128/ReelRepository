package com.example.EEIC.Repositories;

import com.example.EEIC.Entities.Comment;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment,Long> {

    @EntityGraph(attributePaths = {"reel","user"})
    @Query(
            "SELECT c FROM Comment c WHERE c.reel.reelId=:reelId AND c.parentComment.commentId IS null"
    )
    List<Comment> findAllByReelId(@Param("reelId")Long reelId, Pageable pageable);

    @EntityGraph(attributePaths = {"user"})
    List<Comment> findAllByParentComment_CommentId(Long commentId,Pageable pageable);

    @Query(
            "SELECT c.reel.reelId,count(c) FROM Comment c WHERE c.reel.reelId IN :reelId GROUP BY c.reel.reelId"
    )
    List<Object[]> findCommentsCount(@Param("reelId") List<Long> reelId);
}
