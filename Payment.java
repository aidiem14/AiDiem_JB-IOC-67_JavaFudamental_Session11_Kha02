package Kha02;

public abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public void printAmount() {
        System.out.println("Số tiền giao dịch: " + amount + " USD");
    }

    public abstract void pay();
}

class CashPayment extends Payment {
    public CashPayment(double amount) { super(amount); }

    @Override
    public void pay() {
        System.out.println("Đang thanh toán bằng tiền mặt...");
    }
}

class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(double amount) { super(amount); }

    @Override
    public void pay() {
        System.out.println("Đang thanh toán bằng Thẻ tín dụng (đang kết nối ngân hàng...)");
    }

    @Override
    public void refund() {
        System.out.println("Đã hoàn tiền vào Thẻ tín dụng thành công.");
    }
}

class EWalletPayment extends Payment implements Refundable {
    public EWalletPayment(double amount) { super(amount); }

    @Override
    public void pay() {
        System.out.println("Đang thanh toán bằng Ví điện tử (quét mã QR...)");
    }

    @Override
    public void refund() {
        System.out.println("Đã hoàn tiền vào Ví điện tử thành công.");
    }
}
