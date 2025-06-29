export default function SideBar({ setShowSideBar, data }) {
    return (
        <div className="sidebar">
            <div className="sidebar-contents">
                <h2>{data?.title}</h2>
                <div>
                    <p><strong>Description</strong></p>
                    <p>{data?.explanation}</p>
                </div>
                <button onClick={() => setShowSideBar(false)} className="close-btn">
                    <i className="fa-solid fa-arrow-right"></i> Close
                </button>
            </div>
        </div>
    )
}