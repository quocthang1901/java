package javaapplication2;

import java.io.*;
import java.util.*;

class Sinhvien {
    protected String maSV, hoTen, ngaySinh, gioiTinh;
    protected double diemTB;

    public Sinhvien(String maSV, String hoTen, String ngaySinh, String gioiTinh, double diemTB) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.diemTB = diemTB;
    }

    public void hienThi() {
        System.out.printf("Ma SV: %s | Ho ten: %s | Ngay sinh: %s | Gioi tinh: %s | Diem TB: %.2f\n",
                maSV, hoTen, ngaySinh, gioiTinh, diemTB);
    }

    public String toFileString() {
        return maSV + "," + hoTen + "," + ngaySinh + "," + gioiTinh + "," + diemTB;
    }
}

class SinhvienHTTT extends Sinhvien {
    private final double hocPhi;

    public SinhvienHTTT(String maSV, String hoTen, String ngaySinh, String gioiTinh,
                        double diemTB, double hocPhi) {
        super(maSV, hoTen, ngaySinh, gioiTinh, diemTB);
        this.hocPhi = hocPhi;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.printf("Hoc phi: %.2f\n", hocPhi);
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "," + hocPhi;
    }

    public static SinhvienHTTT fromFileString(String dong) {
        String[] t = dong.split(",");
        return new SinhvienHTTT(t[0], t[1], t[2], t[3], Double.parseDouble(t[4]), Double.parseDouble(t[5]));
    }
}

class SinhvienUTT extends Sinhvien {
    private final double hocBong;
    private final double luong;

    public SinhvienUTT(String maSV, String hoTen, String ngaySinh, String gioiTinh,
                       double diemTB, double hocBong, double luong) {
        super(maSV, hoTen, ngaySinh, gioiTinh, diemTB);
        this.hocBong = hocBong;
        this.luong = luong;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.printf("Hoc bong: %.2f | Luong: %.2f\n", hocBong, luong);
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "," + hocBong + "," + luong;
    }

    public static SinhvienUTT fromFileString(String dong) {
        String[] t = dong.split(",");
        return new SinhvienUTT(t[0], t[1], t[2], t[3], Double.parseDouble(t[4]),
                               Double.parseDouble(t[5]), Double.parseDouble(t[6]));
    }
}

public class DeSo7 {
    static List<SinhvienHTTT> dsHTTT = new ArrayList<>();
    static List<SinhvienUTT> dsUTT = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void nhapSinhVien() {
        System.out.print("Nhap so luong sinh vien: ");
        int n = sc.nextInt(); sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("Sinh vien thu " + (i + 1));
            System.out.print("Loai sinh vien (HTTT/UTT): ");
            String loai = sc.nextLine().trim().toUpperCase();

            System.out.print("Ma SV: "); String ma = sc.nextLine();
            System.out.print("Ho ten: "); String ht = sc.nextLine();
            System.out.print("Ngay sinh: "); String ns = sc.nextLine();
            System.out.print("Gioi tinh: "); String gt = sc.nextLine();
            System.out.print("Diem TB: "); double dtb = sc.nextDouble(); sc.nextLine();

            if (loai.equals("HTTT")) {
                System.out.print("Hoc phi: "); double hp = sc.nextDouble(); sc.nextLine();
                SinhvienHTTT sv = new SinhvienHTTT(ma, ht, ns, gt, dtb, hp);
                dsHTTT.add(sv);
                try (PrintWriter pw = new PrintWriter(new FileWriter("svhttt.dat", true))) {
                    pw.println(sv.toFileString());
                } catch (IOException e) {
                    System.out.println("Loi ghi file HTTT.");
                }
            } else if (loai.equals("UTT")) {
                System.out.print("Hoc bong: "); double hb = sc.nextDouble();
                System.out.print("Luong: "); double l = sc.nextDouble(); sc.nextLine();
                SinhvienUTT sv = new SinhvienUTT(ma, ht, ns, gt, dtb, hb, l);
                dsUTT.add(sv);
                try (PrintWriter pw = new PrintWriter(new FileWriter("svutt.dat", true))) {
                    pw.println(sv.toFileString());
                } catch (IOException e) {
                    System.out.println("Loi ghi file UTT.");
                }
            } else {
                System.out.println("Loai sinh vien khong hop le. Bo qua.");
            }
        }
    }

    static void hienThiHTTT() {
        System.out.println("\n Danh sach sinh vien HTTT:");
        if (dsHTTT.isEmpty()) {
            System.out.println("️ Khong co sinh vien HTTT nao trong danh sach.");
        } else {
            for (SinhvienHTTT sv : dsHTTT) sv.hienThi();
        }
    }

    static void hienThiUTT() {
        System.out.println("\n Danh sach sinh vien UTT:");
        if (dsUTT.isEmpty()) {
            System.out.println("️ Khong co sinh vien UTT nao trong danh sach.");
        } else {
        for (SinhvienUTT sv : dsUTT) sv.hienThi();
        }
    }


    static void docFile() {
        dsHTTT.clear();
        dsUTT.clear();
        try (BufferedReader br1 = new BufferedReader(new FileReader("svhttt.dat"));
             BufferedReader br2 = new BufferedReader(new FileReader("svutt.dat"))) {
            String dong;
            while ((dong = br1.readLine()) != null)
                dsHTTT.add(SinhvienHTTT.fromFileString(dong));
            while ((dong = br2.readLine()) != null)
                dsUTT.add(SinhvienUTT.fromFileString(dong));
            System.out.println("Doc file thanh cong.");
        } catch (IOException e) {
            System.out.println("Loi doc file.");
        }
    }

    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Nhap sinh vien (HTTT hoac UTT)");
            System.out.println("2. Hien thi danh sach HTTT");
            System.out.println("3. Hien thi danh sach UTT");
            System.out.println("4. Doc file");
            System.out.println("5. Thoat");
            System.out.print("Chon: ");
            chon = sc.nextInt(); sc.nextLine();

            switch (chon) {
                case 1 -> nhapSinhVien();
                case 2 -> hienThiHTTT();
                case 3 -> hienThiUTT();
                case 4 -> docFile();
            }
        } while (chon != 5);
    }
}
//Dang Quoc Thang 73DCHT23123