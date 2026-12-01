# Weather2

Generates a non-leap year of simulated temperatures for ten stations, supports station/month filtering, and calculates daily averages.

## Run

With JDK 17 or newer, open a terminal in this folder:

```text
mkdir build
javac -encoding UTF-8 -d build src/*.java
java -cp build Weather2
```

Run from this folder. Temperatures are randomly generated, not live weather data. Results are written to `src/Output.txt`.
