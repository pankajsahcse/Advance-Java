<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add New Product</title>
</head>
<body>

    <h1>Add New Product</h1>

    <form action="addProduct" method="post">

        <table border="2" cellpadding="10">

            <tr>
                <td>Product Name</td>
                <td>
                    <input type="text" name="pname" required>
                </td>
            </tr>

            <tr>
                <td>Product Quantity</td>
                <td>
                    <input type="number" name="qty" min="0" required>
                </td>
            </tr>

            <tr>
                <td>Product Price</td>
                <td>
                    <input type="number" name="price" 
                           min="0" step="0.01" required>
                </td>
            </tr>

            <tr>
                <td>Manufacturing Date</td>
                <td>
                    <input type="date" name="mfgdate" required>
                </td>
            </tr>

            <tr>
                <td colspan="2" align="center">
                    <input type="submit" value="Add Product">
                    <input type="reset" value="Reset">
                </td>
            </tr>

        </table>

    </form>

    <br>

    <a href="showProduct"><button type="button">Back to Products</button></a>

</body>
</html>