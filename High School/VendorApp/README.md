# VendorApp

A console book shop with six book types, stock tracking, receipts with 13% tax, and daily revenue processing from a text file.

## Run

With JDK 17 or newer, open a terminal in this folder:

```text
mkdir build
javac -encoding UTF-8 -d build src/*.java
java -cp build VendorApp
```

Run from this folder. `src/Input.txt` starts with a day count, followed by a line of book IDs (1-6) for each day. Revenue is written to `src/Output.txt`. Enter `yes` to begin interactive checkout; the receipt adds 13% tax.
