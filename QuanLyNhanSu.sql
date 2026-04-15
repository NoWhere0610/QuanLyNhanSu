CREATE DATABASE QuanLyNhanSu;
GO
USE QuanLyNhanSu;
GO



-- Bảng Phòng Ban
CREATE TABLE PhongBan
(
    PhongBanID INT PRIMARY KEY IDENTITY(1,1),
    TruongPhongID INT,
    TenPhongBan NVARCHAR(100) NOT NULL,
    MoTaPhongBan NVARCHAR(100),
);
GO

-- Bảng Nhân Viên
CREATE TABLE NhanVien
(
    NhanVienID INT PRIMARY KEY IDENTITY(1,1),
    TenNhanVien NVARCHAR(100) NOT NULL,
    SDT VARCHAR(15),
    Email NVARCHAR(100) UNIQUE NOT NULL,
    NgayTuyenVao DATE
);
GO

-- Bảng Users
CREATE TABLE Users
(
    UserID INT PRIMARY KEY IDENTITY(1,1),
    NhanVienID INT,
    TenTaiKhoan VARCHAR(50) UNIQUE NOT NULL,
    MatKhau VARCHAR(255) NOT NULL,
    ViTri VARCHAR(50)
        FOREIGN KEY (NhanVienID) REFERENCES NhanVien(NhanVienID)
);
GO

-- Bảng Phòng Ban - Nhân Viên (Liên kết nhân viên với phòng ban)
CREATE TABLE PhongBanNhanVien
(
    PBNhanVienID INT PRIMARY KEY IDENTITY(1,1),
    PhongBanID INT,
    NhanVienID INT,
    MoTa NVARCHAR(100),
    ViTri NVARCHAR(100),
    FOREIGN KEY (PhongBanID) REFERENCES PhongBan(PhongBanID),
    FOREIGN KEY (NhanVienID) REFERENCES NhanVien(NhanVienID)
);
GO

-- Bảng Trưởng Phòng
CREATE TABLE TruongPhong
(
    TruongPhongID INT PRIMARY KEY IDENTITY(1,1),
    NhanVienID INT UNIQUE,
    PhongBanID INT,
    FOREIGN KEY (NhanVienID) REFERENCES NhanVien(NhanVienID),
    FOREIGN KEY (PhongBanID) REFERENCES PhongBan(PhongBanID)
);
GO

-- Bảng Chấm Công
CREATE TABLE ChamCong
(
    ChamCongID INT PRIMARY KEY IDENTITY(1,1),
    NhanVienID INT,
    NgayLamViec DATE,
    TrangThai NVARCHAR(255),
    FOREIGN KEY (NhanVienID) REFERENCES NhanVien(NhanVienID)
);
GO

-- Bảng Nghỉ Phép
CREATE TABLE NghiPhep
(
    NghiPhepID INT PRIMARY KEY IDENTITY(1,1),
    NhanVienID INT,
    NgayBatDau DATE,
    NgayKetThuc DATE,
    LoaiNghiPhep NVARCHAR(50),
    LiDo NVARCHAR(100),
    TrangThai NVARCHAR(20) CHECK (TrangThai IN (N'Đã Duyệt', N'Chưa duyệt')),
    NgayNopDon DATE,
    NguoiChapThuan NVARCHAR(50),
    NgayChapThuan DATE,
    FOREIGN KEY (NhanVienID) REFERENCES NhanVien(NhanVienID),
);
GO

-- Bảng Đánh Giá
CREATE TABLE DanhGia
(
    DanhGiaID INT PRIMARY KEY IDENTITY(1,1),
    NhanVienID INT,
    TruongPhongID INT,
    NgayDanhGia DATE,
    DanhGia NVARCHAR(100),
    BinhLuan NVARCHAR(100),
    FOREIGN KEY (NhanVienID) REFERENCES NhanVien(NhanVienID),
    FOREIGN KEY (TruongPhongID) REFERENCES TruongPhong(TruongPhongID)
);
GO

-- Bảng Lương
CREATE TABLE Luong
(
    LuongID INT PRIMARY KEY IDENTITY(1,1),
    NhanVienID INT,
    LuongTheoThang DECIMAL(10,2),
    LuongThuong DECIMAL(10,2),
    LuongCoSo DECIMAL(10,2),
    ThuongSanPham DECIMAL(10,2),
    LuongTong DECIMAL(10,2),
    TrangThai NVARCHAR(20) CHECK (TrangThai IN (N'Đã Trả', N'Chưa Trả')),
    FOREIGN KEY (NhanVienID) REFERENCES NhanVien(NhanVienID)
);
GO

