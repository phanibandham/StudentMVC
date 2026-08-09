<%@ page import="java.util.ArrayList" %>
<%@ page import="com.student.model.Student" %>

<!DOCTYPE html>

<html>

<head>
    <title>Students</title>
</head>

<body>

<h1>All Students</h1>

<table border="1">

    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>City</th>
    </tr>

<%

ArrayList<Student> students =
    (ArrayList<Student>) request.getAttribute("students");

for(Student student : students) {

%>

    <tr>

        <td>
            <%= student.getId() %>
        </td>

        <td>
            <%= student.getName() %>
        </td>

        <td>
            <%= student.getEmail() %>
        </td>

        <td>
            <%= student.getCity() %>
        </td>

    </tr>

<%
}
%>

</table>

<br>

<a href="index.jsp">
    Back to Home
</a>

</body>

</html>