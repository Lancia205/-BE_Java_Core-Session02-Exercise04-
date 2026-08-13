package Test;
import java.util.*;

public class Session02_B4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final String SECRET_PIN = "4869";
        int maxAttempts = 3;
        int attempts = 0;
        boolean authenticated = false;
        System.out.println("--- CỔNG XÁC THỰC AN TOÀN HỆ THỐNG ---");
        while (attempts < maxAttempts) {
            System.out.print("[Lần " + (attempts + 1) + "/" + maxAttempts + "] Nhập mã PIN bảo mật: ");
            String pin = scanner.nextLine();
            attempts++;
            // So sánh mật khẩu
            if (pin.equals(SECRET_PIN)) {
                authenticated = true;
                System.out.println();
                System.out.println("+-------------------------------------------------------+");
                System.out.println("|  XÁC THỰC THÀNH CÔNG - CHÀO MỪNG QUẢN TRỊ VIÊN!      |");
                System.out.println("+-------------------------------------------------------+");
                // Đăng nhập thành công thì thoát vòng lặp ngay
                break;
            }
            else {
                int remainingAttempts = maxAttempts - attempts;
                if (remainingAttempts > 0) {
                    System.out.println(" => Mật khẩu không chính xác! Bạn còn " + remainingAttempts + " lần thử.");
                }
            }
        }
        // Nếu đã dùng hết 3 lần mà vẫn chưa xác thực thành công
        if (!authenticated) {
            System.out.println();
            System.out.println("+-------------------------------------------------------+");
            System.out.println("|  TÀI KHOẢN ĐÃ BỊ TẠM KHÓA DO NHẬP SAI QUÁ 3 LẦN!      |");
            System.out.println("+-------------------------------------------------------+");
        }
    }
}
