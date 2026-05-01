import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Tutar giriniz: ");
        int amount = scanner.nextInt();

        System.out.println("\n--------------------");
        System.out.println("Ödeme Yöntemi");
        System.out.println("--------------------");
        System.out.println("1- Kredi Kartı ile Ödeme");
        System.out.println("2- Banka Havalesi ile Ödeme");
        System.out.println("3- PayPal ile Ödeme");
        System.out.println("4- Mobil Ödeme");
        System.out.print("Ödeme yönteminizi seçiniz: ");

        int yontem = scanner.nextInt();
        Order order = new Order();

        switch (yontem) {
            case 1:
                order.setPaymentStrategy(new CreditCardPayment("1234-5647-4563-2882", "Fatih Bal"));
                break;
            case 2:
                order.setPaymentStrategy(new BankTransferPayment("TR123456789654665665"));
                break;
            case 3:
                order.setPaymentStrategy(new PayPalPayment("fatihbal@klu.edu.tr"));
                break;
            case 4:
                order.setPaymentStrategy(new MobilePayment("905123456789"));
                break;
            default:
                System.out.println("Hatalı seçim. Ödeme geçersiz.");
                return;
        }

        order.processPayment(amount);
    }
}
