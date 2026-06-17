<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Page</title>
<style type="text/css">
h1{
text-align:center;
color:blue;
}
table,table td{
border:2px solid coral;
border-collapse: collapse;
font-size: 22px;
background-color: wheat;
margin: auto;
color:blue;
}
table,table td {
padding:10px;
}
input{
font-size: 22px;
color:blue;
}
</style>
</head>
<body>
<h1>Update Product</h1>
<form action="update" method="post">
<table>
<tr>
<td> <label for="productId">Product Id</label>
<td> <input type="number" required="required" id="productId" name="productId" value="${product.productId}" readonly></td>
</tr>
<tr>
<td> <label for="productName">Product Name</label>
<td> <input type="text" required="required" id="productName" name="productName" value="${product.productName}"></td>
</tr>
<tr>
<td> <label for="price"> Price</label>
<td> <input type="number" required="required" id="price" name="price" value="${product.price}"></td>
</tr>
<tr>
<td> <input type="submit" value="Update"></td>
</tr>
</table>
</form>
<h1> <a href="products">Go to Product Page</a></h1>
<h2 style="color:green;">${msg1}</h2>
<h2 style="color:Red;">${msg2}</h2>
</body>
</html>