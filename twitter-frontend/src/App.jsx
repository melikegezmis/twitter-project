import './App.css'
import {
  BrowserRouter as Router,
  Route,
  Switch
} from "react-router-dom";
import Login from "./pages/Login";
import Register from "./pages/Register";
import MyTweets from "./pages/MyTweets";
import AllTweets from "./pages/AllTweets";

function App() {

  return (
      <Router>
          <Switch>
            <Route exact path="/"><Login /></Route>
            <Route path="/login"><Login /></Route>
            <Route path="/register"><Register /></Route>
            <Route path="/alltweets"><AllTweets /></Route>
            <Route path="/mytweets"><MyTweets/></Route>
          </Switch>
      </Router>
  );
    
}

export default App;
