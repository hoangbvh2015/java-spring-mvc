<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
            <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
                <html>

                <head>
                    <title>Users</title>
                    <!-- Latest compiled and minified CSS -->
                    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
                        rel="stylesheet" />
                    <link href="/css/style.css" rel="stylesheet">
                </head>

                <body>
                    <div class="row col-md-9 mx-auto mt-4">
                        <div class="d-flex justify-content-between align-items-center mb-3">
                            <h4>Danh sách người dùng</h4>
                            <a href="/admin/create" class="btn btn-primary btn-sm">Add User</a>
                        </div>

                        <table class="table table-striped">
                        <thead>
                            <tr>
                                <th scope="col">#</th>
                                <th scope="col">Name</th>
                                <th scope="col">Email</th>
                                <th scope="col">Phone</th>
                                <th scope="col">Hành động</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${users}" var="user">
                                <tr>
                                    <th scope="row">${user.id}</th>
                                    <td>${user.fullName}</td>
                                    <td>${user.email}</td>
                                    <td>${user.phone}</td>
                                    <td>
                                        <a href="/admin/user/${user.id}" class="btn btn-info btn-sm">Xem chi tiết</a>
                                        <a href="/admin/user/${user.id}/edit" class="btn btn-warning btn-sm">Sửa</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                    </div>
                </body>

                </html>