# Alien

Lists all alien species that match the entered antenna and eye counts.

## Run

With JDK 17 or newer, open a terminal in this folder:

```text
mkdir build
javac -encoding UTF-8 -d build src/*.java
java -cp build Alien
```

Based on CCC 2011 J1, [Which Alien?](https://dmoj.ca/problem/ccc11j1). Species conditions are checked independently because one input can match more than one species.
