CC = gcc
CFLAGS = -Wall -std=c99 -c

OBJS = main.o init.o logic.o input.o validation.o

inventory_manager: $(OBJS)
	$(CC) $(OBJS) -o inventory_manager

main.o: main.c lab1_header.h
	$(CC) $(CFLAGS) main.c

init.o: init.c lab1_header.h
	$(CC) $(CFLAGS) init.c

logic.o: logic.c lab1_header.h
	$(CC) $(CFLAGS) logic.c

input.o: input.c lab1_header.h
	$(CC) $(CFLAGS) input.c

validation.o: validation.c lab1_header.h
	$(CC) $(CFLAGS) validation.c

clean:
	rm -f *.o inventory_manager