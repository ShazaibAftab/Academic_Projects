# OilSpillDetector

Reads a character grid and counts oil cells connected to the first area-of-interest marker using four-direction flood fill.

## Run

With JDK 17 or newer, open a terminal in this folder:

```text
mkdir build
javac -encoding UTF-8 -d build src/*.java
java -cp build OilSpillDetector
```

Run from this folder. `src/input.txt` starts with the row and column counts on separate lines. `A` marks the first area of interest, `#` is oil, and `.` is water. Only four-directionally connected oil cells are counted. You can pass an alternative file path after the class name.
