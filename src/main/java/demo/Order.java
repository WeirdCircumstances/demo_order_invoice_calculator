package demo;

import java.math.BigDecimal;

public record Order(String id, int quantity, BigDecimal unitPrice, boolean premium, String country) {}
