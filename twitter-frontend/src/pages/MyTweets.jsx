import { useEffect, useState } from "react";
import axiosInstance from "../axios/axios";
import Tweets from "../components/Tweets";
import { useHistory } from "react-router-dom/cjs/react-router-dom.min";

function MyTweets() {
  const [tweets, setTweets] = useState([]);

  const history = useHistory();


  useEffect(() => {
    axiosInstance.get("/tweets")
      .then((res) => setTweets(res.data))
      .catch((err) => console.log(err));
  }, []);
    

  return (
    <div className="min-h-screen bg-violet-50 p-6">
      <div className="max-w-xl mx-auto space-y-4">
       <div className="flex flex-row gap-20 justify-center">
            <button className="text-2xl font-bold text-center hover:text-violet-900" 
                onClick={() => history.push("/alltweets")}>
                All Tweets
            </button>

            <button className="text-2xl font-bold text-center">
                My Tweets
            </button>
        </div>

        <Tweets tweets={tweets} setTweets={setTweets} />

      
      </div>
    </div>
  );
}

export default MyTweets;
