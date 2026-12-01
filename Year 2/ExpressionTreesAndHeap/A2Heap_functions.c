/*
 * Name: Shazaib Aftab
 * Date: 2026/11/09
 * Assignment: CIS*2520 F26 Assignment 2 - Question 2: Job Scheduler (Max-Heap)
 *
 * A2Heap_functions.c: command parsing and a fixed-size array max-heap.
 */

#include "A2Heap.h"

/*
 * Interpret a job-command line, returning zero for malformed input. INSERT provides
 * a job id and priority; REMOVE and PEEK have no additional fields.
 * The latter two commands do not change the caller's id or priority.
 * The main program performs the command after this parser returns it.
 */
int parse_line(const char *line, char id[], int *priority) {
    char command[16];
    char extra;
    if (line == NULL || sscanf(line, "%15s", command) != 1)
        return 0;

    if (strcmp(command, "INSERT") == 0) {
        char parsedID[MAX_ID + 2];
        int parsedPriority;
        if (sscanf(line, "%15s %9s %d %c", command, parsedID, &parsedPriority, &extra) != 3 ||
            strlen(parsedID) > MAX_ID || parsedPriority < 0 || parsedPriority > MAX_PRIORITY)
            return 0;
        for (size_t i = 0; parsedID[i] != '\0'; i++) {
            if (!isalnum((unsigned char)parsedID[i]))
                return 0;
        }
        strcpy(id, parsedID);
        *priority = parsedPriority;
        return CMD_INSERT;
    }
    if (sscanf(line, "%15s %c", command, &extra) != 1)
        return 0;
    if (strcmp(command, "REMOVE") == 0)
        return CMD_REMOVE;
    if (strcmp(command, "PEEK") == 0)
        return CMD_PEEK;
    return 0;
}

/*
 * Allocate an array-backed Heap structure as one dynamic object.
 * The array is stored directly inside that structure rather than
 * in a second separately allocated block. The newly created heap
 * starts with size zero; NULL signals allocation failure.
 */
Heap *create_heap(void) {
    Heap *heap = malloc(sizeof(*heap));

    if (heap != NULL) {
        heap->size = 0;
    }

    return heap;
}

/*
 * For zero-based array storage, return the index of node i's parent.
 * Integer division truncates toward zero; with the required positive
 * input i, this is the floor of (i - 1) / 2. The root has no parent,
 * so the contract only calls this function for indices greater than 0.
 */
int parent_index(int i) {
    return (i - 1) / 2;
}

/*
 * Return the index of the left child in the conceptual complete
 * binary tree. Children are stored in the same array as their parent,
 * so this calculation does not dereference the heap. The caller must
 * separately check whether the returned index is below heap->size.
 */
int left_index(int i) {
    return 2 * i + 1;
}

/*
 * Return the index of the right child in the conceptual complete
 * binary tree. The formula follows directly from a zero-based
 * breadth-first array layout. This index may be outside the stored
 * range; the caller must test it against the heap's current size.
 */
int right_index(int i) {
    return 2 * i + 2;
}

/*
 * Exchange two Job objects as complete values. A temporary copy
 * preserves the first job's identifier and priority while assigning
 * the second job into it. Swapping complete objects ensures that ids
 * always remain paired with their correct priorities.
 */
void swap_jobs(Job *a, Job *b) {
    Job temp = *a;
    *a = *b;
    *b = temp;
}

/*
 * Restore max-heap ordering upward after a new job is appended.
 * Only a strictly larger child priority is permitted to move ahead
 * of its parent. Equal priorities stay in place; no identifier or
 * arrival-order tie-breaker participates in this operation.
 */
void upheap(Heap *heap, int i) {
    while (i > 0) {
        int parent = parent_index(i);

        if (heap->jobs[i].priority <= heap->jobs[parent].priority) {
            break;
        }

        swap_jobs(&heap->jobs[i], &heap->jobs[parent]);
        i = parent;
    }
}

/*
 * Restore max-heap ordering downward from a possibly displaced job.
 * Compare only children with indexes below heap->size. Select the
 * right child only when its priority is strictly greater than the
 * left child's, so equal larger children correctly favor the left.
 */
void downheap(Heap *heap, int i) {
    while (true) {
        int left = left_index(i);
        int right = right_index(i);
        int larger = left;

        if (left >= heap->size) {
            break;
        }

        if (right < heap->size &&
            heap->jobs[right].priority > heap->jobs[left].priority) {
            larger = right;
        }

        if (heap->jobs[larger].priority <= heap->jobs[i].priority) {
            break;
        }

        swap_jobs(&heap->jobs[i], &heap->jobs[larger]);
        i = larger;
    }
}

/*
 * Append a valid job at the end of the occupied portion of the array.
 * The supplied id is copied exactly as written and duplicate ids are
 * allowed. Upheap moves the appended job when its priority exceeds
 * that of its parent. Full heaps are unchanged and return false.
 */
bool insert_job(Heap *heap, const char *id, int priority) {
    int i;

    if (heap == NULL || id == NULL || strlen(id) < 1 || strlen(id) > MAX_ID ||
        priority < 0 || priority > MAX_PRIORITY || heap->size >= MAX_JOBS) {
        return false;
    }

    i = heap->size;
    strcpy(heap->jobs[i].id, id);
    heap->jobs[i].priority = priority;
    heap->size++;
    upheap(heap, i);
    return true;
}

/*
 * Remove the job of maximum priority from the root. Preserve a copy
 * of the root in the caller's output before moving the last array
 * entry to index zero and restoring the heap with downheap. An empty
 * heap returns false without touching the caller's output variable.
 */
bool remove_max(Heap *heap, Job *removed) {
    if (heap->size == 0) {
        return false;
    }

    *removed = heap->jobs[0];
    heap->size--;

    if (heap->size > 0) {
        heap->jobs[0] = heap->jobs[heap->size];
        downheap(heap, 0);
    }

    return true;
}

/*
 * Copy the root job without changing the heap's size or array order.
 * Since a max-heap keeps a job of maximum priority at index zero,
 * this gives the next job that REMOVE would return. For an empty
 * heap, return false and leave the caller's output unmodified.
 */
bool peek_max(const Heap *heap, Job *top) {
    if (heap->size == 0) {
        return false;
    }

    *top = heap->jobs[0];

    return true;
}

/*
 * Print the heap's complete occupied array in index order, not in
 * sorted order. The HEAP line records its current size, followed by
 * one labeled entry per array index. No extra output is produced,
 * and an empty heap prints only its HEAP 0 header.
 */
void print_heap(const Heap *heap) {
    int i;

    printf("HEAP %d\n", heap->size);

    for (i = 0; i < heap->size; i++) {
        printf("[%d] %s %d\n", i, heap->jobs[i].id, heap->jobs[i].priority);
    }
}

/*
 * Release the dynamically allocated heap structure. The array of
 * Job values is part of that structure and requires no additional
 * free calls. Passing NULL is safe because the standard free(NULL)
 * operation does nothing.
 */
void free_heap(Heap *heap) {
    free(heap);
}
