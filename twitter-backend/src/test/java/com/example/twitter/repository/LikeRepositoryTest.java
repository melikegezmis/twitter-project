package com.example.twitter.repository;

import com.example.twitter.entity.Like;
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
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class LikeRepositoryTest {

    private LikeRepository likeRepository;

    private UserRepository userRepository;

    private TweetRepository tweetRepository;

    private Like like;

    private User user;

    private Tweet tweet;


    @Autowired
    public LikeRepositoryTest(LikeRepository likeRepository,
                              UserRepository userRepository,
                              TweetRepository tweetRepository){
        this.likeRepository = likeRepository;
        this.userRepository = userRepository;
        this.tweetRepository = tweetRepository;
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


        like = new Like();

        like.setUser(user);

        like.setTweet(tweet);

        likeRepository.save(like);
    }


    @AfterEach
    void tearDown(){
        likeRepository.delete(like);
        tweetRepository.delete(tweet);
        userRepository.delete(user);
    }


    @Test
    @DisplayName("countLikes should return like count matching given tweetId")
    void countLikes(){
        User resultUser = userRepository.findByUsername("melike").get();

        List<Tweet> resultTweets = tweetRepository.findByUserId(resultUser.getId());

        Long result = likeRepository.countLikes(resultTweets.get(0).getId());


        assertThat(result).isNotNull();
        assertThat(result).isEqualTo(1);
    }


    @Test
    @DisplayName("findByUserIdAndTweetId should return Optional like matching given userId and tweetId")
    void findByUserIdAndTweetId(){

        User resultUser = userRepository.findByUsername("melike").get();

        List<Tweet> resultTweets = tweetRepository.findByUserId(resultUser.getId());

        Optional<Like> optionalLike =
                likeRepository.findByUserIdAndTweetId(resultUser.getId(), resultTweets.get(0).getId());


        assertThat(optionalLike).isNotNull();
        assertThat(optionalLike.get().getUser().getUsername()).isEqualTo("melike");
        assertThat(optionalLike.get().getTweet().getContent()).isEqualTo("Tweet atıldı");
    }


    @Test
    @DisplayName("existsByUserIdAndTweetId should return boolean matching given userId and tweetId")
    void existsByUserIdAndTweetId(){
        User resultUser = userRepository.findByUsername("melike").get();

        List<Tweet> resultTweets = tweetRepository.findByUserId(resultUser.getId());

        Boolean result =
                likeRepository.existsByUserIdAndTweetId(resultUser.getId(), resultTweets.get(0).getId());


        assertThat(result).isNotNull();
        assertThat(result).isEqualTo(true);
    }

}
