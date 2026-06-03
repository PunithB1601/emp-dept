<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>DCL Employee Login</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>

<body class="bg-gray-100 min-h-screen flex items-center justify-center p-4">

    <div class="bg-white rounded-lg shadow-md w-full max-w-md p-6">
       
        <h2 class="text-2xl font-bold text-gray-800 text-center mb-6">DCL Employee Login</h2>
        
        <%String success=(String)request.getAttribute("success"); %>
        <%if(success!=null){%>
        <h6 align="center" style="color:green;"><%=success%></h6>
        <%}%>
        
         <%String error=(String)request.getAttribute("error"); %>
        <%if(error!=null){%>
        <h6 align="center" style="color:red;"><%=error%></h6>
        <%}%>
        
        <form action="login" method="POST">
            
            <div class="mb-4">
                <label class="block text-gray-700 font-medium mb-2">Mail Id</label>
                <input type="email" name="mail" required
                       class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:border-blue-500">
            </div>
            
            <div class="mb-4">
                <label class="block text-gray-700 font-medium mb-2">Password</label>
                <input type="password" name="password" required
                       class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:border-blue-500">
            </div>

            <div class="flex gap-3">
                <button type="submit"
                        class="flex-1 bg-orange-600 text-white py-2 rounded-md hover:bg-blue-700 transition">
                    Login
                </button>
                <a href="forgot.jsp" class="text-orange-500 underline hover:text-orange-700">
	Forgot Password?
</a>
            </div>
        </form>
    </div>

</body>
</html>