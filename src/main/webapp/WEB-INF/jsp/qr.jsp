<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>QR Portal</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://code.jquery.com/jquery-3.7.0.min.js"></script>
</head>
<body class="bg-light p-5 text-center">
    <div class="card d-inline-block p-4 shadow">
        <h3>QR Portal</h3>
        <img src="${qrcode}" class="img-thumbnail my-3" />
        <br/>
        <a href="${cloudUrl}" class="btn btn-primary w-100">Go to Cloud</a>
    </div>
</body>
</html>
