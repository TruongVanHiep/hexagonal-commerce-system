<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f6f7fb;
            margin: 0;
            display: flex;
            align-items: center;
            justify-content: center;
            min-height: 100vh;
        }
        .card {
            background: white;
            padding: 32px;
            border-radius: 12px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.08);
            max-width: 560px;
            width: 100%;
            text-align: center;
        }
        h1 { color: #c0392b; margin-top: 0; }
        .status { font-size: 2rem; font-weight: bold; margin: 8px 0 16px; }
        .message { color: #555; margin-bottom: 24px; }
        a {
            display: inline-block;
            padding: 10px 16px;
            margin: 4px;
            border-radius: 6px;
            text-decoration: none;
            color: white;
            background: #007bff;
        }
        a.secondary { background: #6c757d; }
    </style>
</head>
<body>
    <div class="card">
        <h1>Oops! Something went wrong.</h1>
        <div class="status">HTTP ${status}</div>
        <div class="message">${message}</div>
        <div>
            <a href="/">Go Home</a>
            <a class="secondary" href="/login">Login</a>
        </div>
    </div>
</body>
</html>

