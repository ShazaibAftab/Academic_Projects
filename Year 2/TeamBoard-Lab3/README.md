# TeamBoard-Lab3

A console noticeboard with text notices, availability polls, captain registration, and file persistence.

## Run

Requires JDK 17 or newer. From this folder:

```text
mkdir build
javac -encoding UTF-8 -d build teamboard/*.java
java -cp build teamboard.TeamBoard demo
```

Use the on-screen menu to register captains, post notices, search, and exit. The argument selects a board under `teams/`; use Save before exiting if you want to keep changes.
