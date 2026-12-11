# Order Invoice Calculator

Kleine Java-Anwendung zur stapelweisen Berechnung von Rechnungen eines fiktiven Online-Shops. Alle Beträge sind in Euro angegeben; die Regeln sind ausschließlich für diese Demo definiert.

## Voraussetzungen und Start

Java 17 oder neuer, optional Make. Keine externen Bibliotheken.

```sh
make run
```

Alternativ:

```sh
mkdir -p build
javac --release 17 -d build src/main/java/demo/*.java
java -cp build demo.Main data/orders.csv
```

Ein anderer CSV-Dateipfad kann als erstes Argument übergeben werden. Die Ausgabe erfolgt als semikolongetrennte Tabelle auf stdout; ungültige Bestellungen werden auf stderr gemeldet und die Verarbeitung wird fortgesetzt.

## Eingabeformat

CSV mit Kopfzeile: `id;quantity;unitPrice;premium;country`. Die Menge ist ganzzahlig, der Einzelpreis eine positive Dezimalzahl mit maximal zwei Nachkommastellen, Premium ist `true` oder `false`, Land ist `DE` oder `AT`. Die ID ist eine eindeutige, nichtleere Zeichenfolge. Die Datei enthält syntaktisch korrekt getrennte Felder ohne eingebettete Semikolons.

## Fachliche Anforderungen

- Eine Bestellung benötigt mindestens ein Stück und einen positiven Einzelpreis. Andere Länder als DE und AT werden abgelehnt.
- Der Warenwert ergibt sich aus Menge mal Einzelpreis.
- Ab einem Warenwert von einschließlich 100,00 EUR gibt es 10 % Mengenrabatt. Premium-Kunden erhalten zusätzlich 5 % Rabatt. Beide Prozentsätze werden addiert und gemeinsam auf den Warenwert angewendet.
- Der Nettowarenwert ist der Warenwert abzüglich des auf Cent gerundeten Rabatts. Versand kostet 4,90 EUR; ab einem Nettowarenwert von einschließlich 50,00 EUR ist er kostenlos.
- Die Umsatzsteuer wird auf Nettowarenwert plus Versand berechnet: DE 19 %, AT 20 %.
- Geldbeträge werden kaufmännisch auf zwei Nachkommastellen gerundet (HALF_UP). Der Gesamtbetrag ist Nettowarenwert plus Versand plus gerundete Steuer.

Die Eingabedatei enthält einige Beispielbestellungen. IDs, CSV-Struktur und Preispräzision sind Eigenschaften des bereitgestellten Eingabeformats, keine zusätzlichen fachlichen Prüfpflichten.
