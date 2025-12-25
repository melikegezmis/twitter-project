package com.example.twitter.repository;

import com.example.twitter.entity.Retweet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface RetweetRepository extends JpaRepository<Retweet, Long> {

    @Query("SELECT COUNT(r) FROM Retweet r WHERE r.tweet.id = :tweetId")
    long countRetweets(@Param("tweetId") Long tweetId);

    Optional<Retweet> findByUserIdAndTweetId(Long userId, Long tweetId);

    boolean existsByUserIdAndTweetId(Long userId, Long tweetId);
}
