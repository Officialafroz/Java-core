import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;

public class Main {
    public static void main(String[] args) {
        CompoundingMoney afroz = new CompoundingMoney(20, LocalDate.of(2025, 1, 1));
        afroz.compound(LocalDate.of(2025, 12, 31));
    }
}