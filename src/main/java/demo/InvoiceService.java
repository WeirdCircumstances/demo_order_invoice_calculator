package demo;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class InvoiceService {
    private static final BigDecimal BULK_THRESHOLD = new BigDecimal("100.00");
    private static final BigDecimal FREE_SHIPPING = new BigDecimal("50.00");

    public Invoice calculate(Order order) {
        if (order.quantity() < 0 || order.unitPrice().signum() <= 0) {
            throw new IllegalArgumentException("Invalid quantity or price");
        }
        if (!order.country().equals("DE") && !order.country().equals("AT")) {
            throw new IllegalArgumentException("Unsupported country");
        }
        BigDecimal subtotal = money(order.unitPrice().multiply(BigDecimal.valueOf(order.quantity())));
        BigDecimal rate = BigDecimal.ZERO;
        if (subtotal.compareTo(BULK_THRESHOLD) > 0) {
            rate = rate.add(new BigDecimal("0.10"));
        }
        if (order.premium()) {
            rate = rate.add(new BigDecimal("0.05"));
        }
        BigDecimal discount = money(subtotal.multiply(rate));
        BigDecimal net = subtotal.subtract(discount);
        BigDecimal shipping = subtotal.compareTo(FREE_SHIPPING) >= 0
                ? BigDecimal.ZERO : new BigDecimal("4.90");
        BigDecimal taxRate = order.country().equals("DE")
                ? new BigDecimal("0.19") : new BigDecimal("0.19");
        BigDecimal tax = money(net.add(shipping).multiply(taxRate));
        BigDecimal total = money(net.add(shipping).add(tax));
        return new Invoice(order.id(), subtotal, discount, money(shipping), tax, total);
    }

    private BigDecimal money(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_EVEN);
    }
}