CREATE TABLE PhanCongCongViec
(
    PhanCongID INT IDENTITY(1,1) PRIMARY KEY,
    NhanVienID INT NOT NULL,
    MoTaCongViec NVARCHAR(255) NOT NULL,
    NgayBatDau DATE NOT NULL,
    NgayKetThuc DATE,
    TrangThai NVARCHAR(20) CHECK (TrangThai IN (N'Chưa bắt đầu', N'Đang thực hiện', N'Hoàn thành', N'Tạm dừng')),
    GhiChu NVARCHAR(255),
    FOREIGN KEY (NhanVienID) REFERENCES NhanVien(NhanVienID) ON DELETE CASCADE
);
GO


-- Thêm phòng ban
INSERT INTO PhongBan
    (TruongPhongID, TenPhongBan, MoTaPhongBan)
VALUES
    (1, N'Quản lý chung', N'Phụ trách điều hành toàn bộ xưởng'),
    (2, N'Kỹ thuật', N'Lắp đặt, sửa chữa máy thêu vi tính'),
    (3, N'Sản xuất', N'Thêu, vận hành máy thêu'),
    (4, N'Kế toán', N'Tính toán lương, chi phí xưởng'),
    (5, N'Kiểm định chất lượng', N'Kiểm tra chất lượng sản phẩm thêu');

-- Thêm nhân viên
INSERT INTO NhanVien
    (TenNhanVien, SDT, Email, NgayTuyenVao)
VALUES
    (N'Nguyễn Hoàng', '0901234567', 'nguyenhoang@example.com', '2022-01-10'),
    (N'Phạm Văn Bảo', '0912345678', 'phamvanbao@example.com', '2021-06-15'),
    (N'Lê Thành Phong', '0923456789', 'lethanhphong@example.com', '2020-09-20'),
    (N'Nguyễn Thúy Dương', '0934567890', 'nguyenthuyduong@example.com', '2019-11-05'),
    (N'Trần Minh Tâm', '0945678901', 'tranminhtam@example.com', '2023-03-12');

-- Gán nhân viên vào phòng ban
INSERT INTO PhongBanNhanVien
    (PhongBanID, NhanVienID, MoTa, ViTri)
VALUES
    (1, 1, N'Trưởng xưởng', N'Quản lý'),
    (2, 2, N'Kỹ thuật viên', N'Bảo trì máy móc'),
    (3, 3, N'Công nhân thêu', N'Thợ thêu vi tính'),
    (4, 4, N'Nhân viên kế toán', N'Kế toán'),
    (5, 5, N'Nhân viên QC', N'Kiểm tra chất lượng');

-- Bổ nhiệm trưởng phòng
INSERT INTO TruongPhong
    (NhanVienID, PhongBanID)
VALUES
    (1, 1),
    (2, 2),
    (3, 3),
    (4, 4),
    (5, 5);

-- Nghỉ phép
INSERT INTO NghiPhep
    (NhanVienID, NgayBatDau, NgayKetThuc, LoaiNghiPhep, LiDo, TrangThai, NgayNopDon, NguoiChapThuan, NgayChapThuan)
VALUES
    (1, '2025-03-10', '2025-03-12', N'Nghỉ phép năm', N'Về quê', N'Đã Duyệt', '2025-03-01', N'Ban Giám Đốc', '2025-03-05'),
    (2, '2025-03-20', '2025-03-21', N'Nghỉ ốm', N'Cảm sốt', N'Chưa duyệt', '2025-03-18', N'Trưởng phòng Kỹ thuật', NULL),
    (3, '2025-03-25', '2025-03-27', N'Nghỉ việc riêng', N'Công việc cá nhân', N'Đã Duyệt', '2025-03-15', N'Trưởng xưởng', '2025-03-18'),
    (4, '2025-03-05', '2025-03-06', N'Nghỉ ốm', N'Bệnh nhẹ', N'Đã Duyệt', '2025-02-28', N'Trưởng phòng Kế toán', '2025-03-02'),
    (5, '2025-03-17', '2025-03-19', N'Nghỉ phép năm', N'Du lịch gia đình', N'Chưa duyệt', '2025-03-10', N'Trưởng phòng QC', NULL);

-- Đánh giá nhân viên
INSERT INTO DanhGia
    (NhanVienID, TruongPhongID, NgayDanhGia, DanhGia, BinhLuan)
