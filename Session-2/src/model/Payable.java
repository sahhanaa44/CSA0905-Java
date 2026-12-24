package model;

public interface Payable {
    double calculateAmount();

    static double roundCurrency(double amount) {
        return Math.round(amount * 100.0) / 100.0;
    }
}
