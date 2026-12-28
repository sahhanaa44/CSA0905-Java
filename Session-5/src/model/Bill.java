package model;
import java.math.BigDecimal;
public class Bill implements Payable {
    private final String billId; private final BigDecimal amount; private boolean paid;
    public Bill(String id,Appointment a,FeePolicy policy,boolean eligible){
        if(id==null||id.isBlank()||a==null||policy==null) throw new IllegalArgumentException("Bill details required");
        billId=id; amount=policy.calculate(a.getDoctor(),a,eligible);
        if(!Payable.isValidAmount(amount)) throw new IllegalArgumentException("Invalid bill amount");
    }
    public String getBillId(){return billId;}
    @Override public BigDecimal calculateAmount(){return amount;}
    public boolean isPaid(){return paid;}
    public void markPaid(){paid=true;}
}
