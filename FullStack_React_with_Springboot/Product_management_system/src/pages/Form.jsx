import React, { useState } from 'react'
import { useNavigate } from 'react-router-dom';
import ProductServices from '../services/ProductServices';

export default function Form() {

    const navigate = useNavigate();

    const [formdetails, setFormDetails] = useState({ pid: "", pname: "", qty: "", price: "", mfgdate: "", cid: "" });

    const handleChange = (event) => {
        // Destructuring
        let { name, value } = event.target;
        setFormDetails({ ...formdetails, [name]: value });
    }

    // After Adding the course navigate to the Course Component
    // const addProduct = (event) => {
    //     event.preventDefault();

    //     ProductServices.addProduct(formdetails);
    //     navigate("/product")
    // }

  // Using Async Await  
 // After Adding the product navigate to the Product Component
const addProduct = async (event) => {
    event.preventDefault();

    try {
        const response = await ProductServices.addProduct(formdetails);

        console.log("Product added successfully");
        navigate("/product");

    } catch (error) {
        console.log("Error adding product:", error);
    }
};

    // Reset the Form 
    const resetForm = () => {
        setFormDetails({
            pid: "",
            pname: "",
            qty: "",
            price: "",
            mfgdate: "",
            cid: ""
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
                        name="pid"
                        placeholder="Enter Product ID"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.pid}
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
                        name="pname"
                        placeholder="Enter Product Name"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.pname}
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
                        name="qty"
                        placeholder="Enter Quantity"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.qty}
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
                        name="price"
                        placeholder="Enter Product Price"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.price}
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
                        name="mfgdate"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.mfgdate}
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
                        name="cid"
                        placeholder="Enter Product Category"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.cid}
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
