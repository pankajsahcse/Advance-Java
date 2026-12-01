<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>



<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Product</title>
</head>
<body>

    <h1>Edit Product</h1>

    <form action="updateProduct" method="post">

        <table border="2" cellpadding="10">

            <tr>
                <td>Product ID</td>
                <td>
                    <input type="number" name="pid"
                           value="${prod.pid}" readonly>
                </td>
            </tr>

            <tr>
                <td>Product Name</td>
                <td>
                    <input type="text" name="pname"
                           value="${prod.pname}" required>
                </td>
            </tr>

            <tr>
                <td>Product Quantity</td>
                <td>
                    <input type="number" name="qty"
                           value="${prod.qty}" min="0" required>
                </td>
            </tr>

            <tr>
                <td>Product Price</td>
                <td>
                    <input type="number" name="price"
                           value="${prod.price}" min="0"
                           step="0.01" required>
                </td>
            </tr>

            <tr>
                <td>Manufacturing Date</td>
                <td>
                    <input type="date" name="mfgdate"
                           value="${prod.mfgdate}" required>
                </td>
            </tr>

            <tr>
                <td colspan="2" align="center">
                    <input type="submit" value="Update Product">
                    <input type="reset" value="Reset">
                </td>
            </tr>

        </table>

    </form>

    <br>

    <a href="showProduct">Back to Products</a>

</body>
</html>