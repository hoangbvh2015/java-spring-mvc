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
        <title>Dashboard - Admin</title>
        <link href="/css/styles.css" rel="stylesheet" />
        <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>

        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>

        <script>
          $(document).ready(() => {
            const avatarFile = $("#avatarFile");
            console.log('====================================');
            console.log(avatarFile);
            console.log('====================================');
            avatarFile.change(function (e) {
              const imgURL = URL.createObjectURL(e.target.files[0]);
              $("#avatarPreview").attr("src", imgURL);
              $("#avatarPreview").css({ "display": "block" });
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
                <div class="col-6 mx-auto">
                  <h4>${title}</h4>
                  <form:form method="post" enctype="multipart/form-data" action="/admin/user/create"
                    modelAttribute="user">

                    <div class="mb-3" style="display: none;">
                      <form:input class="form-control" path="id" />
                    </div>
                    <div class="mb-3">
                      <form:select class="form-select" path="role.name">
                        <form:option value="ADMIN">ADMIN</form:option>
                        <form:option value="USER">USER</form:option>
                      </form:select>
                    </div>
                    <div class="mb-3">

                      <c:set var="emailErrors">
                        <form:errors path="email" cssClass="invalid-feedback" />
                      </c:set>
                      <label class="form-label">Email address</label>
                      <form:input type="email" class="form-control ${not empty emailErrors ? 'is-invalid' : ''}"
                        path="email" />
                      ${emailErrors}

                    </div>
                    <div class="mb-3">
                      <c:set var="passwordErrors">
                        <form:errors path="password" cssClass="invalid-feedback" />
                      </c:set>
                      <label class="form-label">Password</label>
                      <form:input type="password" class="form-control ${not empty passwordErrors ? 'is-invalid' : ''}"
                        path="password" />
                      ${passwordErrors}

                    </div>

                    <div class="mb-3">
                      <label class="form-label">Phone number</label>
                      <form:input type="phone" class="form-control" path="phone" />
                    </div>
                    <div class="mb-3">
                      <label class="form-label">Full Name</label>
                      <form:input type="text" class="form-control" path="fullName" />
                    </div>

                    <div class="mb-3">
                      <label class="form-label">Address</label>
                      <form:input type="text" class="form-control" path="address" />
                    </div>

                    <div class="mb-3">
                      <label class="form-label">Avatar</label>
                      <input class="form-control" type="file" id="avatarFile" name="avatarFile">
                    </div>
                    <div class="mb-3 row col-4">
                      <img id="avatarPreview" src="/images/avatars/${user.avatar}">
                    </div>

                    <button type="submit" class="btn btn-primary">Submit</button>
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