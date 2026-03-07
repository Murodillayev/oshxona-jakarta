<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="uz">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Foydalanuvchini tahrirlash</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body class="bg-light-subtle">

<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm mb-5">
    <div class="container">
        <a class="navbar-brand fw-bold" href="/user">Admin Panel</a>
        <div class="collapse navbar-collapse">
            <ul class="navbar-nav me-auto">
                <li class="nav-item"><a class="nav-link" href="/food">Foods</a></li>
                <li class="nav-item"><a class="nav-link" href="/order">Orders</a></li>
                <li class="nav-item"><a class="nav-link active" href="/user">Users</a></li>
            </ul>
        </div>
    </div>
</nav>

<div class="container">
    <div class="row justify-content-center">
        <div class="col-lg-5 col-md-8">
            <div class="card shadow border-0 overflow-hidden">
                <div class="card-header bg-warning py-3 text-center border-0">
                    <h5 class="mb-0 fw-bold text-dark text-uppercase italic">
                        <i class="fa-solid fa-user-gear me-2"></i>Tahrirlash
                    </h5>
                </div>
                <div class="card-body p-4 p-md-5">

                    <c:if test="${errors != null && not empty errors}">
                        <div class="alert alert-danger alert-dismissible fade show d-flex align-items-center mb-4" role="alert">
                            <i class="fa-solid fa-triangle-exclamation me-3"></i>
                            <ul class="mb-0 small ps-2">
                                <c:forEach items="${errors}" var="error">
                                    <li>${error}</li>
                                </c:forEach>
                            </ul>
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>

                    <form action="/user/update" method="post">
                        <input type="hidden" name="id" value="${param.id}">

                        <div class="mb-3">
                            <label class="form-label small fw-bold text-muted">TO'LIQ ISM</label>
                            <div class="input-group border rounded-3 overflow-hidden shadow-sm">
                                <span class="input-group-text border-0 bg-white"><i class="fa-solid fa-signature"></i></span>
                                <input type="text" class="form-control border-0 py-2" name="fullName"
                                       value="${user.fullName}" placeholder="Ism Familiya" required>
                            </div>
                        </div>

                        <div class="mb-4">
                            <label class="form-label small fw-bold text-muted">LOGIN (USERNAME)</label>
                            <div class="input-group border rounded-3 overflow-hidden shadow-sm">
                                <span class="input-group-text border-0 bg-white"><i class="fa-solid fa-circle-user"></i></span>
                                <input type="text" class="form-control border-0 py-2" name="username"
                                       value="${user.username}" placeholder="username" required>
                            </div>
                        </div>

                        <div class="row g-2">
                            <div class="col-sm-6">
                                <a href="/user" class="btn btn-light border w-100 py-2">
                                    <i class="fa-solid fa-xmark me-1"></i> Bekor qilish
                                </a>
                            </div>
                            <div class="col-sm-6">
                                <button type="submit" class="btn btn-warning w-100 py-2 fw-bold shadow-sm">
                                    <i class="fa-solid fa-floppy-disk me-1"></i> Saqlash
                                </button>
                            </div>
                        </div>
                    </form>

                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>