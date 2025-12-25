package com.example.twitter.service;

import com.example.twitter.dto.request.CommentRequestDto;
import com.example.twitter.dto.response.CommentResponseDto;
import com.example.twitter.entity.Comment;
import com.example.twitter.entity.Tweet;
import com.example.twitter.entity.User;
import com.example.twitter.exceptions.UserNotFoundException;
import com.example.twitter.mapper.CommentMapper;
import com.example.twitter.repository.CommentRepository;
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
public class CommentServiceImplTest {

    @Mock
    CommentRepository repository;

    @Mock
    UserRepository userRepository;

    @Mock
    TweetRepository tweetRepository;

    @Mock
    CommentMapper mapper;

    @InjectMocks
    CommentServiceImpl service;



    @Test
    void getAllCommentsOfTweetShouldReturnCommentResponseDtoList(){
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

        Comment comment = new Comment();
        comment.setContent("Comment atıldı");
        comment.setCreateDate(LocalDateTime.now());
        comment.setUser(user);
        comment.setTweet(tweet);


        CommentResponseDto responseDto =
                new CommentResponseDto(7L,
                        "Comment atıldı",
                        LocalDateTime.now(), 7L,
                        "melike" );

        when(repository.findByTweetId(tweet.getId())).thenReturn(List.of(comment));
        when(mapper.toResponseDto(comment)).thenReturn(responseDto);

        List<CommentResponseDto> result = service.getAllCommentsOfTweet(tweet.getId());

        assertEquals(1, result.size());
        assertEquals(7L, result.get(0).id());
        assertEquals("Comment atıldı", result.get(0).content());
        assertEquals("melike", result.get(0).username());
    }


    @Test
    void addCommentShouldReturnCommentResponseDto(){
        CommentRequestDto requestDto =
                new CommentRequestDto("Comment atıldı");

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

        Comment entity = new Comment();
        entity.setContent("Comment atıldı");
        entity.setCreateDate(LocalDateTime.now());
        entity.setUser(user);
        entity.setTweet(tweet);

        Comment savedEntity = new Comment();
        entity.setId(7L);
        savedEntity.setContent("Comment atıldı");
        savedEntity.setCreateDate(LocalDateTime.now());
        savedEntity.setUser(user);
        savedEntity.setTweet(tweet);

        CommentResponseDto responseDto = new CommentResponseDto(
                7L,
                "Comment atıldı",
                LocalDateTime.now(), 7L,
                "melike"
        );

        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));
        when(tweetRepository.findById(tweet.getId())).thenReturn(Optional.of(tweet));
        when(mapper.toEntity(requestDto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(savedEntity);
        when(mapper.toResponseDto(savedEntity)).thenReturn(responseDto);

        CommentResponseDto result = service.addComment(user.getId(), tweet.getId(), requestDto);

        assertEquals("Comment atıldı", result.content());
        assertEquals("melike", result.username());
        verify(repository).save(entity);

    }


    @Test
    void deleteCommentWhenNotExistsShouldThrowException() {

        when(userRepository.findById(8L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class,
                () -> service.deleteComment(7L, 8L));
    }
}
