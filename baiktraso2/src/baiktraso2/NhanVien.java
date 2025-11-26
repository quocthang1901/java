/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baiktraso2;

/**
 *
 * @author quoct
 */

public class NhanVien extends Person {
    private final String phongBan;
    private final double heSoLuong;
    private final int thamNien;
    private final double luongCoBan;

    public NhanVien(String hoTen, String ngaySinh, String diaChi, String gioiTinh,
                    String phongBan, double heSoLuong, int thamNien, double luongCoBan) {
        super(hoTen, ngaySinh, diaChi, gioiTinh);
        this.phongBan = phongBan;
        this.heSoLuong = heSoLuong;
        this.thamNien = thamNien;
        this.luongCoBan = luongCoBan;
    }

    public double tinhLuongThucLinh() {
        return luongCoBan * heSoLuong * (1 + thamNien / 100.0);
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Phong ban: " + phongBan);
        System.out.println("He so luong: " + heSoLuong);
        System.out.println("Tham nien: " + thamNien);
        System.out.println("Luong co ban: " + luongCoBan);
        System.out.printf("Luong thuc linh: %.2f\n", tinhLuongThucLinh());
    }
    public String getHoTen() { return hoTen; }
    public String getNgaySinh() { return ngaySinh; }
    public String getDiaChi() { return diaChi; }
    public String getGioiTinh() { return gioiTinh; }
    public String getPhongBan() { return phongBan; }
    public double getHeSoLuong() { return heSoLuong; }
    public int getThamNien() { return thamNien; }
    public double getLuongCoBan() { return luongCoBan; }
}

