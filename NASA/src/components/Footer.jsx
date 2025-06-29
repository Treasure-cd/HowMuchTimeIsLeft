export default function Footer( { setShowSideBar, data }) {
return (
        <footer>
            <div className="bgGrad">
                   <div>
                <h2>{data?.title}</h2>
                <h1>APOD Project <button onClick={() => {setShowSideBar(true)}}> <i className="fa-solid fa-circle-info"></i></button></h1>
                
            </div>   
            </div>
      
        </footer>
    )
}