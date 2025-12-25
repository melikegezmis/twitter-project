package com.example.twitter.service;

import com.example.twitter.entity.Like;
import com.example.twitter.entity.Tweet;
import com.example.twitter.entity.User;
import com.example.twitter.exceptions.LikeNotFoundException;
import com.example.twitter.exceptions.TwitterException;
import com.example.twitter.repository.LikeRepository;
import com.example.twitter.repository.TweetRepository;
import com.example.twitter.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LikeServiceImplTest {

    @Mock
    LikeRepository repository;

    @Mock
    UserRepository userRepository;

    @Mock
    TweetRepository tweetRepository;

    @InjectMocks
    LikeServiceImpl service;


    @Test
    void likeTweetWhenNotExistsShouldThrowException() {

        User user = new User();
        user.setId(7L);
        user.setUsername("melike");
        user.setPassword("1234");
        user.setEmail("melike@example.com");

        Tweet tweet = new Tweet();
        tweet.setId(8L);
        tweet.setContent("Tweet atıldı");
        tweet.setCreateDate(LocalDateTime.now());
        tweet.setUser(user);

        assertThrows(TwitterException.class,
                () -> service.likeTweet(7L, 8L));
    }


    @Test
    void likeTweet(){

        User user = new User();
        user.setId(7L);
        user.setUsername("melike");
        user.setPassword("1234");
        user.setEmail("melike@example.com");

        Tweet tweet = new Tweet();
        tweet.setId(7L);
        tweet.setContent("Tweet atıldı");
        tweet.setCreateDate(LocalDateTime.now());
        tweet.setUser(user);

        Like entity = new Like();
        entity.setUser(user);
        entity.setTweet(tweet);

        Like savedEntity = new Like();
        savedEntity.setId(7L);
        savedEntity.setUser(user);
        savedEntity.setTweet(tweet);

        when(repository.existsByUserIdAndTweetId(7L, 7L)).thenReturn(false);
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        when(tweetRepository.findById(tweet.getId())).thenReturn(Optional.of(tweet));
        when(repository.save(entity)).thenReturn(savedEntity);
        service.likeTweet(7L,7L);

        verify(repository).save(entity);

    }


    @Test
    void dislikeTweetWhenNotExistsShouldThrowException() {

        assertThrows(LikeNotFoundException.class,
                () -> service.dislikeTweet(7L, 8L));
    }
}
