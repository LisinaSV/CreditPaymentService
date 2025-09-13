public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();
        double amount = 1_000_000;
        double year = 36;
        var percent = 0.0999;
        double payment = service.calculate(amount, year, percent);
        String rounded = String.format("%.2f", payment);
        System.out.println(rounded);

    }
}