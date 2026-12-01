CC     = clang
CFLAGS = -std=c99 -Wall -pedantic -g
OBJS   = main.o avl.o bst.o

avl_lab4: $(OBJS)
	$(CC) $(CFLAGS) -o avl_lab4 $(OBJS)

%.o: %.c
	$(CC) $(CFLAGS) -c $<

# Runs the demo under valgrind.
check: avl_lab4
	valgrind --leak-check=full ./avl_lab4

clean:
	rm -f $(OBJS) avl_lab4

.PHONY: check clean
