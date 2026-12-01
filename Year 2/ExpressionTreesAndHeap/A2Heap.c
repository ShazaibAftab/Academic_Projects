/*
 * Name: Shazaib Aftab
 * Date: 2026/11/09
 * Assignment: CIS*2520 F26 Assignment 2 - Question 2: Job Scheduler (Max-Heap)
 *
 * A2Heap.c: reads job commands and controls the priority queue.
 */

#include "A2Heap.h"

/*
 * Open the command file provided at the command line, then execute
 * its commands in order. INSERT is silent; REMOVE and PEEK report
 * either the root job or an empty heap. After the final command,
 * print the entire heap array, release its memory and close the file.
 * Missing or unreadable command files report the required error.
 */
int main(int argc, char *argv[]) {
    FILE *file;
    Heap *heap;
    Job job;
    char line[MAX_LINE + 2];
    char id[MAX_ID + 1];
    int priority = 0;
    int cmd;

    if (argc < 2 || (file = fopen(argv[1], "r")) == NULL) {
        fprintf(stderr, MSG_NO_FILE);
        return 1;
    }

    heap = create_heap();

    if (heap == NULL) {
        fclose(file);
        return 1;
    }

    while (fgets(line, sizeof(line), file) != NULL) {
        cmd = parse_line(line, id, &priority);

        if (cmd == CMD_INSERT) {
            insert_job(heap, id, priority);
        }
        else if (cmd == CMD_REMOVE) {
            if (remove_max(heap, &job)) {
                printf("REMOVE %s %d\n", job.id, job.priority);
            }
            else {
                printf("REMOVE empty\n");
            }
        }
        else if (cmd == CMD_PEEK) {
            if (peek_max(heap, &job)) {
                printf("PEEK %s %d\n", job.id, job.priority);
            }
            else {
                printf("PEEK empty\n");
            }
        }
    }
    
    fclose(file);
    print_heap(heap);
    free_heap(heap);
    return 0;
}
