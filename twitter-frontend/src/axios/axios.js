import axios from "axios";

const axiosInstance = axios.create({
  baseURL: "http://localhost:9000/twitter",
  headers: {
    "Content-Type": "application/json",
  },
});

export const setBasicAuth = (username, password) => {
  const encoded = btoa(`${username}:${password}`);
  axiosInstance.defaults.headers.common[
    "Authorization"
  ] = `Basic ${encoded}`;
};

export default axiosInstance;
