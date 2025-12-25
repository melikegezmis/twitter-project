package com.example.twitter.repository;

import com.example.twitter.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CommentRepository extends JpaRepository<Comment,Long> {

    @Query("SELECT COUNT(c) FROM Comment c WHERE c.tweet.id = :tweetId")
    long countComments(@Param("tweetId") Long tweetId);

    List<Comment> findByTweetId(Long tweetId);
}
