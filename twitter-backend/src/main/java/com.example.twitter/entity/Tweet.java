package com.example.twitter.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tweet", schema = "twitter")

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(of="id")
public class Tweet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 300)
    @NotNull
    @NotBlank
    @NotEmpty
    private String content;

    @ToString.Exclude
    @Column(name = "create_date")
    private LocalDateTime createDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "tweet", cascade = CascadeType.ALL)
    private List<Comment> comments = new ArrayList<>();

    @OneToMany(mappedBy = "tweet", cascade = CascadeType.ALL)
    private List<Like> likes = new ArrayList<>();

    @OneToMany(mappedBy = "tweet", cascade = CascadeType.ALL)
    private List<Retweet> retweets = new ArrayList<>();




    public void addLike(Like like){

        if(like != null
                && like.getTweet().equals(this)
                && !likes.contains(like))
            likes.add(like);
    }

    public void removeLike(Like like){
        likes.remove(like);
    }



    public void addRetweet(Retweet retweet){

        if(retweet != null
                && retweet.getTweet().equals(this)
                && !retweets.contains(retweet))
            retweets.add(retweet);
    }

    public void removeRetweet(Retweet retweet){
        retweets.remove(retweet);
    }



    public void addComment(Comment comment){

        if(comment != null
                && comment.getTweet().equals(this)
                && !comments.contains(comment))
            comments.add(comment);
    }

    public void removeComment(Comment comment) {
        comments.remove(comment);
    }
}
