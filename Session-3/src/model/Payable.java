package model;
import java.math.BigDecimal;
public interface Payable {
    BigDecimal calculateAmount();
    static boolean validAmount(BigDecimal amount) {
        return amount != null && amount.signum() >= 0;
    }
}
