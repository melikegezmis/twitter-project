import { useState } from "react";
import axiosInstance from "../axios/axios";

function EditTweet({ tweet, setTweets, setEditingTweetId }) {
  const [editContent, setEditContent] = useState(tweet.content);

  const handleUpdateTweet = () => {
    axiosInstance
        .put(`/tweets/${tweet.id}`, { content: editContent })
        .then((res) => {
            setTweets((previous) =>
                previous.map((t) => (t.id === tweet.id ? res.data : t))
            );
            setEditingTweetId(null); 
        })
        .catch((err) => {
            alert(err.response.data.message);
        });
  };

  return (
    <div className="mt-2 space-y-2">
        <textarea
            value={editContent}
            onChange={(e) => setEditContent(e.target.value)}
            className="w-full border rounded p-2 bg-gray-50
            focus:outline-none focus:ring-2 focus:ring-purple-500"
        />

      <div className="flex gap-2 justify-end">
            <button
                className="text-gray-600 hover:text-gray-900"
                onClick={() => setEditingTweetId(null)}
            >
                İptal
            </button>

            <button
                className="bg-purple-500 hover:bg-purple-700
                 text-white px-3 py-1 rounded"
                onClick={handleUpdateTweet}
            >
                Kaydet
            </button>
        </div>
    </div>
  );
}

export default EditTweet;