import { useEffect, useState } from "react";
import axiosInstance from "../axios/axios";

function TweetComments({ tweetId, setTweets }) {
    const [comments, setComments] = useState([]);
    const [content, setContent] = useState("");
    const [editContent, setEditContent] = useState("");
    const [editingCommentId, setEditingCommentId] = useState(null);

    useEffect(() => {
        if (!tweetId) return;

        axiosInstance
        .get(`/comments/tweets/${tweetId}`)
        .then((res) => setComments(res.data))
        .catch((err) => console.log(err));
    }, [tweetId]);


    const handleComment = () => {
        if (!content.trim()) return;

        axiosInstance.post(`/comments/tweets/${tweetId}`, {
               content: content,
            }).then((res) => {
                setComments((prev) => [...prev, res.data]);
                setContent("");

                setTweets((prev) =>
                prev.map((t) =>
                    t.id === tweetId
                    ? { ...t, commentCount: t.commentCount + 1 }
                    : t
                ))
            })
            .catch((err) => console.log(err));
    };



    const handleDeleteComment = (commentId) => {

        axiosInstance
            .delete(`/comments/${commentId}`)
            .then(() => {
            setComments((prev) => prev.filter((c) => c.id !== commentId));
            setTweets((prev) =>
                prev.map((t) =>
                    t.id === tweetId
                    ? { ...t, commentCount: t.commentCount - 1 }
                    : t
                ))
            })
            .catch((err) => alert(err.response.data.message));
    };


    const handleUpdateComment = (commentId) => {
    axiosInstance
        .put(`/comments/${commentId}`, { content: editContent })
        .then((res) => {
            setComments((previous) =>
                previous.map((c) => (c.id === commentId ? res.data : c))
                );
            setEditingCommentId(null); 
        })
        .catch((err) => {
            alert(err.response.data.message);
        });
  };




    return (
        <div className="mt-4 space-y-2">
        <h3 className="font-semibold">Yorumlar</h3>
        {comments.length === 0 && <p>Henüz yorum yok.</p>}
        {comments.map((c) => (
            <div key={c.id} className="flex flex-col bg-violet-50 p-2 rounded">

                <div className="flex flex-row justify-between">


                    <div className="flex justify-between gap-1">
                        <div className="text-sm font-semibold w-15">@{c.username}</div>
                        <p className="text-xs mt-1">{c.createDate.slice(0,10)
                        +" "+c.createDate.slice(11,16)}
                        </p>
                    </div>

                    

                    <div className="flex justify-end">
                        <button
                                className="text-red-500 text-sm w-5 hover:text-red-700"
                                    onClick={() => handleDeleteComment(c.id)}
                                >
                                Sil
                        </button>
                    </div>
                </div>


                <div className="flex justify-between">
                    <p className="text-md pt-2">{c.content}</p>

                    <button
                        onClick={() => {
                            setEditingCommentId(c.id);
                            setEditContent(c.content);
                        }}
                        className="hover:bg-gray-200 rounded-full text-sm"
                    >
                        🖊️
                    </button>
                </div>

               {editingCommentId === c.id && (
                    <div className="mt-2 space-y-2">
                    <textarea
                        value={editContent}
                        onChange={(e) => setEditContent(e.target.value)}
                        className="w-full border rounded p-2 bg-white
                        focus:outline-none focus:ring-2 focus:ring-purple-500"
                    />

                    <div className="flex gap-2 justify-end">
                            <button
                                className="text-gray-500 hover:text-gray-800"
                                onClick={() => setEditingCommentId(null)}
                            >
                                İptal
                            </button>

                            <button
                                className="bg-purple-500 hover:bg-purple-700 text-white px-3 py-1 rounded"
                                onClick={() => handleUpdateComment(c.id)}
                            >
                                Kaydet
                            </button>
                    </div>
                </div>
                )}

                
            </div>
        ))}


        <div className="mt-4 flex gap-2">
            <input
                type="text"
                value={content}
                onChange={(e) => setContent(e.target.value)}
                placeholder="Yorum yaz..."
                className="flex-1 border rounded px-3 py-1 text-sm
                focus:outline-none focus:ring-2 focus:ring-purple-500"
            />

            <button
                onClick={handleComment}
                className="bg-purple-500 text-white px-4 py-1 rounded text-sm
                 hover:bg-purple-700"
            >
                Gönder
            </button>
            </div>
        </div>
    );
}

export default TweetComments;