<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
            <!DOCTYPE html>
            <html lang="en">

            <head>

                <meta charset="utf-8" />
                <meta http-equiv="X-UA-Compatible" content="IE=edge" />
                <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
                <meta name="description" content="Sowhat - Dự án laptopshop" />
                <meta name="author" content="Sowhat" />
                <title>Product - Upsert</title>
                <link href="/css/styles.css" rel="stylesheet" />
                <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>

                <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>

                <script>
                    $(document).ready(() => {
                        const prodImg = $("#prodImg");
                        console.log('====================================');
                        console.log(prodImg);
                        console.log('====================================');
                        prodImg.change(function (e) {
                            const imgURL = URL.createObjectURL(e.target.files[0]);
                            $("#prodImgPrevoew").attr("src", imgURL);
                            $("#prodImgPrevoew").css({ "display": "block" });
                        });
                    });
                </script>
            </head>

            <body class="sb-nav-fixed">
                <jsp:include page="../layout/header.jsp" />
                <div id="layoutSidenav">
                    <div id="layoutSidenav_nav">
                        <jsp:include page="../layout/sidebar.jsp" />
                    </div>
                    <div id="layoutSidenav_content">
                        <main>
                            <div class="row mt-4">
                                <div class="col-8 mx-auto">
                                    <h4>${title}</h4>
                                    <form:form method="post" enctype="multipart/form-data"
                                        action="/admin/product/create" modelAttribute="product">
                                        <div class="row">

                                            <div class="col-12 mb-3" style="display: none;">
                                                <form:input class="form-control" path="id" />
                                            </div>

                                            <div class="col-6 mb-3">
                                                <label class="form-label">Name</label>
                                                <form:input type="text" class="form-control" path="name" />
                                            </div>
                                            <div class="col-6 mb-3">
                                                <label class="form-label">Price</label>
                                                <form:input type="number" class="form-control" path="price" />
                                            </div>
                                            <div class="col-12 mb-3">
                                                <label class="form-label">Detail description</label>
                                                <form:textarea class="form-control" path="detailDesc" rows="2" />
                                            </div>
                                            <div class="col-6 mb-3">
                                                <label class="form-label">Short description</label>
                                                <form:input type="text" class="form-control" path="shortDesc" />
                                            </div>

                                            <div class="col-6 mb-3">
                                                <label class="form-label">Quantity</label>
                                                <form:input type="text" class="form-control" path="quantity" />
                                            </div>

                                            <div class="col-6 mb-3">
                                                <label class="form-label">Factory</label>
                                                <form:select class="form-select" path="factory" aria-label="Default select example">
                                                    <form:option value="LENOVO">Lenovo</form:option>
                                                    <form:option value="DELL">Dell</form:option>
                                                    <form:option value="ACER">Acer</form:option>
                                                    <form:option value="MACBOOK">Macbook</form:option>
                                                </form:select>
                                            </div>
                                            <div class="col-6 mb-3">
                                                <label class="form-label">Target</label>
                                                <form:select class="form-select" path="target" aria-label="Default select example">
                                                    <form:option value="VAN_PHONG">Văn phòng</form:option>
                                                    <form:option value="GAMING">Gaming</form:option>
                                                    <form:option value="THIET_KE_DO_HOA">Thiết kế đồ họa</form:option>
                                                </form:select>
                                            </div>

                                            <div class="col-12 mb-3">
                                                <label class="form-label">Image</label>
                                                <input class="form-control" type="file" id="prodImg" name="prodImg">
                                            </div>
                                            <div class="mb-3 row col-5">
                                                <img id="prodImgPreview" src="/images/products/${product.image}">
                                            </div>

                                            <button type="submit" class="btn btn-primary">Submit</button>
                                        </div>

                                    </form:form>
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