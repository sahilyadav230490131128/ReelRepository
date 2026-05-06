package com.example.EEIC.Repositories;

import com.example.EEIC.Entities.Reel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReelRepository extends JpaRepository<Reel,Long> {

    @EntityGraph(attributePaths = {"user"})
    Page<Reel> findAll(Pageable pageable);
}
