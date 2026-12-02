import { useState, useEffect} from "react";

function App(){
  const[results, setResults]=useState([]);

  useEffect(()=>{
    fetch("http://localhost:8080/api/results")
    .then((response)=> response.json())
    .then((data)=> setResults(data));
  },[]);

  return(
    <div>
      <h1>ResultHub</h1>
      <ul>
        {results.map((r)=>(
          <li key={r.title}>
            {r.title} - {r.category}
            </li>
        ))}
      </ul>
    </div>
  );
}

export default App;