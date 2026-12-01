# DayPlanner

The first Java DayPlanner assignment. It stores home, school, and other activities in separate arrays and supports type, keyword, and time-range searches.

## Run

Requires JDK 17 or newer. From this folder:

```text
mkdir build
javac -encoding UTF-8 -d build dayplanner/*.java
java -cp build dayplanner.DayPlanner
```

Use `add`, `search`, and `quit`, or their first letters. Dates use `YYYY/M/D,H:MM`. Search filters can be combined; all supplied conditions must match. This version stores activities only for the current session.
