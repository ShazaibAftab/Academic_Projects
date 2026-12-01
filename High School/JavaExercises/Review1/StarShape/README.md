# StarShape

Animates a text diamond across the terminal until interrupted with Ctrl+C.

## Run

With JDK 17 or newer, open a terminal in this folder:

```text
mkdir build
javac -encoding UTF-8 -d build src/*.java
java -cp build StarShape
```

Use Ctrl+C to stop the animation. Clearing the display requires an ANSI-compatible terminal.