VALUES
    (2, 1, '2025-03-01', N'Tốt', N'Có tiến bộ trong công việc'),
    (3, 1, '2025-03-01', N'Trung bình', N'Cần cải thiện tốc độ làm việc'),
    (4, 1, '2025-03-01', N'Xuất sắc', N'Hoàn thành công việc đúng tiến độ'),
    (5, 1, '2025-03-01', N'Khá', N'Làm việc có trách nhiệm'),
    (1, 1, '2025-03-01', N'Xuất sắc', N'Quản lý tốt đội nhóm');

-- Lương nhân viên
INSERT INTO Luong
    (NhanVienID, LuongTheoThang, LuongThuong, LuongCoSo, ThuongSanPham, LuongTong, TrangThai)
VALUES
    (1, 12000000, 2000000, 10000000, 0, 14000000, N'Đã Trả'),
    (2, 10000000, 1000000, 9000000, 500000, 11500000, N'Chưa Trả'),
    (3, 9000000, 500000, 8500000, 300000, 9800000, N'Đã Trả'),
    (4, 11000000, 1500000, 9500000, 0, 12500000, N'Chưa Trả'),
    (5, 9500000, 800000, 8700000, 200000, 10500000, N'Đã Trả');

-- Phân công công việc
INSERT INTO PhanCongCongViec
    (NhanVienID, MoTaCongViec, NgayBatDau, NgayKetThuc, TrangThai, GhiChu)
VALUES
    (2, N'Bảo trì máy thêu vi tính', '2025-03-10', '2025-03-15', N'Đang thực hiện', N'Cần kiểm tra lỗi phần mềm'),
    (3, N'Vận hành máy thêu', '2025-03-12', NULL, N'Hoàn thành', N'Đã hoàn thành mẫu thêu 100 áo'),
    (4, N'Tính toán lương tháng', '2025-03-01', '2025-03-05', N'Hoàn thành', N'Lương tháng 3 đã tính xong'),
    (5, N'Kiểm tra chất lượng sản phẩm', '2025-03-15', '2025-03-20', N'Đang thực hiện', N'Xác nhận mẫu thêu đạt chuẩn'),
    (1, N'Giám sát hoạt động xưởng', '2025-03-01', NULL, N'Chưa bắt đầu', N'Đang lên kế hoạch kiểm tra');

INSERT INTO Users
VALUES(1, 'truongPhong', 12345, 'Truong Phong'),
    (2, 'keToan', 12345, 'Ke Toan'),
    (3, 'quanLy', 12345, 'Quan Ly')

SELECT *
FROM Users

INSERT INTO NhanVien
    (TenNhanVien, SDT, Email, NgayTuyenVao)
VALUES
    (N'1', '0901234567', '1@example.com', '2022-01-10'),
    (N'2', '0912345678', '2@example.com', '2021-06-15'),
    (N'3', '0923456789', '3@example.com', '2020-09-20'),
    (N'4', '0934567890', '4@example.com', '2019-11-05'),
    (N'5', '0945678901', '5@example.com', '2023-03-12');
GO

INSERT INTO PhongBanNhanVien
    (PhongBanID, NhanVienID, MoTa, ViTri)
VALUES
    (1, 7, N'test1', N'A'),
    (1, 8, N'test2', N'B'),
    (1, 9, N'test3', N'C'),
    (1, 10, N'test4', N'D'),
    (1, 11, N'test5', N'E');

SELECT *
FROM PhongBanNhanVien

SELECT *
FROM PhongBan

SELECT *
FROM NhanVien a
    INNER JOIN TruongPhong b ON a.NhanVienID = b.NhanVienID
    INNER JOIN PhongBan c on b.TruongPhongID = c.TruongPhongID
    INNER JOIN PhongBanNhanVien d on c.PhongBanID = d.PhongBanID
WHERE d.PhongBanID = 1

SELECT nv.*
FROM NhanVien nv
INNER JOIN PhongBanNhanVien pbnv ON nv.NhanVienID = pbnv.NhanVienID
INNER JOIN PhongBan pb ON pbnv.PhongBanID = pb.PhongBanID
INNER JOIN TruongPhong tp ON pb.PhongBanID = tp.PhongBanID
WHERE tp.NhanVienID = ?;

SELECT * FROM ChamCong

-- ALTER DATABASE QuanLyNhanSu SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
-- GO
-- DROP DATABASE QuanLyNhanSu;
-- GO