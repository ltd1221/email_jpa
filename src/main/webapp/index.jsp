<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Email List</title>
    </head>
    <body>
        <h1>Join Our Email List</h1>

        <p>Please enter your information below:</p>

        <form action="emailList" method="post">
            <input type="hidden" name="action" value="add">

            <label>Email:</label><br>
            <input type="email" name="email" required><br><br>

            <label>First Name:</label><br>
            <input type="text" name="firstName" required><br><br>

            <label>Last Name:</label><br>
            <input type="text" name="lastName" required><br><br>

            <input type="submit" value="Join Now">
        </form>

    </body>
</html>
