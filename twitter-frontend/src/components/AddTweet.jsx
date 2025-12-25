import { useState } from "react";
import axiosInstance from "../axios/axios";


function AddTweet({ onTweetAdded }) {
  const [content, setContent] = useState("");

  const handleSubmit = () => {
    if (!content) return;

    axiosInstance
      .post("/tweets", { content })
      .then((res) => {
        onTweetAdded(res.data);
        setContent("");
      })
      .catch((err) => console.log(err));
  };

  return (
    <div className="flex gap-2 mb-4">
      <input
        type="text"
        placeholder="Ne düşünüyorsun?"
        value={content}
        onChange={(e) => setContent(e.target.value)}
        className="flex-1 shadow rounded p-2 bg-white
        focus:outline-none focus:ring-2 focus:ring-purple-500"
      />
      <button
        className="bg-purple-500 hover:bg-purple-700
         text-white px-4 rounded hover:bg-puple-600"
        onClick={handleSubmit}
      >
        Tweetle
      </button>
    </div>
  );
}

export default AddTweet;