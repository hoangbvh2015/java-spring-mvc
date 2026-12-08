<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html>

    <head>
        <title>Chi tiết người dùng #${user.id}</title>
    </head>

    <body>
        <h2>Chi tiết người dùng</h2>
        <p><strong>ID:</strong> ${user.id}</p>
        <p><strong>Họ tên:</strong> ${user.fullName}</p>
        <p><strong>Email:</strong> ${user.email}</p>
        <p><strong>Số điện thoại:</strong> ${user.phone}</p>
        <p><strong>Địa chỉ:</strong> ${user.address}</p>
        <a href="/admin/users">Quay lại danh sách</a>
        <a href="/admin/user/${user.id}/edit" class="btn btn-warning btn-sm">Sửa</a>
    </body>

    </html>