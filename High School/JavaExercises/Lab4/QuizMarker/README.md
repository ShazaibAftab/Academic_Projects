# QuizMarker

Compares twenty student answers with a twenty-answer key and reports whether at least fifteen answers are correct. Includes a random answer-file generator.

## Run

With JDK 17 or newer, open a terminal in this folder:

```text
mkdir build
javac -encoding UTF-8 -d build src/*.java
java -cp build QuizMarker
```

Before running QuizMarker, run `java -cp build AnswerFileGenerator` to create the two sample files. The generator replaces `src/key.txt` and `src/input.txt` with random answers. Each file needs 20 answers, one per line.
