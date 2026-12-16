package com.example.urlShortcutter.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.urlShortcutter.entity.ShortUrl;

public interface ShortUrlRepository extends JpaRepository<ShortUrl, Long> {

    List<ShortUrl> findByGithubIdOrderByCreatedAtDesc(long githubId);

    Optional<ShortUrl> findByUser_GithubIdAndSlug(long githubId, String slug);

    Optional<ShortUrl> findByIdAndUser_GithubId(long id, long githubId);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            UPDATE ShortUrl s
            SET s.countToClick = s.countToClick + 1
            WHERE s.id = :id
            """)
    int incrementCountToClick(@Param("id") long id);
}