import { useState } from "react";
import axiosInstance from "../axios/axios";
import TweetComments from "./TweetComments";
import AddTweet from "./AddTweet";
import EditTweet from "./EditTweet";

function Tweets({tweets, setTweets}) { 

    const [editingTweetId, setEditingTweetId] = useState(null);


    const handleLike = (tweetId, liked) => {

        const method = liked ? "delete" : "post";

        axiosInstance[method](`/likes/tweets/${tweetId}`)
        .then(() => {
            setTweets((previous) =>
            previous.map((t) =>
                t.id === tweetId
                ? { ...t,
                    likeCount: liked ? t.likeCount - 1 : t.likeCount + 1,
                    liked: liked ? false : true
                    }
                : t
            )
            );
        })
        .catch((err) => console.log(err));
    };



    const handleRetweet = (tweetId, retweeted) => {

        const method = retweeted ? "delete" : "post";

        axiosInstance[method](`/retweets/tweets/${tweetId}`)
        .then(() => {
            setTweets((previous) =>
            previous.map((t) =>
                t.id === tweetId
                ? {
                    ...t,
                    retweetCount: retweeted ? t.retweetCount - 1 : t.retweetCount + 1,
                    retweeted: retweeted ? false : true
                    }
                : t
            )
            );
        })
        .catch((err) => console.log(err));
    };



    const handleDeleteTweet = (tweetId) => {
        axiosInstance
            .delete(`/tweets/${tweetId}`)
            .then(() => {
                setTweets((previous) =>
                    previous.filter((t) => t.id !== tweetId)
                );
            })
            .catch((err) => alert(err.response.data.message));
    };



    return (
        <div>
            <AddTweet onTweetAdded={(newTweet) => setTweets([newTweet, ...tweets])} />

            {tweets.map((tweet) => {
            const liked = tweet.liked; 
            const retweeted = tweet.retweeted; 

            return (
                <div key={tweet.id} className="bg-white mt-5 p-4 rounded-lg shadow">


                    <div className="flex justify-between mt-2 mb-2">
                        <div className="flex justify-between gap-5">
                            <div className="font-semibold">
                                @{tweet.username}
                            </div>

                            <p className="text-xs self-end mb-1">
                                {tweet.createDate.slice(0,10)
                            +" "+tweet.createDate.slice(11,16)}
                            </p>
                        </div>

                        <div className="flex justify-end">
                            <button
                                onClick={() => handleDeleteTweet(tweet.id)}
                                className="text-red-500 text-sm ml-auto
                                 hover:text-red-700"
                            >
                                Sil
                            </button>
                        </div>
                    </div>

                    
                    <div className="flex justify-between">
                        <p className="mt-2 text-2xl pt-1 pb-1">{tweet.content}</p>

                        <button
                            onClick={() => {
                                setEditingTweetId(tweet.id);
                            }}
                            className="hover:bg-gray-200 rounded-full text-sm"
                        >
                            🖊️
                        </button>
                    </div>

                {editingTweetId === tweet.id && (
                        <EditTweet
                            tweet={tweet}
                            setTweets={setTweets}
                            setEditingTweetId={setEditingTweetId}
                        />
                    )}
                

                    <div className="mt-3 text-sm text-gray-500 flex gap-4">
                        <button onClick={() => handleLike(tweet.id, liked)}
                            className="text-sm">
                            <span className={`text-xl mr-1 ${liked ? "text-red-500" : "text-gray-700"}
                              hover:text-red-300`}>
                                ❤︎
                            </span> 

                            {tweet.likeCount}
                        </button>
                        <button onClick={() => handleRetweet(tweet.id, retweeted)}
                            className="text-sm">
                            <span className={`text-xl mr-2 ${retweeted ? "text-blue-500" : "text-gray-700"}
                             hover:text-blue-300`}>
                                ↳↰ 
                            </span> 
                            {tweet.retweetCount}
                        </button>
                        <span className="mt-1 mr-2 text-[17px]">
                            🗨️ {tweet.commentCount}</span>
                    </div>
                    

                    <TweetComments tweetId={tweet.id} setTweets={setTweets}/>

                </div>
                );
            })}
        </div>
    )
}

export default Tweets;