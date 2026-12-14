import React, { useState } from 'react'
import CourseServices from '../services/ProductServices'
import { useNavigate } from 'react-router-dom';

export default function Form() {

    const navigate = useNavigate();

    const [formdetails, setFormDetails] = useState({ cid: "", cname: "", duration: "", capacity: "" });

    const handleChange = (event) => {
        // Destructuring
        let { name, value } = event.target;
        setFormDetails({ ...formdetails, [name]: value });
    }

    // After Adding the course navigate to the Course Component
    const addProduct = (event) => {
        event.preventDefault();

        CourseServices.addCourse(formdetails);
        navigate("/product")
    }

    // Reset the Form 
    const resetForm = () => {
        setFormDetails({
            cid: "",
            cname: "",
            duration: "",
            capacity: ""
        });
    };

    return (
        <div className="max-w-lg mx-auto mt-10 p-6 bg-white shadow-lg rounded-xl">

            <h2 className="text-2xl font-bold text-center mb-6">
                Add New Product
            </h2>

            <form className="space-y-4">

                {/* Course ID */}
                <div>
                    <label className="block font-medium mb-1">
                        Product ID
                    </label>

                    <input
                        type="number"
                        name="cid"
                        placeholder="Enter Product ID"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.cid}
                        onChange={handleChange}
                    />
                </div>

                {/* Course Name */}
                <div>
                    <label className="block font-medium mb-1">
                        Product Name
                    </label>

                    <input
                        type="text"
                        name="cname"
                        placeholder="Enter Product Name"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.cname}
                        onChange={handleChange}
                    />
                </div>

                {/* Duration */}
                <div>
                    <label className="block font-medium mb-1">
                        Quantitiy
                    </label>

                    <input
                        type="number"
                        name="duration"
                        placeholder="Enter Quantity"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.duration}
                        onChange={handleChange}
                    />
                </div>

                {/* Capacity */}
                <div>
                    <label className="block font-medium mb-1">
                        Price
                    </label>

                    <input
                        type="number"
                        name="capacity"
                        placeholder="Enter Product Price"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.capacity}
                        onChange={handleChange}
                    />
                </div>

                 {/* MFG Date */}
                <div>
                    <label className="block font-medium mb-1">
                        Manufacture Date
                    </label>

                    <input
                        type="date"
                        name="capacity"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.capacity}
                        onChange={handleChange}
                    />
                </div>

                  {/* Category Id */}
                <div>
                    <label className="block font-medium mb-1">
                        Category Id
                    </label>

                    <input
                        type="number"
                        name="category"
                        placeholder="Enter Product Category"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.capacity}
                        onChange={handleChange}
                    />
                </div>

                {/* Buttons */}
                <div className="flex gap-3">

                    <button
                        type="button"
                        className="w-full bg-blue-600 hover:bg-blue-700 text-white py-2 rounded-lg"
                        onClick={addProduct}
                    >
                        Add Product
                    </button>

                    <button
                        type="button"
                        className="w-full bg-gray-500 hover:bg-gray-600 text-white py-2 rounded-lg"
                        onClick={resetForm}
                    >
                        Reset
                    </button>

                </div>

            </form>
        </div>
    )
}
