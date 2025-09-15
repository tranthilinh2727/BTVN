<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Thêm mới sản phẩm</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-5">
    <h3 class="text-center text-success mb-4">  Thêm mới sản phẩm</h3>

    <form action="add-project" method="post">
        <!-- Tên sản phẩm -->
        <div class="mb-3">
            <label for="name" class="form-label">Tên sản phẩm</label>
            <input type="text" class="form-control" id="name" name="name" required>
        </div>

        <!-- Mô tả -->
        <div class="mb-3">
            <label for="description" class="form-label">Mô tả</label>
            <textarea class="form-control" id="description" name="description" rows="3" required></textarea>
        </div>

        <!-- URL hình ảnh -->
        <div class="mb-3">
            <label for="imageUrl" class="form-label">URL hình ảnh</label>
            <input type="url" class="form-control" id="imageUrl" name="imageUrl" placeholder="https://..." required>
        </div>

        <!-- Nút submit -->
        <div class="text-end">
            <button type="submit" class="btn btn-primary">Lưu sản phẩm</button>
            <a href="project" class="btn btn-secondary">Quay lại</a>
        </div>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>