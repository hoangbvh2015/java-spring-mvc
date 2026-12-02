<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@taglib
prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> <%@ taglib prefix="form"
uri="http://www.springframework.org/tags/form"%>
<html>
  <head>
    <title>Creat User</title>
    <!-- Latest compiled and minified CSS -->
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
      rel="stylesheet"
    />

    <!-- Latest compiled JavaScript -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
  </head>

  <body>
    <div class="row mt-4">
      <div class="col-6 mx-auto">
        <h4>Create User</h4>
        <form:form method="post" action="/admin/user/create" modelAttribute="newUser">
          <div class="mb-3">
            <label class="form-label">Email address</label>
            <form:input type="email" class="form-control" path="email" />
            <div class="form-text">
              We'll never share your email with anyone else.
            </div>
          </div>
          <div class="mb-3">
            <label class="form-label">Password</label>
            <form:input type="password" class="form-control" path="password" />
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

          <button type="submit" class="btn btn-primary">Submit</button>
        </form:form>
      </div>
    </div>
  </body>
</html>
