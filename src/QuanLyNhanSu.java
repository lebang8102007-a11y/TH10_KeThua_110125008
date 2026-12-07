public class QuanLyNhanSu {
    public static void main(String[] args) {
        GiangVien gv1 = new GiangVien("GV000001", "Nguyen Thanh Son", 9500000, "TS", 270);
        GiangVien gv2 = new GiangVien("GV000002", "Tran Minh Khoa", 8000000, "ThS", 300);
        NhanVienHanhChinh hc1 = new NhanVienHanhChinh("NV000001", "Le Thi Hoa", 7000000, "Phong Dao tao");
        NhanVienKyThuat kt1 = new NhanVienKyThuat("KT000001", "Vo Van Hung", 6500000, "Mang may tinh", 12);

        System.out.println("---1. Thong tin chung (ke thua tu NhanVien) ---");
        gv1.hienThiThongTin();
        gv2.hienThiThongTin();
        hc1.hienThiThongTin();
        kt1.hienThiThongTin();

        System.out.println("--- 2. Cong viec rieng ---");
        gv1.giangDay();
        gv2.giangDay();
        hc1.xuLyHoSo();
        kt1.baoTri();

        System.out.println("--- 3. Tang luong (viet mot lan o NhanVien) ---");
        System.out.println("tang 5% cho Son" + ":" + gv1.tangLuong(5));
        System.out.println("tang 80% cho Khoa" + ":" + gv2.tangLuong(80));
        gv1.hienThiThongTin();
        gv2.hienThiThongTin();

        System.out.println("--- 4. Chuoi ke thua ---");
        System.out.println("gv1.getClass().getSimpleName(), gv1.getClass().getSuperclass()");
    }
}
