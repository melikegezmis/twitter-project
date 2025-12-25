package com.example.twitter.service;

import com.example.twitter.entity.Retweet;
import com.example.twitter.entity.Tweet;
import com.example.twitter.entity.User;
import com.example.twitter.exceptions.RetweetNotFoundException;
import com.example.twitter.exceptions.TwitterException;
import com.example.twitter.repository.RetweetRepository;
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
public class RetweetServiceImplTest {

    @Mock
    RetweetRepository repository;

    @Mock
    UserRepository userRepository;

    @Mock
    TweetRepository tweetRepository;

    @InjectMocks
    RetweetServiceImpl service;


    @Test
    void RetweetTweetWhenNotExistsShouldThrowException() {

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
                () -> service.retweet(7L, 8L));
    }


    @Test
    void retweet(){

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

        Retweet entity = new Retweet();
        entity.setUser(user);
        entity.setTweet(tweet);

        Retweet savedEntity = new Retweet();
        savedEntity.setId(7L);
        savedEntity.setUser(user);
        savedEntity.setTweet(tweet);

        when(repository.existsByUserIdAndTweetId(7L, 7L)).thenReturn(false);
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        when(tweetRepository.findById(tweet.getId())).thenReturn(Optional.of(tweet));
        when(repository.save(entity)).thenReturn(savedEntity);
        service.retweet(7L,7L);

        verify(repository).save(entity);

    }


    @Test
    void deleteRetweetTweetWhenNotExistsShouldThrowException() {

        assertThrows(RetweetNotFoundException.class,
                () -> service.deleteRetweet(7L, 8L));
    }

}
