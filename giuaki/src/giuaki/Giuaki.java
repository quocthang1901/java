package giuaki;

import java.io.*;
import java.util.*;

// =============================
// Lop cha: SINH VIEN
// =============================
class Sinhvien implements Serializable {
    protected String maSV, hoTen, ngaySinh, gioiTinh;
    protected double diemTB;

    public Sinhvien() {}

    public Sinhvien(String maSV, String hoTen, String ngaySinh, String gioiTinh, double diemTB) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.diemTB = diemTB;
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma SV: ");
        maSV = sc.nextLine();
        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();
        System.out.print("Nhap ngay sinh: ");
        ngaySinh = sc.nextLine();
        System.out.print("Nhap gioi tinh: ");
        gioiTinh = sc.nextLine();
        System.out.print("Nhap diem trung binh: ");
        while (true) {
            try {
                diemTB = Double.parseDouble(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.print("Gia tri khong hop le. Nhap lai diem trung binh: ");
            }
        }
    }

    public void hienThi() {
        System.out.printf("%-10s %-20s %-12s %-10s %-6.2f", maSV, hoTen, ngaySinh, gioiTinh, diemTB);
    }
}

// =============================
// Lop con: SINH VIEN HTTT
// =============================
class SinhvienHTTT extends Sinhvien {
    private double hocPhi;

    public SinhvienHTTT() {}

    public SinhvienHTTT(String maSV, String hoTen, String ngaySinh, String gioiTinh, double diemTB, double hocPhi) {
        super(maSV, hoTen, ngaySinh, gioiTinh, diemTB);
        this.hocPhi = hocPhi;
    }

    @Override
    public void nhap() {
        super.nhap();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap hoc phi: ");
        while (true) {
            try {
                hocPhi = Double.parseDouble(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.print("Gia tri khong hop le. Nhap lai hoc phi: ");
            }
        }
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.printf(" | Hoc phi: %.2f\n", hocPhi);
    }
}

// =============================
// Lop con: SINH VIEN UTT
// =============================
class SinhvienUTT extends Sinhvien {
    private String donVi;
    private double luong;

    public SinhvienUTT() {}

    public SinhvienUTT(String maSV, String hoTen, String ngaySinh, String gioiTinh, double diemTB, String donVi, double luong) {
        super(maSV, hoTen, ngaySinh, gioiTinh, diemTB);
        this.donVi = donVi;
        this.luong = luong;
    }

    @Override
    public void nhap() {
        super.nhap();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap don vi: ");
        donVi = sc.nextLine();
        System.out.print("Nhap luong: ");
        while (true) {
            try {
                luong = Double.parseDouble(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.print("Gia tri khong hop le. Nhap lai luong: ");
            }
        }
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.printf(" | Don vi: %-15s | Luong: %.2f\n", donVi, luong);
    }
}

// =============================
// CHUONG TRINH CHINH
// =============================
public class Giuaki {
    static Scanner sc = new Scanner(System.in);
    static final String FILE_HTTT = "svhtt.dat";
    static final String FILE_UTT = "svutt.dat";

    public static void ghiFile(String tenFile, ArrayList<? extends Sinhvien> ds) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(tenFile))) {
            oos.writeObject(ds);
            System.out.println("Da ghi du lieu vao file " + tenFile + " thanh cong!");
        } catch (Exception e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static <T extends Sinhvien> ArrayList<T> docFile(String tenFile) {
        File f = new File(tenFile);
        if (!f.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(tenFile))) {
            return (ArrayList<T>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Loi doc file " + tenFile + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static void hienThiDanhSachHTTT(ArrayList<SinhvienHTTT> ds) {
        if (ds.isEmpty()) {
            System.out.println("Khong co sinh vien HTTT nao.");
            return;
        }
        System.out.println("== DANH SACH SV HTTT ==");
        for (SinhvienHTTT sv : ds) sv.hienThi();
    }

    public static void hienThiDanhSachUTT(ArrayList<SinhvienUTT> ds) {
        if (ds.isEmpty()) {
            System.out.println("Khong co sinh vien UTT nao.");
            return;
        }
        System.out.println("== DANH SACH SV UTT ==");
        for (SinhvienUTT sv : ds) sv.hienThi();
    }

    public static void main(String[] args) {
        // Doc du lieu luc khoi dong
        ArrayList<SinhvienHTTT> dsHTTT = docFile(FILE_HTTT);
        ArrayList<SinhvienUTT> dsUTT = docFile(FILE_UTT);

        System.out.println("Da nap du lieu tu file:");
        System.out.println(" - SV HTTT: " + dsHTTT.size());
        System.out.println(" - SV UTT : " + dsUTT.size());

        int chon;
        do {
            System.out.println("\n===== MENU QUAN LY SINH VIEN =====");
            System.out.println("1. Nhap sinh vien HTTT");
            System.out.println("2. Nhap sinh vien UTT");
            System.out.println("3. Hien thi sinh vien HTTT");
            System.out.println("4. Hien thi sinh vien UTT");
            System.out.println("5. Ghi ra file (luu cap nhat)");
            System.out.println("0. Thoat (tu dong luu vao file)");
            System.out.print("Chon: ");
            String line = sc.nextLine();
            if (line.isEmpty()) {
                System.out.println("Nhap lua chon hop le.");
                continue;
            }
            try {
                chon = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Nhap so nguyen tu 0-5.");
                continue;
            }

            switch (chon) {
                case 1 -> {
                    SinhvienHTTT sv = new SinhvienHTTT();
                    sv.nhap();
                    dsHTTT.add(sv);
                }
                case 2 -> {
                    SinhvienUTT sv = new SinhvienUTT();
                    sv.nhap();
                    dsUTT.add(sv);
                }
                case 3 -> hienThiDanhSachHTTT(dsHTTT);
                case 4 -> hienThiDanhSachUTT(dsUTT);
                case 5 -> {
                    ghiFile(FILE_HTTT, dsHTTT);
                    ghiFile(FILE_UTT, dsUTT);
                }
                case 0 -> {
                    // truoc khi thoat, tu dong luu thay doi
                    ghiFile(FILE_HTTT, dsHTTT);
                    ghiFile(FILE_UTT, dsUTT);
                    System.out.println("Ket thuc chuong trinh.");
                }
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (true);
    }
}
