<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Foydalanuvchilar Ro'yxati</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body class="bg-light">

<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
    <div class="container">
        <a class="navbar-brand" href="#">Admin Panel</a>
        <div class="collapse navbar-collapse">
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                <li class="nav-item"><a class="nav-link" href="/food">Foods</a></li>
                <li class="nav-item"><a class="nav-link" href="/order">Orders</a></li>
                <li class="nav-item"><a class="nav-link active" href="/user">Users</a></li>
            </ul>
            <form action="/logout" method="post" class="d-flex m-0">
                <button class="btn btn-outline-danger btn-sm" type="submit">
                    <i class="fa-solid fa-right-from-bracket"></i> Chiqish
                </button>
            </form>
        </div>
    </div>
</nav>

<div class="container">
    <div class="card shadow">
        <div class="card-header bg-white py-3 d-flex justify-content-between align-items-center">
            <h5 class="m-0 font-weight-bold text-primary">Foydalanuvchilar</h5>
            <a href="/user/create" class="btn btn-success">
                <i class="fa-solid fa-plus"></i> Yangi qo'shish
            </a>
        </div>

        <div class="card-body">
            <div class="row mb-3">
                <div class="col-md-4 ms-auto">
                    <div class="input-group">
                        <input type="text" id="searchInput" class="form-control" placeholder="Qidirish...">
                        <span class="input-group-text"><i class="fa-solid fa-magnifying-glass"></i></span>
                    </div>
                </div>
            </div>

            <div class="table-responsive">
                <table class="table table-hover table-bordered">
                    <thead class="table-light">
                    <tr>
                        <th>ID</th>
                        <th>To'liq ism</th>
                        <th>Username</th>
                        <th class="text-center">Amallar</th>
                    </tr>
                    </thead>
                    <tbody id="userTable">
                    <c:forEach items="${users}" var="user">
                        <tr>
                            <td>${user.id}</td>
                            <td>${user.fullName}</td>
                            <td>${user.username}</td>
                            <td class="text-center">
                                <a href="/user/detail?id=${user.id}" class="btn btn-info btn-sm text-white">
                                    <i class="fa-solid fa-eye"></i>
                                </a>

                                <a href="/user/update?id=${user.id}" class="btn btn-warning btn-sm text-white">
                                    <i class="fa-solid fa-pen"></i>
                                </a>

                                <form action="/user/delete" method="post" class="d-inline"
                                      onsubmit="return confirm('Haqiqatan ham ochiqmoqchimisiz?')">
                                    <input type="hidden" name="id" value="${user.id}">
                                    <button type="submit" class="btn btn-danger btn-sm">
                                        <i class="fa-solid fa-trash"></i>
                                    </button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<script>
    document.getElementById('searchInput').addEventListener('keyup', function() {
        let value = this.value.toLowerCase();
        let rows = document.querySelectorAll('#userTable tr');

        rows.forEach(row => {
            row.style.display = row.innerText.toLowerCase().includes(value) ? '' : 'none';
        });
    });
</script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.min.js" integrity="sha384-G/EV+4j2dNv+tEPo3++6LCgdCROaejBqfUeNjuKAiuXbjrxilcCdDz6ZAVfHWe1Y" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>