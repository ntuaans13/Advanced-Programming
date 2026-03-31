package Task6;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Food extends Product {
    private LocalDate expirationDate;

    public Food(String name, double originalPrice, LocalDate expirationDate) {
        super(name, originalPrice);
        this.expirationDate = expirationDate;
    }

    @Override
    public String getType() {
        return "Food";
    }

    @Override
    public double getFinalPrice() {

        LocalDate today = LocalDate.of(2025, 3, 13);

        long daysLeft = ChronoUnit.DAYS.between(today, expirationDate);

        if (daysLeft < 7) {
            return originalPrice * 0.8;
        }
        return originalPrice;
    }
}