
import { Route, Routes, Navigate, useNavigate } from "react-router-dom";

import MyNavbar from "./components/MyNavbar";
import Home from "./pages/Home";
import Product from "./pages/Product";
import About from "./pages/About";
import Form from "./pages/Form";
import EditForm from "./pages/EditForm";
import Login from "./components/Login";

function App() {

    const navigate = useNavigate();

    const isAuthenticated = !!sessionStorage.getItem("username");

    const handleLogin = (username, password, data) => {

        sessionStorage.setItem("username", username);
        sessionStorage.setItem("password", password);

        navigate("/home");
    };

    return (
        <>

            {isAuthenticated && <MyNavbar />}

            <Routes>

                <Route path="/login" element={
                    isAuthenticated
                        ? <Navigate to="/home" />
                        : <Login onLogin={handleLogin} />
                } />

                <Route path="/" element={
                    <Navigate to={isAuthenticated ? "/home" : "/login"} />
                } />

                <Route path="/home" element={
                    isAuthenticated ? <Home /> : <Navigate to="/login" />
                } />

                <Route path="/product" element={
                    isAuthenticated ? <Product /> : <Navigate to="/login" />
                } />

                <Route path="/about" element={
                    isAuthenticated ? <About /> : <Navigate to="/login" />
                } />

                <Route path="/form" element={
                    isAuthenticated ? <Form /> : <Navigate to="/login" />
                } />

                <Route path="/edit/:id" element={
                    isAuthenticated ? <EditForm /> : <Navigate to="/login" />
                } />

            </Routes>

        </>
    );
}

export default App;
