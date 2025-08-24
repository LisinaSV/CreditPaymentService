public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();
        double amount = 1000000;
        double year = 12;
        int twoYears = 24;
        int threeYears = 36;
        double percent = 0.99;
        double payment = service.calculate(amount, year, percent);
        String rounded = String.format("%.2f", payment);
        System.out.println(rounded);

    }
}