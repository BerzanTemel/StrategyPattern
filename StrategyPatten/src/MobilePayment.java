public class MobilePayment implements PaymentStrategy {

    private String phoneNumber;

    public MobilePayment(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void pay(int amount) {
        System.out.println(amount + " TL, " + phoneNumber + " numarası kullanılarak mobil ödeme yöntemiyle ödendi.");
    }
}
