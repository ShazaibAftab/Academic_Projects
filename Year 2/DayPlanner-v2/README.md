# DayPlanner-v2

The second Java DayPlanner assignment. It uses inheritance, an ArrayList, a keyword index, and file loading/saving for home, school, and other activities.

## Run

Requires JDK 17 or newer. From this folder:

```text
mkdir build
javac -encoding UTF-8 -d build dayplanner/*.java
java -cp build dayplanner.DayPlanner activities.txt
```

Use `add`, `search`, and `quit`, or their first letters. Dates use `YYYY/M/D,H:MM`. Search filters can be combined; all supplied conditions must match. The selected data file is loaded at startup and saved on normal exit. A missing file starts an empty planner. `examples/activities.txt` contains sample records.
