package com.example.twitter.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;

@Entity
@Table(name="user", schema = "twitter")

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = "id")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 30)
    @NotNull
    @NotBlank
    @NotEmpty
    private String username;

    @ToString.Exclude
    @Size(max = 100)
    @NotNull
    @NotBlank
    @NotEmpty
    private String password;

    @ToString.Exclude
    @Size(max = 100)
    @NotNull
    @NotBlank
    @NotEmpty
    @Email
    private String email;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name="user_role",
            schema="twitter",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();



    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Tweet> tweets = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Like> likes = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Retweet> retweets = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Comment> comments = new ArrayList<>();




    public void addTweet(Tweet tweet){

        if(tweet != null
                && tweet.getUser().equals(this)
                && !tweets.contains(tweet))
            tweets.add(tweet);
    }

    public void removeTweet(Tweet tweet){
        tweets.remove(tweet);
    }



    public void addLike(Like like){

        if(like != null
                && like.getUser().equals(this)
                && !likes.contains(like))
            likes.add(like);
    }

    public void removeLike(Like like){
        likes.remove(like);
    }




    public void addRetweet(Retweet retweet){

        if(retweet != null
                && retweet.getUser().equals(this)
                && !retweets.contains(retweet))
            retweets.add(retweet);
    }

    public void removeRetweet(Retweet retweet){
        retweets.remove(retweet);
    }



    public void addComment(Comment comment){

        if(comment != null
                && comment.getUser().equals(this)
                && !comments.contains(comment))
            comments.add(comment);
    }

    public void removeComment(Comment comment){
        comments.remove(comment);
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roles;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
