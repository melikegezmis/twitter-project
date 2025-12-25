package com.example.twitter.repository;

import com.example.twitter.entity.Comment;
import com.example.twitter.entity.Tweet;
import com.example.twitter.entity.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class CommentRepositoryTest {

    private CommentRepository commentRepository;

    private TweetRepository tweetRepository;

    private UserRepository userRepository;

    private Comment comment;

    private Tweet tweet;

    private User user;

    @Autowired
    public CommentRepositoryTest(CommentRepository commentRepository,
                                 TweetRepository tweetRepository,
                                 UserRepository userRepository){
        this.commentRepository = commentRepository;
        this.tweetRepository = tweetRepository;
        this.userRepository = userRepository;
    }


    @BeforeEach
    void setUp(){
        user = new User();

        user.setUsername("melike");

        user.setPassword("1234");

        user.setEmail("melike@example.com");

        userRepository.save(user);



        tweet = new Tweet();

        tweet.setContent("Tweet atıldı");

        tweet.setCreateDate(LocalDateTime.now());

        tweet.setUser(user);

        tweetRepository.save(tweet);



        comment = new Comment();

        comment.setContent("Comment atıldı");

        comment.setCreateDate(LocalDateTime.now());

        comment.setUser(user);

        comment.setTweet(tweet);

        commentRepository.save(comment);
    }


    @AfterEach
    void tearDown(){
        commentRepository.delete(comment);
        tweetRepository.delete(tweet);
        userRepository.delete(user);
    }


    @Test
    @DisplayName("countComments should return comment count matching given tweetId")
    void countComments(){

        User resultUser = userRepository.findByUsername("melike").get();

        List<Tweet> resultTweets = tweetRepository.findByUserId(resultUser.getId());

        Long result = commentRepository.countComments(resultTweets.get(0).getId());


        assertThat(result).isNotNull();
        assertThat(result).isEqualTo(1);
    }


    @Test
    @DisplayName("findByTweetId should return comments matching given tweetId")
    void findByTweetId(){

        User resultUser = userRepository.findByUsername("melike").get();

        List<Tweet> resultTweets = tweetRepository.findByUserId(resultUser.getId());

        List<Comment> result = commentRepository.findByTweetId(resultTweets.get(0).getId());


        assertThat(result).isNotNull();
        assertThat(result.get(0).getContent()).isEqualTo("Comment atıldı");
        assertThat(result.get(0).getTweet().getContent()).isEqualTo("Tweet atıldı");
        assertThat(result.get(0).getUser().getUsername()).isEqualTo("melike");
    }
}
