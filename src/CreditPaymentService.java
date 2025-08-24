public class CreditPaymentService {
    public double calculate(double amount, double year, double percent) {
        double annuity = percent / 12;
        double payment;
        payment = amount * (annuity * (1 + annuity) * year) / ((1 + annuity) * year - 1);
        return payment;

    }
}
