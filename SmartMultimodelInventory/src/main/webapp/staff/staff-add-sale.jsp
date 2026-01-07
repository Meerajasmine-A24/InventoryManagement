<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Add Sale</title>

<style>
body { font-family: Arial; background:#f5f5f5; margin:0; padding:0; }
.container { width:90%; margin:30px auto; background:#fff; padding:25px; border-radius:10px; }
label { display:block; margin-top:10px; }
input { padding:8px; width:250px; margin-top:5px; }
.btn { background:#007bff; color:white; padding:10px 18px; border-radius:6px; border:0; margin-top:15px; cursor:pointer; }
</style>

</head>
<body>
<div class="container">

<h2>Add Sale</h2>

<form action="<%= request.getContextPath() %>/AddSale" method="post">
    <label>Product ID</label>
    <input type="number" name="product_id" required>

    <label>Quantity</label>
    <input type="number" name="quantity" min="1" required>

    <button class="btn">Submit</button>
</form>

</div>
</body>
</html>
