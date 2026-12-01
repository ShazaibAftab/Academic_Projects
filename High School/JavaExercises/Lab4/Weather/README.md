# Weather

Generates thirty simulated temperatures and writes a chosen day or all days to a text report.

## Run

With JDK 17 or newer, open a terminal in this folder:

```text
mkdir build
javac -encoding UTF-8 -d build src/*.java
java -cp build Weather
```

Run from this folder. Temperatures are randomly generated, not live weather data. Results are written to `src/Output.txt`.
