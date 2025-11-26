package baiktraso2;

import java.io.*;
import java.util.*;

public class TestNhanVien {
    static String fileInput = "nhanvien.dat";
    static String fileOutput = "gioitinht.dat";
    static List<NhanVien> danhSach = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int chon;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap danh sach nhan vien va ghi vao file nhanvien.dat");
            System.out.println("2. Doc file nhanvien.dat");
            System.out.println("3. Hien thi danh sach theo luong tang dan");
            System.out.println("4. Hien thi nhan vien co luong > 7000");
            System.out.println("5. Ghi danh sach loc ra file gioitinht.dat");
            System.out.println("6. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = sc.nextInt();
            sc.nextLine(); 

            switch (chon) {
                case 1 -> nhapVaGhiNhanVien(sc);
                case 2 -> docFile();
                case 3 -> hienThiDanhSach();
                case 4 -> hienThiLocLuong();
                case 5 -> ghiFileLoc();
                case 6 -> System.out.println("Ket thuc chuong trinh.");
                default -> System.out.println("Lua chon khong hop le.");
            }
        } while (chon != 6);
    }

    public static void nhapVaGhiNhanVien(Scanner sc) {
        System.out.print("Nhap so luong nhan vien: ");
        int n = Integer.parseInt(sc.nextLine());

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileInput))) {
            for (int i = 0; i < n; i++) {
                System.out.println("Nhap thong tin nhan vien thu " + (i + 1));
                System.out.print("Ho ten: ");
                String hoTen = sc.nextLine();
                System.out.print("Ngay sinh: ");
                String ngaySinh = sc.nextLine();
                System.out.print("Dia chi: ");
                String diaChi = sc.nextLine();
                System.out.print("Gioi tinh: ");
                String gioiTinh = sc.nextLine();
                System.out.print("Phong ban: ");
                String phongBan = sc.nextLine();
                System.out.print("He so luong: ");
                double heSoLuong = Double.parseDouble(sc.nextLine());
                System.out.print("Tham nien: ");
                int thamNien = Integer.parseInt(sc.nextLine());
                System.out.print("Luong co ban: ");
                double luongCoBan = Double.parseDouble(sc.nextLine());

                bw.write(hoTen + "$" + ngaySinh + "$" + diaChi + "$" + gioiTinh + "$" +
                         phongBan + "$" + heSoLuong + "$" + thamNien + "$" + luongCoBan);
                bw.newLine();
            }
            System.out.println("Da ghi danh sach nhan vien vao file " + fileInput);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void docFile() {
        danhSach.clear();
        File file = new File(fileInput);
        if (!file.exists()) {
            System.out.println("File khong ton tai.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(fileInput))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\$");
                if (parts.length == 8) {
                    NhanVien nv = new NhanVien(
                        parts[0], parts[1], parts[2], parts[3],
                        parts[4], Double.parseDouble(parts[5]),
                        Integer.parseInt(parts[6]), Double.parseDouble(parts[7])
                    );
                    danhSach.add(nv);
                } else {
                    System.out.println("Dong du lieu sai dinh dang: " + line);
                }
            }
            System.out.println("Doc file thanh cong. So nhan vien: " + danhSach.size());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void hienThiDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong. Vui long doc file truoc.");
            return;
        }

        danhSach.sort(Comparator.comparingDouble(NhanVien::tinhLuongThucLinh));
        System.out.println("-----Danh sach nhan vien theo luong tang dan-----");
        for (NhanVien nv : danhSach) {
            nv.hienThiThongTin();
            System.out.println("---------------");
        }
    }

   public static void hienThiLocLuong() {
    if (danhSach.isEmpty()) {
        System.out.println("Danh sach rong. Vui long doc file truoc.");
        return;
    }

    boolean coNhanVien = false;
    System.out.println("-----Nhan vien co luong > 7000-----");
    for (NhanVien nv : danhSach) {
        if (nv.tinhLuongThucLinh() > 7000) {
            nv.hienThiThongTin();
            System.out.println("---------------");
            coNhanVien = true;
        }
    }

    if (!coNhanVien) {
        System.out.println("Khong co nhan vien nao co luong > 7000.");
    }
}


    public static void ghiFileLoc() {
    if (danhSach.isEmpty()) {
        System.out.println("Danh sach rong. Vui long doc file truoc.");
        return;
    }

    boolean coNhanVien = false;

    try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileOutput))) {
        for (NhanVien nv : danhSach) {
            if (nv.tinhLuongThucLinh() > 7000) {
                bw.write(nv.getHoTen() + "$" + nv.getNgaySinh() + "$" + nv.getDiaChi() + "$" + nv.getGioiTinh() + "$" +
                         nv.getPhongBan() + "$" + nv.getHeSoLuong() + "$" + nv.getThamNien() + "$" + nv.getLuongCoBan() + "$" +
                         String.format("%.2f", nv.tinhLuongThucLinh()));
                bw.newLine();
                coNhanVien = true;
            }
        }

        if (coNhanVien) {
            System.out.println("Da ghi danh sach loc vao file " + fileOutput);
        } else {
            System.out.println("Khong co nhan vien nao co luong > 7000. File khong duoc tao.");
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}

}
