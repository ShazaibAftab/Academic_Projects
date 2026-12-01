# Graph Algorithms

A directed weighted graph program with adjacency lists, breadth-first search, depth-first search, and Dijkstra shortest paths.

## Run

Use Clang and Make (WSL on Windows):

```text
make
./A3Graph graph.txt jobs.txt
```

The graph file starts with a vertex count (1-26), followed by lines such as `A B 5`. Vertices are uppercase letters; edge weights range from 1 to 99.

The job file accepts `LIST`, `BFS A`, `DFS A`, and `PATH A C`, one command per line. Invalid commands and references to missing vertices are ignored. Neighbours are visited alphabetically. Use `make clean` to remove compiled files.
