import React, { useEffect, useState} from "react";
import Footer from "./components/Footer"
import SideBar from "./components/SideBar"
import Main from "./components/main"
import { use } from "react";

function App() {
  const [data, setDeta] = useState(null);
  const [loading, setLoading] = useState(false);
  const [showSideBar, setShowSideBar] = useState(false);
  const NASA_KEY = import.meta.env.VITE_NASA_API_KEY;

  useEffect(() => {
    async function fetchAPIData() {
      const url = 'https://api.nasa.gov/planetary/apod' + `?api_key=${NASA_KEY}`

      const today = new Date().toDateString();
      const localKey = `NASA-${today}`;
      if (localStorage.getItem(localKey)) {
        const apiData = JSON.parse(localStorage.getItem(localKey));
        setDeta(apiData);
        console.log('DATA FROM LOCAL STORAGe');
        return;
      }
      localStorage.clear();
      try {
        const res = await fetch(url);
        const apidata = await res.json();
        localStorage.setItem(localKey, JSON.stringify(apidata));
        setDeta(apidata);
        console.log('DATA FROM API');
        console.log('DATA\n', apidata);

      } catch (error) {
        console.error(error.message);
      }
    }

    fetchAPIData();
  }, []);
  return (
    <div className="App">
     {data ? (<Main data={data} />) : (
      <div className="loading">
        <h1>Loading...</h1>
        </div>)}
      {showSideBar && (
        <>
          <div className="overlay" onClick={() => setShowSideBar(false)} />
          <SideBar data={data} setShowSideBar={setShowSideBar} />
        </>
      )}
      <Footer data={data} setShowSideBar={setShowSideBar} />
    </div>

  )
}

export default App