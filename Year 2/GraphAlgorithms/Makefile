# CIS*2520 F26 Assignment 3 - Graphs
# Build A3Graph from both C files with the required compiler and flags.
CC = clang
CFLAGS = -std=c99 -Wall -pedantic

all: A3Graph

A3Graph: A3Graph.o A3Graph_functions.o
	$(CC) $(CFLAGS) -o A3Graph A3Graph.o A3Graph_functions.o

A3Graph.o: A3Graph.c A3Graph.h
	$(CC) $(CFLAGS) -c A3Graph.c

A3Graph_functions.o: A3Graph_functions.c A3Graph.h
	$(CC) $(CFLAGS) -c A3Graph_functions.c

clean:
	rm -f A3Graph.o A3Graph_functions.o A3Graph

.PHONY: all clean
