<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Employee Signup</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>

<body class="bg-gray-100 min-h-screen flex items-center justify-center p-4">

    <div class="bg-white rounded-lg shadow-md w-full max-w-md p-6">
       
        <h2 class="text-2xl font-bold text-gray-800 text-center mb-6">Add Employee</h2>
        
        <%String successMessage=(String)request.getAttribute("success");%>
        <%if(successMessage!=null){%>
        <%=successMessage%>
        <%}%>
        
        <%String error=(String)request.getAttribute("error"); %>
        <%if(error!=null){%>
        <h6 align="center" style="color:red;"><%=error%></h6>
        <%}%>
        
        <form action="register" method="POST">
            
            <div class="mb-4">
                <label class="block text-gray-700 font-medium mb-2">Name</label>
                <input type="text" name="name" required
                       class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:border-blue-500">
            </div>
            

            <div class="mb-4">
                <label class="block text-gray-700 font-medium mb-2">Job</label>
                <select name="job" required
                        class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:border-blue-500">
                    <option>Select Job</option>
                    <option value="Developer">Developer</option>
                    <option value="Tester">Tester</option>
                    <option value="HR">HR</option>
                    <option value="Salesman">Salesman</option>
                </select>
            </div>
            

            <div class="mb-4">
                <label class="block text-gray-700 font-medium mb-2">Salary</label>
                <input type="number" name="sal" required class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:border-blue-500">
            </div>
            

            <div class="mb-4">
                <label class="block text-gray-700 font-medium mb-2">Dept</label>
                <select name="dno" required
                        class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:border-blue-500">
                    <option>Select Dept</option>
                    <option value="10">HR</option>
                    <option value="20">IT</option>
                    <option value="30">Sales</option>
                </select>
            </div>
            

            <div class="mb-4">
                <label class="block text-gray-700 font-medium mb-2">Mail Id</label>
                <input type="email" name="mail" required
                       class="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:border-blue-500">
            </div>

            <div class="flex gap-3">
                <button type="submit"
                        class="flex-1 bg-orange-600 text-white py-2 rounded-md hover:bg-blue-700 transition">
                    Add Employee
                </button>
                <a href="#"
                   class="flex-1 bg-gray-300 text-gray-700 py-2 rounded-md text-center hover:bg-gray-400 transition">
                    Back
                </a>
            </div>
        </form>
    </div>

</body>
</html>