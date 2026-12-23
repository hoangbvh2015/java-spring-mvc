<%@ page contentType="text/html;charset=UTF-8" language="java" %>


    <!DOCTYPE html>
    <html lang="en">

    <head>

        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="Sowhat - Dự án laptopshop" />
        <meta name="author" content="Sowhat" />
        <title>Product - Detail</title>
        <link href="/css/styles.css" rel="stylesheet" />
        <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>
    </head>

    <body class="sb-nav-fixed">
        <jsp:include page="../layout/header.jsp" />
        <div id="layoutSidenav">
            <div id="layoutSidenav_nav">
                <jsp:include page="../layout/sidebar.jsp" />
            </div>
            <div id="layoutSidenav_content">
                <main>
                    <div class="row col-9 mx-auto mt-5">
                        <h2>Chi tiết sản phẩm</h2>
                        <p><strong>ID:</strong> ${product.id}</p>
                        <p><strong>Tên sản phẩm:</strong> ${product.name}</p>
                        <p><strong>Giá:</strong> ${product.price}</p>
                        <p><strong>Số lượng:</strong> ${product.quantity}</p>
                        <div class="mb-3 row col-4">
                            <img id="prodImgPreview" src="/images/products/${product.image}">
                        </div>
                        <div class="mt3">
                            <a href="/admin/products" class="btn btn-primary btn-sm">Quay lại danh sách</a>
                            <a href="/admin/product/${product.id}/edit" class="btn btn-warning btn-sm">Sửa</a>
                        </div>

                    </div>
                </main>
                <jsp:include page="../layout/footer.jsp" />
            </div>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"
            crossorigin="anonymous"></script>
        <script src="/js/scripts.js"></script>
    </body>

    </html>