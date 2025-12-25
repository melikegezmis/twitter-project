import { useState } from "react";
import { useHistory } from "react-router-dom";
import axiosInstance, { setBasicAuth } from "../axios/axios";

const Login = () => {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");

  const history = useHistory();


  const handleLogin = async (e) => {
    e.preventDefault();
    setError("");

    try {
      setBasicAuth(username, password);
      await axiosInstance.get("/tweets");
      history.push("/alltweets");
    } catch (err) {
      setError("Kullanıcı adı veya şifre hatalı");
    }
  };



  return (
    <div className="min-h-screen flex items-center justify-center bg-violet-50">
      <form
        onSubmit={handleLogin}
        className="bg-white p-15 rounded-full shadow-xl w-full max-w-lg"
      >
        <div className="flex flex-row gap-20 justify-center">
            <button className="text-2xl font-bold text-center">
                Login
            </button>

            <button className="text-2xl font-bold text-center hover:text-violet-900"
                onClick={() => history.push("/register")}>
                Register
            </button>
        </div>

        {error && (
          <div className="mb-4 text-red-600 text-sm text-center">
            {error}
          </div>
        )}

        <div className="mb-4">
          <label className="block text-sm font-medium
           text-gray-700 mb-1">
            Username
          </label>
          <input
            type="text"
            className="w-full px-4 py-2 border rounded-full
             focus:outline-none focus:ring-2 focus:ring-purple-500"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
            required
          />
        </div>

        <div className="mb-6">
          <label className="block text-sm font-medium text-gray-700 mb-1">
            Password
          </label>
          <input
            type="password"
            className="w-full px-4 py-2 border rounded-full
             focus:outline-none focus:ring-2 focus:ring-purple-500"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />
        </div>

        <div className="flex justify-center">
          <button
            type="submit"
            className="w-60 bg-purple-500 hover:bg-purple-600
            text-white py-2 rounded-full font-semibold transition"
          >
            Login
          </button>
        </div>
      </form>
    </div>
  );
};

export default Login;
