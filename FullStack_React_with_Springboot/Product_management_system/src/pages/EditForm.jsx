
import React, { useEffect, useState } from 'react';
import { useLocation, useNavigate } from 'react-router-dom';
import ProductServices from '../services/ProductServices';

export default function EditForm() {

    const navigate = useNavigate();
    const location = useLocation();

    const [formdetails, setFormDetails] = useState({
        pid: "",
        pname: "",
        qty: "",
        price: "",
        mfgdate: "",
        cid: ""
    });

    // Assign existing product data into form
    // useEffect(() => {
    //     if (location.state?.productData) {
    //         setFormDetails({ ...location.state.productData });
    //     }
    // }, [location.state]);

    useEffect(() => {
        if (location.state?.productData) {

            const product = location.state.productData;

            setFormDetails({
                pid: product.pid ?? "",
                pname: product.pname ?? "",
                qty: product.qty ?? "",
                price: product.price ?? "",
                mfgdate: product.mfgdate ?? "",
                cid: product.cid ?? ""
            });

        }
    }, [location.state]);

    const handleChange = (event) => {
        let { name, value } = event.target;

        setFormDetails({ ...formdetails, [name]: value });
    };

// Using Promise Object

    // Update Product
    // const updateProduct = (event) => {
    //     event.preventDefault();

    //     ProductServices.updateProduct(formdetails)
    //         .then((response) => {
    //             console.log("Product updated successfully");
    //             navigate("/product");
    //         })
    //         .catch((error) => {
    //             console.log("Error updating product:", error);
    //         });
    // };

// Using async await function

   const updateProduct = async (event) =>{
    event.preventDefault();

    try{

        const response = await ProductServices.updateProduct(formdetails);
        console.log("Product Update Successfully");
        navigate("/product");
        
    }catch(error){
        console.log("Error Updating product", error);
        
    }

   }

    // Reset Form
    const resetForm = () => {
        setFormDetails({ ...location.state.productData });
    };

    return (
        <div className="max-w-lg mx-auto mt-10 p-6 bg-white shadow-lg rounded-xl">

            <h2 className="text-2xl font-bold text-center mb-6">
                Edit Product
            </h2>

            <form className="space-y-4" onSubmit={updateProduct}>

                {/* Product ID */}
                <div>
                    <label className="block font-medium mb-1">
                        Product ID
                    </label>

                    <input
                        type="number"
                        name="pid"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.pid}
                        readOnly
                    />
                </div>

                {/* Product Name */}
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

                {/* Quantity */}
                <div>
                    <label className="block font-medium mb-1">
                        Quantity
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

                {/* Price */}
                <div>
                    <label className="block font-medium mb-1">
                        Product Price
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

                {/* Manufacture Date */}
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

                {/* Category ID */}
                <div>
                    <label className="block font-medium mb-1">
                        Category ID
                    </label>

                    <input
                        type="number"
                        name="cid"
                        placeholder="Enter Category ID"
                        className="w-full border border-gray-300 rounded-lg p-2"
                        required
                        value={formdetails.cid}
                        onChange={handleChange}
                    />
                </div>

                {/* Buttons */}
                <div className="flex gap-3">

                    <button
                        type="submit"
                        className="w-full bg-blue-600 hover:bg-blue-700 text-white py-2 rounded-lg"
                    >
                        Update Product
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
    );
}
