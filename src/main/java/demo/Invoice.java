package demo;

import java.math.BigDecimal;

public record Invoice(String id, BigDecimal subtotal, BigDecimal discount,
                      BigDecimal shipping, BigDecimal tax, BigDecimal total) {}
