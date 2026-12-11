package demo;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class Main {
    public static void main(String[] args) throws Exception {
        Path input = Path.of(args.length == 0 ? "data/orders.csv" : args[0]);
        InvoiceService service = new InvoiceService();
        System.out.println("id;subtotal;discount;shipping;tax;total");
        try (var lines = Files.lines(input)) {
            lines.skip(1).filter(line -> !line.isBlank()).forEach(line -> {
                String[] fields = line.split(";", -1);
                try {
                    if (fields.length != 5) throw new IllegalArgumentException("Invalid record");
                    if (!fields[3].equals("true") && !fields[3].equals("false")) {
                        throw new IllegalArgumentException("Invalid premium flag");
                    }
                    Order order = new Order(fields[0], Integer.parseInt(fields[1]),
                            new BigDecimal(fields[2]), Boolean.parseBoolean(fields[3]), fields[4]);
                    Invoice invoice = service.calculate(order);
                    System.out.printf(Locale.ROOT, "%s;%s;%s;%s;%s;%s%n", invoice.id(),
                            invoice.subtotal(), invoice.discount(), invoice.shipping(), invoice.tax(), invoice.total());
                } catch (IllegalArgumentException ex) {
                    System.err.println(fields[0] + ": " + ex.getMessage());
                }
            });
        }
    }
}
