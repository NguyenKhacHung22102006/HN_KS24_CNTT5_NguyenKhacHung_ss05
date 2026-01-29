package ss05;
import java.util.Scanner;
public class HN_KS24_CNTT5_NguyenKhacHung {
    static Scanner scanner = new Scanner(System.in);
    static String[] danhSach = new String[100];
    static int soLuong = 0;

    static final String MSSV_REGEX = "^B\\d{7}$";

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== MENU QUẢN LÝ MSSV =====");
            System.out.println("1. Hiển thị danh sách MSSV");
            System.out.println("2. Thêm MSSV mới");
            System.out.println("3. Xóa MSSV");
            System.out.println("4. Tìm kiếm MSSV");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    hienThi();
                    break;
                case 2:
                    themMSSV();
                    break;
                case 3:
                    xoaMSSV();
                    break;
                case 4:
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 0);
    }

    static void hienThi() {
        if(soLuong==0){
            System.out.println("Dánh sách trống");
            return ;
        }
        for( int i=0; i<soLuong; i++){
            System.out.println((i + 1) + ". " + danhSach[i]);
        }
    }
    static void themMSSV() {
        if (soLuong == 100) {
            System.out.println("Danh sách đã đầy");
            return;
        }

        String mssv;
        do {
            System.out.print("Nhập MSSV (B + 7 chữ số): ");
            mssv = scanner.nextLine();
            if (!mssv.matches(MSSV_REGEX)) {
                System.out.println(" Sai định dạng, nhập lại");
            }
        } while (!mssv.matches(MSSV_REGEX));

        danhSach[soLuong++] = mssv;
        System.out.println(" Thêm MSSV thành công");
    }
    static void xoaMSSV() {
        if (soLuong == 0) {
            System.out.println("Danh sách rỗng");
            return;
        }
        System.out.print("Nhập MSSV cần xóa: ");
        String mssv = scanner.nextLine();
        int index = -1;

        for (int i = 0; i < soLuong; i++) {
            if (danhSach[i].equalsIgnoreCase(mssv)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Không tìm thấy MSSV");
        } else {
            for (int i = index; i < soLuong - 1; i++) {
                danhSach[i] = danhSach[i + 1];
            }
            soLuong--;
            System.out.println(" Xóa MSSV thành công");
        }
    }
}
