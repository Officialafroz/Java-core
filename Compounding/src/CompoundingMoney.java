import java.time.LocalDate;
import java.util.Date;

public class CompoundingMoney {
    private double principleAmount;
    private double totalAmount;
    private LocalDate starting;
    private Date totalYears;

    public CompoundingMoney(double principleAmount, LocalDate starting) {
        this.principleAmount = principleAmount;
        this.starting = starting;
    }

    public void compound(LocalDate ending) {
        for (LocalDate date = starting; date.isBefore(ending); date = date.plusDays(1)) {
            totalAmount += principleAmount;
        }
        System.out.printf("Total amount : " + totalAmount);
    }
}
