package com.example.twitter.repository;

import com.example.twitter.entity.Retweet;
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
public class RetweetRepositoryTest {

    private RetweetRepository retweetRepository;

    private UserRepository userRepository;

    private TweetRepository tweetRepository;

    private Retweet retweet;

    private User user;

    private Tweet tweet;


    @Autowired
    public RetweetRepositoryTest(RetweetRepository retweetRepository,
                               UserRepository userRepository,
                               TweetRepository tweetRepository){
        this.retweetRepository = retweetRepository;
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


        retweet = new Retweet();

        retweet.setUser(user);

        retweet.setTweet(tweet);

        retweetRepository.save(retweet);
    }


    @AfterEach
    void tearDown(){
        retweetRepository.delete(retweet);
        tweetRepository.delete(tweet);
        userRepository.delete(user);
    }


    @Test
    @DisplayName("countRetweets should return retweet count matching given tweetId")
    void countRetweets(){
        User resultUser = userRepository.findByUsername("melike").get();

        List<Tweet> resultTweets = tweetRepository.findByUserId(resultUser.getId());

        Long result = retweetRepository.countRetweets(resultTweets.get(0).getId());


        assertThat(result).isNotNull();
        assertThat(result).isEqualTo(1);
    }


    @Test
    @DisplayName("findByUserIdAndTweetId should return Optional retweet matching given userId and tweetId")
    void findByUserIdAndTweetId(){

        User resultUser = userRepository.findByUsername("melike").get();

        List<Tweet> resultTweets = tweetRepository.findByUserId(resultUser.getId());

        Optional<Retweet> optionalRetweet =
                retweetRepository.findByUserIdAndTweetId(resultUser.getId(), resultTweets.get(0).getId());


        assertThat(optionalRetweet).isNotNull();
        assertThat(optionalRetweet.get().getUser().getUsername()).isEqualTo("melike");
        assertThat(optionalRetweet.get().getTweet().getContent()).isEqualTo("Tweet atıldı");
    }


    @Test
    @DisplayName("existsByUserIdAndTweetId should return boolean matching given userId and tweetId")
    void existsByUserIdAndTweetId(){
        User resultUser = userRepository.findByUsername("melike").get();

        List<Tweet> resultTweets = tweetRepository.findByUserId(resultUser.getId());

        Boolean result =
                retweetRepository.existsByUserIdAndTweetId(resultUser.getId(), resultTweets.get(0).getId());


        assertThat(result).isNotNull();
        assertThat(result).isEqualTo(true);
    }
}
