
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Product</title>
</head>
<body>

    <form action="/product/updateProduct" method="post">

        Product Id :
        <input type="text" name="pid" id="pid"
            value="${prod.pid}" readonly>
        <br>

        Product Name :
        <input type="text" name="pname" id="pname"
            value="${prod.pname}">
        <br>

        Product Qty :
        <input type="text" name="qty" id="qty"
            value="${prod.qty}">
        <br>

        Product Price :
        <input type="text" name="price" id="price"
            value="${prod.price}">
        <br>

        Product Expdate :
        <input type="date" name="mfgdate" id="mfgdate"
            value="${prod.mfgdate}" readonly>
        <br>


        <button type="submit" name="btn" id="update"
            value="update">
            Update Product
        </button>

    </form>

</body>
</html>
