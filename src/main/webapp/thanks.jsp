<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Thank You</title>
    </head>
    <body>
        <h1>Thank you for joining our email list!</h1>

        <p>Here is the information you entered:</p>

        <ul>
            <li><strong>Email:</strong> ${user.email}</li>
            <li><strong>First name:</strong> ${user.firstName}</li>
            <li><strong>Last name:</strong> ${user.lastName}</li>
        </ul>

        <p><a href="index.jsp">Return to Home</a></p>
    </body>
</html>
