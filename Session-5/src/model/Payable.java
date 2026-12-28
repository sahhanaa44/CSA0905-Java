package model;
import java.math.BigDecimal;
public interface Payable {
    BigDecimal calculateAmount();
    static boolean isValidAmount(BigDecimal value) {
        return value != null && value.signum() >= 0;
    }
}
