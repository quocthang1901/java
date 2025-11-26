/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baitaptuan8;

/**
 *
 * @author quoct
 */
import java.io.*;
import java.util.*;

class Person {
    protected String hoTen;
    protected String ngaySinh;
    protected String gioiTinh;

    public Person(String hoTen, String ngaySinh, String gioiTinh) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
    }

    public void hienThiThongTin() {
        System.out.println("Họ tên: " + hoTen + ", Ngày sinh: " + ngaySinh + ", Giới tính: " + gioiTinh);
    }
}

class NhanVien extends Person {
    private final String maNhanVien;
    private final double heSoLuong;
    private final double heSoChucNang;
    private final double luongCoBan;
    private final int thamNien;

    public NhanVien(String hoTen, String ngaySinh, String gioiTinh,
                    String maNhanVien, double heSoLuong, double heSoChucNang,
                    double luongCoBan, int thamNien) {
        super(hoTen, ngaySinh, gioiTinh);
        this.maNhanVien = maNhanVien;
        this.heSoLuong = heSoLuong;
        this.heSoChucNang = heSoChucNang;
        this.luongCoBan = luongCoBan;
        this.thamNien = thamNien;
    }

    public double tinhLuongThucLinh() {
        return luongCoBan * heSoLuong * (1 + thamNien / 100.0);
    }

    public void hienThiThongTinDayDu() {
        super.hienThiThongTin();
        System.out.println("Mã NV: " + maNhanVien + ", Lương: " + tinhLuongThucLinh());
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public String toFileString() {
        return maNhanVien + ";" + hoTen + ";" + ngaySinh + ";" + gioiTinh + ";" +
               heSoLuong + ";" + heSoChucNang + ";" + luongCoBan + ";" + thamNien;
    }

    public static NhanVien fromFileString(String line) {
        String[] t = line.split(";");
        return new NhanVien(t[1], t[2], t[3], t[0],
                Double.parseDouble(t[4]), Double.parseDouble(t[5]),
                Double.parseDouble(t[6]), Integer.parseInt(t[7]));
    }
}

public class bai1 {
    static ArrayList<NhanVien> danhSach = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("\n--- MENU NHÂN VIÊN ---");
            System.out.println("1. Nhập danh sách nhân viên");
            System.out.println("2. Đọc file nhanvien.dat");
            System.out.println("3. Hiển thị và lưu vào file");
            System.out.println("4. Hiển thị danh sách và số lượng");
            System.out.println("5. Hiển thị nhân viên có lương > 7000");
            System.out.println("6. Tìm kiếm theo mã số");
            System.out.println("7. Thoát");
            System.out.print("Chọn: ");
            chon = sc.nextInt(); sc.nextLine();

            switch (chon) {
                case 1 -> nhapDanhSach();
                case 2 -> docFile();
                case 3 -> {
                    hienThiDanhSach();
                    ghiFile();
                }
                case 4 -> {
                    hienThiDanhSach();
                    System.out.println("Tổng số nhân viên: " + danhSach.size());
                }
                case 5 -> danhSach.stream()
                        .filter(nv -> nv.tinhLuongThucLinh() > 7000)
                        .forEach(NhanVien::hienThiThongTinDayDu);
                case 6 -> {
                    System.out.print("Nhập mã cần tìm: ");
                    String ma = sc.nextLine();
                    danhSach.stream()
                            .filter(nv -> nv.getMaNhanVien().equalsIgnoreCase(ma))
                            .forEach(NhanVien::hienThiThongTinDayDu);
                }
            }
        } while (chon != 7);
    }

    static void nhapDanhSach() {
        System.out.print("Số lượng nhân viên: ");
        int n = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhân viên " + (i + 1));
            System.out.print("Họ tên: "); String hoTen = sc.nextLine();
            System.out.print("Ngày sinh: "); String ngaySinh = sc.nextLine();
            System.out.print("Giới tính: "); String gioiTinh = sc.nextLine();
            System.out.print("Mã NV: "); String ma = sc.nextLine();
            System.out.print("Hệ số lương: "); double hsl = sc.nextDouble();
            System.out.print("Hệ số chức năng: "); double hscn = sc.nextDouble();
            System.out.print("Lương cơ bản: "); double lcb = sc.nextDouble();
            System.out.print("Thâm niên: "); int tn = sc.nextInt(); sc.nextLine();

            danhSach.add(new NhanVien(hoTen, ngaySinh, gioiTinh, ma, hsl, hscn, lcb, tn));
        }
    }

    static void hienThiDanhSach() {
        danhSach.forEach(NhanVien::hienThiThongTinDayDu);
    }

    static void ghiFile() {
        try (PrintWriter pw = new PrintWriter("nhanvien.dat")) {
            for (NhanVien nv : danhSach) {
                pw.println(nv.toFileString());
            }
        } catch (Exception e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    static void docFile() {
        danhSach.clear();
        try (BufferedReader br = new BufferedReader(new FileReader("nhanvien.dat"))) {
            String line;
            while ((line = br.readLine()) != null) {
                danhSach.add(NhanVien.fromFileString(line));
            }
        } catch (Exception e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
    }
}

