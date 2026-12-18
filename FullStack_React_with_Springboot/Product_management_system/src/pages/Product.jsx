import React, { useEffect, useState } from 'react'
import ProductServices from '../services/ProductServices'
import { Link } from 'react-router-dom';

export default function Product() {


    // const [carr, setcarr] = useState([]);

    const [products, setProducts] = useState([]);
    const [selectedProduct, setSelectedProduct] = useState(null);

    // useEffect(() => {
    //     var newArr = ProductServices.getAllCourses();
    //     setcarr([...newArr]);
    // }, [])

    //  const fetchData = (()=>{
    //     // This will for static data which are in constructor
    //     //   var newArr = ProductServices.getAllCourses();
    //     //    setcarr([...newArr]);


    //     ProductServices.getAllProducts()
    //           .then((response) =>{
    //             setProducts(response.data);
    //             console.log(response.data);
    //           })
    //           .catch((error) =>{
    //             console.log("Error fetching products:", error);
    //           });
    //  });

    // Using Async and await 

    const fetchData = async () => {
        try {
            const response = await ProductServices.getAllProducts();

            setProducts(response.data);
            console.log(response.data);

        } catch (error) {
            console.log("Error fetching products:", error);
        }
    }

    useEffect(() => {
        fetchData();
    }, [])

    // Delete using Promise Object    
    const deleteProduct = (pid) => {
        ProductServices.removeProduct(pid)
            .then((response) => {
                fetchData();
            })
            .catch((error) => {
                console.log("Delete failed:", error);
            })
    }

    // Deleting Using Async Await

    //    const deleteProduct = async (pid) =>{
    //        try {

    //          await ProductServices.removeProduct(pid);
    //          fetchData();

    //        } catch (error) {
    //         console.log("Deleted Failed :", error);

    //        }
    //    }

    return (
        <div className="p-8">

            <h2 className="text-3xl font-bold text-center mb-6">
                Product Component
            </h2>

            <div className="overflow-x-auto">
                <table className="w-full border-collapse border border-gray-300 text-center">

                    <thead className="bg-blue-600 text-white">
                        <tr>
                            <th className="border border-gray-300 p-3">Product ID</th>
                            <th className="border border-gray-300 p-3">Product Name</th>
                            <th className="border border-gray-300 p-3">Product Quantity</th>
                            <th className="border border-gray-300 p-3">Product Price</th>
                            <th className="border border-gray-300 p-3">Manufacture Date</th>
                            <th className="border border-gray-300 p-3">Category Id</th>
                            <th className="border border-gray-300 p-3">Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        {products.map((product) => (
                            <tr key={product.pid} className="hover:bg-gray-100">

                                <td className="border border-gray-300 p-3">
                                    {product.pid}
                                </td>

                                <td className="border border-gray-300 p-3">
                                    {product.pname}
                                </td>

                                <td className="border border-gray-300 p-3">
                                    {product.qty}
                                </td>

                                <td className="border border-gray-300 p-3">
                                    {product.price}
                                </td>

                                <td className="border border-gray-300 p-3">
                                    {product.mfgdate}
                                </td>

                                <td className="border border-gray-300 p-3">
                                    {product.cid}
                                </td>

                                <td className="border border-gray-300 p-3">

                                    {/* Navigate to edit/id and passing our total data of course in courseData */}
                                    <Link to={`/edit/${product.pid}`} state={{ productData: product }}>
                                        <button className="bg-yellow-500 text-white px-4 py-2 rounded mr-2 hover:bg-yellow-600">
                                            Edit
                                        </button>
                                    </Link>




                                    <button className="bg-red-500 text-white px-4 py-2 rounded hover:bg-red-600"
                                        onClick={() => deleteProduct(product.pid)}>
                                        Delete
                                    </button>



                                    <button
                                        className="bg-blue-500 text-white px-4 py-2 rounded m-2 hover:bg-blue-600"
                                        onClick={() => setSelectedProduct(product)}
                                    >
                                        View
                                    </button>

                                </td>

                            </tr>
                        ))}
                    </tbody>

                </table>

                {selectedProduct && (
                    <div className="fixed inset-0 bg-black bg-opacity-50 flex justify-center items-center">

                        <div className="bg-white p-6 rounded-lg shadow-lg w-96">

                            <h2 className="text-2xl font-bold mb-4">
                                Product Details
                            </h2>

                            <p><b>ID:</b> {selectedProduct.pid}</p>
                            <p><b>Name:</b> {selectedProduct.pname}</p>
                            <p><b>Quantity :</b> {selectedProduct.qty} </p>
                            <p><b>Price:</b> {selectedProduct.price}</p>
                            <p><b>Manufacture Date</b> {selectedProduct.mfgdate} </p>

                            <button
                                className="bg-red-500 text-white px-4 py-2 rounded mt-5"
                                onClick={() => setSelectedProduct(null)}
                            >
                                Close
                            </button>

                        </div>
                    </div>
                )}

            </div>
        </div>
    );
}
