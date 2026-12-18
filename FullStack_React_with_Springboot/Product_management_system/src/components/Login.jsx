
import { useState } from "react";
import axios from "axios";

function Login({ onLogin }) {

    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");

    const handleLogin = async (e) => {

        e.preventDefault();
        setError("");

        try {

            // Check credentials using protected API
            const response = await axios.get(
                "http://localhost:9090/product/getproducts",
                {
                    auth: {
                        username: username,
                        password: password
                    }
                }
            );

            // Login successful
            onLogin(username, password, response.data);

        } catch (error) {

            // Print actual error in browser console
            console.error("Login Error:", error);
            console.error("Error Response:", error.response);
            console.error("Status:", error.response?.status);
            console.error("Data:", error.response?.data);

            if (error.response?.status === 401) {

                setError("Invalid username or password!");

            } else if (error.response?.status === 403) {

                setError("Access Forbidden! Check Spring Security configuration.");

            } else if (error.response?.status === 404) {

                setError("API endpoint not found! Check backend URL.");

            } else if (error.response?.status >= 500) {

                setError("Server error! Check Spring Boot console.");

            } else if (!error.response) {

                setError("Server not reachable or CORS error!");

            } else {

                setError(`Something went wrong! Status: ${error.response.status}`);
            }
        }
    };

    return (

        <div className="flex justify-center items-center h-screen bg-gray-100">

            <form onSubmit={handleLogin}
                className="bg-white p-8 rounded-lg shadow-lg w-96">

                <h2 className="text-2xl font-bold mb-5 text-center">
                    Login
                </h2>

                <input
                    type="text"
                    placeholder="Username"
                    value={username}
                    onChange={(e) => setUsername(e.target.value)}
                    className="border p-3 w-full mb-4 rounded"
                    required
                />

                <input
                    type="password"
                    placeholder="Password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    className="border p-3 w-full mb-4 rounded"
                    required
                />

                {error && (
                    <p className="text-red-500 mb-3">{error}</p>
                )}

                <button
                    type="submit"
                    className="bg-blue-500 text-white p-3 w-full rounded hover:bg-blue-600">
                    Login
                </button>

            </form>

        </div>
    );
}

export default Login;
