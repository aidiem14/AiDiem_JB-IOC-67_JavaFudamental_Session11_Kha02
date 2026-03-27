package Kha02;

public class Main {
    public static void main(String[] args) {
        // Tạo mảng Payment lưu trữ đa hình
        Payment[] payments = {
                new CashPayment(50.0),
                new CreditCardPayment(120.5),
                new EWalletPayment(35.0)
        };

        System.out.println("=== XỬ LÝ GIAO DỊCH ===");
        for (Payment p : payments) {
            p.printAmount();
            p.pay();

            // Kiểm tra xem đối tượng có khả năng hoàn tiền hay không
            if (p instanceof Refundable) {
                ((Refundable) p).refund(); // Ép kiểu để gọi hàm refund
            } else {
                System.out.println("Lưu ý: Loại thanh toán này không hỗ trợ hoàn tiền hệ thống.");
            }
            System.out.println("-------------------------");
        }
    }
}
