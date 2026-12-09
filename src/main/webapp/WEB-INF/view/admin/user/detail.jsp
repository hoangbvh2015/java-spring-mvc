<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html>

    <head>
        <title>Chi tiết người dùng #${user.id}</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet" />
    </head>

    <body>
        <div class="row col-9 mx-auto mt-5">
            <h2>Chi tiết người dùng</h2>
            <p><strong>ID:</strong> ${user.id}</p>
            <p><strong>Họ tên:</strong> ${user.fullName}</p>
            <p><strong>Email:</strong> ${user.email}</p>
            <p><strong>Số điện thoại:</strong> ${user.phone}</p>
            <p><strong>Địa chỉ:</strong> ${user.address}</p>
            <div class="mt3">
                <a href="/admin/users" class="btn btn-primary btn-sm">Quay lại danh sách</a>
                <a href="/admin/user/${user.id}/edit" class="btn btn-warning btn-sm">Sửa</a>
            </div>

        </div>
    </body>

    </html>