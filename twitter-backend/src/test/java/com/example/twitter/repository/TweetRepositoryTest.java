package com.example.twitter.repository;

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
public class TweetRepositoryTest {

    private TweetRepository tweetRepository;

    private UserRepository userRepository;

    private Tweet tweet1;

    private Tweet tweet2;

    private User user;

    @Autowired
    public TweetRepositoryTest(TweetRepository tweetRepository, UserRepository userRepository){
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



        tweet1 = new Tweet();

        tweet1.setContent("Tweet atıldı");

        tweet1.setCreateDate(LocalDateTime.now());

        tweet1.setUser(user);

        tweetRepository.save(tweet1);



        tweet2 = new Tweet();

        tweet2.setContent("Tweet atılmış");

        tweet2.setCreateDate(LocalDateTime.now());

        tweet2.setUser(user);

        tweetRepository.save(tweet2);
    }


    @AfterEach
    void tearDown(){
        tweetRepository.delete(tweet1);
        tweetRepository.delete(tweet2);
        userRepository.delete(user);
    }


    @Test
    @DisplayName("findByUserId should return tweets matching given userId")
    void findByUserId(){

        User resultUser = userRepository.findByUsername("melike").get();

        List<Tweet> resultTweets = tweetRepository.findByUserId(resultUser.getId());

        assertThat(resultTweets)
                .hasSize(2)
                .extracting(Tweet::getContent)
                .containsExactlyInAnyOrder(
                        "Tweet atıldı",
                        "Tweet atılmış"
                );
    }
}
