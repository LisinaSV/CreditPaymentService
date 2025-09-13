public class CreditPaymentService {
    public double calculate(double amount, double year, double percent) {
        double annuity = percent / 12;
        double payment;
        payment = amount * (annuity * (Math.pow(1 + annuity, year)) / (Math.pow(1 + annuity, year) - 1));
        return payment;
    }
}
