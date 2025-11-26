package baitaptuan8;

import java.io.*;
import java.util.*;

class GiangVien {
    private final String maGV;
    private final String hoTen;
    private final String diaChi;
    private final String trinhDo; // cử nhân, thạc sĩ, tiến sĩ
    private final String khoa;    // DTVT, CNTT, HTTT, CNM, CNPM

    public GiangVien(String maGV, String hoTen, String diaChi, String trinhDo, String khoa) {
        this.maGV = maGV;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.trinhDo = trinhDo;
        this.khoa = khoa;
    }

    public void hienThi() {
        System.out.println("Mã GV: " + maGV + ", Họ tên: " + hoTen + ", Địa chỉ: " + diaChi +
                           ", Trình độ: " + trinhDo + ", Khoa: " + khoa);
    }

    public String toFileString() {
        return maGV + ";" + hoTen + ";" + diaChi + ";" + trinhDo + ";" + khoa;
    }

    public static GiangVien fromFileString(String line) {
        String[] t = line.split(";");
        return new GiangVien(t[0], t[1], t[2], t[3], t[4]);
    }

    public String getKhoa() {
        return khoa;
    }

    public String getTrinhDo() {
        return trinhDo;
    }
}

public class bai2 {
    static ArrayList<GiangVien> danhSach = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("\n--- MENU QUẢN LÝ GIẢNG VIÊN ---");
            System.out.println("1. Nhập danh sách giảng viên và lưu vào file");
            System.out.println("2. Hiển thị danh sách giảng viên");
            System.out.println("3. Hiển thị giảng viên theo khoa CNTT");
            System.out.println("4. Hiển thị giảng viên có trình độ là thạc sĩ");
            System.out.println("5. Tính tổng số giảng viên theo khoa");
            System.out.println("6. Kết thúc");
            System.out.print("Chọn: ");
            chon = sc.nextInt(); sc.nextLine();

            switch (chon) {
                case 1 -> nhapVaLuuFile();
                case 2 -> docVaHienThi();
                case 3 -> hienThiTheoKhoa("CNTT");
                case 4 -> hienThiTheoTrinhDo("thạc sĩ");
                case 5 -> thongKeTheoKhoa();
            }
        } while (chon != 6);
        System.out.println("Đã thoát chương trình.");
    }

    static void nhapVaLuuFile() {
        System.out.print("Nhập số lượng giảng viên: ");
        int n = sc.nextInt(); sc.nextLine();
        try (PrintWriter pw = new PrintWriter("giangvien.dat")) {
            for (int i = 0; i < n; i++) {
                System.out.println("\nGiảng viên " + (i + 1));
                System.out.print("Mã GV: "); String ma = sc.nextLine();
                System.out.print("Họ tên: "); String hoTen = sc.nextLine();
                System.out.print("Địa chỉ: "); String diaChi = sc.nextLine();
                System.out.print("Trình độ (cử nhân/thạc sĩ/tiến sĩ): "); String trinhDo = sc.nextLine();
                System.out.print("Khoa (DTVT/CNTT/HTTT/CNM/CNPM): "); String khoa = sc.nextLine();

                GiangVien gv = new GiangVien(ma, hoTen, diaChi, trinhDo, khoa);
                pw.println(gv.toFileString());
            }
            System.out.println("Đã lưu vào file giangvien.dat.");
        } catch (Exception e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    static void docVaHienThi() {
        danhSach.clear();
        try (BufferedReader br = new BufferedReader(new FileReader("giangvien.dat"))) {
            String line;
            while ((line = br.readLine()) != null) {
                danhSach.add(GiangVien.fromFileString(line));
            }
            System.out.println("\n--- DANH SÁCH GIẢNG VIÊN ---");
            for (GiangVien gv : danhSach) {
                gv.hienThi();
            }
        } catch (Exception e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
    }

    static void hienThiTheoKhoa(String khoaCanTim) {
        System.out.println("\n--- GIẢNG VIÊN THUỘC KHOA " + khoaCanTim + " ---");
        boolean found = false;
        for (GiangVien gv : danhSach) {
            if (gv.getKhoa().equalsIgnoreCase(khoaCanTim)) {
                gv.hienThi();
                found = true;
            }
        }
        if (!found) System.out.println("Không có giảng viên nào thuộc khoa " + khoaCanTim);
    }

    static void hienThiTheoTrinhDo(String trinhDoCanTim) {
        System.out.println("\n--- GIẢNG VIÊN TRÌNH ĐỘ " + trinhDoCanTim.toUpperCase() + " ---");
        boolean found = false;
        for (GiangVien gv : danhSach) {
            if (gv.getTrinhDo().equalsIgnoreCase(trinhDoCanTim)) {
                gv.hienThi();
                found = true;
            }
        }
        if (!found) System.out.println("Không có giảng viên nào có trình độ " + trinhDoCanTim);
    }

    static void thongKeTheoKhoa() {
        HashMap<String, Integer> thongKe = new HashMap<>();
        for (GiangVien gv : danhSach) {
            String khoa = gv.getKhoa();
            thongKe.put(khoa, thongKe.getOrDefault(khoa, 0) + 1);
        }
        System.out.println("\n--- THỐNG KÊ GIẢNG VIÊN THEO KHOA ---");
        for (Map.Entry<String, Integer> entry : thongKe.entrySet()) {
            System.out.println("Khoa " + entry.getKey() + ": " + entry.getValue() + " giảng viên");
        }
    }
}
