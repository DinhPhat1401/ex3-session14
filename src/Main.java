import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double balance = 1000000;
        double minBalance = 50000;
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Nhập số tiền muốn rút: ");
            String input = scanner.nextLine();
            double withdrawAmount = Double.parseDouble(input);

            if (withdrawAmount <= 0) {
                System.out.println("Lỗi: Số tiền rút phải lớn hơn 0!");
            } else if (withdrawAmount > balance) {
                System.out.println("Lỗi: Số tiền rút vượt quá số dư!");
            } else if (balance - withdrawAmount < minBalance) {
                System.out.println("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");
            } else {
                balance -= withdrawAmount;
                System.out.printf("Số tiền đã rút: %.0f đồng\n", withdrawAmount);
                System.out.printf("Số dư còn lại trong tài khoản: %.0f đồng\n", balance);
            }
        } catch (NumberFormatException e) {
            System.err.println("Lỗi: Vui lòng nhập một số hợp lệ!");
        } catch (Exception e) {
            System.err.println("Lỗi: Đã xảy ra lỗi không xác định!");
        } finally {
            scanner.close();
        }
    }
}