package com.example.twitter.service;

import com.example.twitter.dto.request.TweetRequestDto;
import com.example.twitter.dto.response.TweetResponseDto;
import com.example.twitter.entity.Tweet;
import com.example.twitter.entity.User;
import com.example.twitter.exceptions.TweetNotFoundException;
import com.example.twitter.mapper.TweetMapper;
import com.example.twitter.repository.TweetRepository;
import com.example.twitter.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TweetServiceImplTest {

    @Mock
    TweetRepository repository;

    @Mock
    UserRepository userRepository;

    @Mock
    TweetMapper mapper;

    @InjectMocks
    TweetServiceImpl service;


    @Test
    void getAllTweetsShouldReturnTweetResponseDtoList(){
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

        TweetResponseDto responseDto = new TweetResponseDto(
                8L,
                "Tweet atıldı",
                LocalDateTime.now(),
                7L,
                "melike",
                0,
                0,
                0,
                false,
                false
        );

        when(repository.findAll()).thenReturn(List.of(tweet));
        when(mapper.toResponseDto(tweet, user)).thenReturn(responseDto);

        List<TweetResponseDto> result = service.getAllTweets(user);

        assertEquals(1, result.size());
        assertEquals(8L, result.get(0).id());
        assertEquals("Tweet atıldı", result.get(0).content());
        assertEquals(7L, result.get(0).userId());
        assertEquals("melike",result.get(0).username());
        assertEquals(0, result.get(0).likeCount());
        assertEquals(0, result.get(0).retweetCount());
        assertEquals(0, result.get(0).commentCount());
        assertEquals(false, result.get(0).liked());
        assertEquals(false, result.get(0).retweeted());

    }


    @Test
    void getAllTweetsOfUserShouldReturnTweetResponseDtoList(){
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

        TweetResponseDto responseDto = new TweetResponseDto(
                8L,
                "Tweet atıldı",
                LocalDateTime.now(),
                7L,
                "melike",
                0,
                0,
                0,
                false,
                false
        );

        when(repository.findByUserId(user.getId())).thenReturn(List.of(tweet));
        when(mapper.toResponseDto(tweet, user)).thenReturn(responseDto);

        List<TweetResponseDto> result = service.getAllTweetsOfUser(user);

        assertEquals(1, result.size());
        assertEquals(8L, result.get(0).id());
        assertEquals("Tweet atıldı", result.get(0).content());
        assertEquals(7L, result.get(0).userId());
        assertEquals("melike",result.get(0).username());
        assertEquals(0, result.get(0).likeCount());
        assertEquals(0, result.get(0).retweetCount());
        assertEquals(0, result.get(0).commentCount());
        assertEquals(false, result.get(0).liked());
        assertEquals(false, result.get(0).retweeted());

    }


    @Test
    void getTweetByIdShouldReturnTweetResponseDto(){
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

        TweetResponseDto responseDto = new TweetResponseDto(
                8L,
                "Tweet atıldı",
                LocalDateTime.now(),
                7L,
                "melike",
                0,
                0,
                0,
                false,
                false
        );

        when(repository.findById(tweet.getId())).thenReturn(Optional.of(tweet));
        when(mapper.toResponseDto(tweet, user)).thenReturn(responseDto);

        TweetResponseDto result = service.getTweetById(tweet.getId(),user);

        assertEquals(8L, result.id());
        assertEquals("Tweet atıldı", result.content());
        assertEquals(7L, result.userId());
        assertEquals("melike",result.username());
        assertEquals(0, result.likeCount());
        assertEquals(0, result.retweetCount());
        assertEquals(0, result.commentCount());
        assertEquals(false, result.liked());
        assertEquals(false, result.retweeted());

    }


    @Test
    void getTweetByIdWhenNotExistsShouldThrowException() {

        User user = new User();
        user.setId(7L);
        user.setUsername("melike");
        user.setPassword("1234");
        user.setEmail("melike@example.com");

        when(repository.findById(8L)).thenReturn(Optional.empty());

        assertThrows(TweetNotFoundException.class,
                () -> service.getTweetById(8L, user));
    }



    @Test
    void createTweetShouldReturnTweetResponseDto(){

        TweetRequestDto requestDto = new TweetRequestDto(
          "Tweet atıldı"
        );

        User user = new User();
        user.setId(7L);
        user.setUsername("melike");
        user.setPassword("1234");
        user.setEmail("melike@example.com");

        Tweet entity = new Tweet();
        entity.setContent("Tweet atıldı");
        entity.setCreateDate(LocalDateTime.now());
        entity.setUser(user);

        Tweet savedEntity = new Tweet();
        savedEntity.setId(8L);
        savedEntity.setContent("Tweet atıldı");
        savedEntity.setCreateDate(LocalDateTime.now());
        savedEntity.setUser(user);

        TweetResponseDto responseDto = new TweetResponseDto(
                8L,
                "Tweet atıldı",
                LocalDateTime.now(),
                7L,
                "melike",
                0,
                0,
                0,
                false,
                false
        );

        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        when(mapper.toEntity(requestDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(savedEntity);
        when(mapper.toResponseDto(savedEntity, user)).thenReturn(responseDto);

        TweetResponseDto result = service.createTweet(user.getId(), requestDto);

        assertEquals(8L, result.id());
        assertEquals("Tweet atıldı", result.content());
        assertEquals(7L, result.userId());
        assertEquals("melike",result.username());
        assertEquals(0, result.likeCount());
        assertEquals(0, result.retweetCount());
        assertEquals(0, result.commentCount());
        assertEquals(false, result.liked());
        assertEquals(false, result.retweeted());
        verify(repository).save(entity);

    }

}
