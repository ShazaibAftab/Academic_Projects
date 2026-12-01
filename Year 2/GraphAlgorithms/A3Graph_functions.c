/*
 * Name: Shazaib Aftab
 * Date: 2026/11/27
 * Assignment: CIS*2520 F26 Assignment 3 - Graphs, A3Graph
 *
 * A3Graph_functions.c: adjacency lists, file parsing, searches, shortest paths,
 * and memory management. Uses the unchanged instructor-provided header.
 */

#include "A3Graph.h"

/* Convert an uppercase vertex letter to its zero-based vertex index. */
int vertex_index(char name) {
    return name - 'A';
}

/* Convert a zero-based vertex index to its uppercase letter. */
char vertex_name(int index) {
    return (char)('A' + index);
}

/*
 * Allocate one graph object with n vertices and no outgoing edges.
 * calloc starts all adjacency-list head pointers at NULL.
 */
Graph *create_graph(int n) {
    if (n < 1 || n > MAX_VERTICES) {
        return NULL;
    }

    Graph *g = calloc(1, sizeof(*g));
    if (g == NULL) {
        return NULL;
    }

    g->n = n;
    return g;
}

/*
 * Insert a directed edge into the outgoing adjacency list of `from`.
 * Walk past smaller neighbours before connecting the new node so that
 * LIST, BFS, DFS and Dijkstra see neighbours alphabetically even if the
 * input file provides its edges in arbitrary order.
 */
bool add_edge(Graph *g, int from, int to, int weight) {
    if (g == NULL || from < 0 || from >= g->n ||
        to < 0 || to >= g->n || weight < 1 || weight > MAX_WEIGHT) {
        return false;
    }

    Edge *edge = malloc(sizeof(*edge));
    if (edge == NULL) {
        return false;
    }

    edge->to = to;
    edge->weight = weight;

    Edge **position = &g->adj[from];
    while (*position != NULL && (*position)->to < to) {
        position = &(*position)->next;
    }

    edge->next = *position;
    *position = edge;
    return true;
}

/*
 * Read the first line as the vertex count, then insert each directed edge.
 * All input records have the guaranteed assignment format. If any node
 * allocation fails, release the partially built graph before returning.
 * The caller owns the FILE and must close it separately.
 */
Graph *read_graph(FILE *fp) {
    if (fp == NULL) {
        return NULL;
    }

    char line[MAX_LINE + 2];
    if (fgets(line, sizeof(line), fp) == NULL) {
        return NULL;
    }

    int n;
    if (sscanf(line, "%d", &n) != 1) {
        return NULL;
    }

    Graph *g = create_graph(n);
    if (g == NULL) {
        return NULL;
    }

    while (fgets(line, sizeof(line), fp) != NULL) {
        char from, to;
        int weight;

        if (sscanf(line, " %c %c %d", &from, &to, &weight) != 3) {
            /* The assignment guarantees a correctly formatted graph file. */
            continue;
        }

        if (!add_edge(g, vertex_index(from), vertex_index(to), weight)) {
            free_graph(g);
            return NULL;
        }
    }

    return g;
}

/*
 * Identify a valid job without modifying the input line; invalid input returns zero. Only the relevant
 * output parameters are written: LIST needs neither index, BFS and DFS
 * need the first index, and PATH needs both indices.
 */
int parse_job(const char *line, int *first, int *second) {
    char command[16], name1, name2, extra;
    int fields;
    if (line == NULL)
        return 0;
    fields = sscanf(line, " %15s %c %c %c", command, &name1, &name2, &extra);
    if (fields == 1 && strcmp(command, "LIST") == 0)
        return JOB_LIST;
    if (fields < 2 || name1 < 'A' || name1 > 'Z')
        return 0;
    if (fields == 3 && strcmp(command, "PATH") == 0 && name2 >= 'A' && name2 <= 'Z') {
        if (first != NULL) *first = vertex_index(name1);
        if (second != NULL) *second = vertex_index(name2);
        return JOB_PATH;
    }
    if (fields == 2 && (strcmp(command, "BFS") == 0 || strcmp(command, "DFS") == 0)) {
        if (first != NULL) *first = vertex_index(name1);
        return strcmp(command, "BFS") == 0 ? JOB_BFS : JOB_DFS;
    }
    return 0;
}

/*
 * Print each vertex's adjacency list in vertex and neighbour order.
 * The caller prints the job heading LIST; this function prints exactly
 * n lines with no trailing spaces, including empty neighbour lists.
 */
void print_list(const Graph *g) {
    if (g == NULL) {
        return;
    }

    for (int v = 0; v < g->n; v++) {
        printf("%c:", vertex_name(v));

        for (const Edge *edge = g->adj[v]; edge != NULL; edge = edge->next) {
            printf(" %c(%d)", vertex_name(edge->to), edge->weight);
        }

        putchar('\n');
    }
}

/*
 * Breadth-first search using a fixed-capacity queue of vertex indices.
 * The first discovery of a vertex fixes its shortest edge-count distance.
 * Alphabetically sorted outgoing lists ensure the required visit order.
 * Unreachable vertices retain INFINITE_DISTANCE (-1).
 */
int bfs(const Graph *g, int start, int order[], int distance[]) {
    if (g == NULL || order == NULL || distance == NULL) {
        return 0;
    }

    for (int v = 0; v < g->n; v++) {
        distance[v] = INFINITE_DISTANCE;
    }

    if (start < 0 || start >= g->n) {
        return 0;
    }

    int queue[MAX_VERTICES];
    int front = 0;
    int rear = 0;
    int count = 0;

    distance[start] = 0;
    queue[rear++] = start;

    while (front < rear) {
        int v = queue[front++];
        order[count++] = v;

        for (const Edge *edge = g->adj[v]; edge != NULL; edge = edge->next) {
            int neighbour = edge->to;

            if (distance[neighbour] == INFINITE_DISTANCE) {
                distance[neighbour] = distance[v] + 1;
                queue[rear++] = neighbour;
            }
        }
    }

    return count;
}

/*
 * Recursively visit a vertex first, then each previously unvisited
 * outgoing neighbour in the adjacency list's alphabetical order.
 * Store the visit order into the caller's array, advancing *count.
 */
void dfs_visit(const Graph *g, int v, bool visited[], int order[], int *count) {
    if (g == NULL || visited == NULL || order == NULL || count == NULL ||
        v < 0 || v >= g->n || visited[v]) {
        return;
    }

    visited[v] = true;
    order[(*count)++] = v;

    for (const Edge *edge = g->adj[v]; edge != NULL; edge = edge->next) {
        if (!visited[edge->to]) {
            dfs_visit(g, edge->to, visited, order, count);
        }
    }
}

/*
 * Prepare the visited flags and call the recursive DFS helper once.
 * No search continues from other disconnected vertices: only nodes
 * reachable from the specified starting vertex belong in the result.
 */
int dfs(const Graph *g, int start, int order[]) {
    if (g == NULL || order == NULL || start < 0 || start >= g->n) {
        return 0;
    }

    bool visited[MAX_VERTICES] = {false};
    int count = 0;
    dfs_visit(g, start, visited, order, &count);
    return count;
}

/*
 * Run Dijkstra's algorithm with a linear scan for the next vertex.
 * Loop over vertex indices from small to large; selecting only on a
 * STRICT improvement gives the alphabetical tie-break on distances.
 * Only a strictly shorter route changes a predecessor, so equal-cost
 * alternative paths keep the predecessor discovered first.
 */
void dijkstra(const Graph *g, int start, int distance[], int predecessor[]) {
    if (g == NULL || distance == NULL || predecessor == NULL) {
        return;
    }

    bool visited[MAX_VERTICES] = {false};

    for (int v = 0; v < g->n; v++) {
        distance[v] = INFINITE_DISTANCE;
        predecessor[v] = NO_VERTEX;
    }

    if (start < 0 || start >= g->n) {
        return;
    }

    distance[start] = 0;

    for (int step = 0; step < g->n; step++) {
        int current = NO_VERTEX;

        for (int v = 0; v < g->n; v++) {
            if (!visited[v] && distance[v] != INFINITE_DISTANCE &&
                (current == NO_VERTEX || distance[v] < distance[current])) {
                current = v;
            }
        }

        if (current == NO_VERTEX) {
            break;
        }

        visited[current] = true;
        for (const Edge *edge = g->adj[current]; edge != NULL; edge = edge->next) {
            int next = edge->to;
            int candidate = distance[current] + edge->weight;

            if (!visited[next] &&
                (distance[next] == INFINITE_DISTANCE || candidate < distance[next])) {
                distance[next] = candidate;
                predecessor[next] = current;
            }
        }
    }
}

/*
 * Walk backward from the destination using predecessor indices.
 * If the walk reaches the start, reverse the collected sequence into
 * the output path; otherwise the destination is unreachable.
 * The bound also prevents an invalid predecessor cycle from overrunning
 * the temporary array provided for at most MAX_VERTICES vertices.
 */
int build_path(const int predecessor[], int start, int end, int path[]) {
    if (predecessor == NULL || path == NULL ||
        start < 0 || start >= MAX_VERTICES || end < 0 || end >= MAX_VERTICES) {
        return 0;
    }

    int reversed[MAX_VERTICES];
    int count = 0;
    int current = end;

    while (current != NO_VERTEX && count < MAX_VERTICES) {
        reversed[count++] = current;

        if (current == start) {
            for (int i = 0; i < count; i++) {
                path[i] = reversed[count - 1 - i];
            }

            return count;
        }

        current = predecessor[current];

        if (current < NO_VERTEX || current >= MAX_VERTICES) {
            break;
        }
    }

    return 0;
}

/*
 * Free each dynamically allocated edge in every adjacency list, then
 * release the graph structure itself. Taking a saved next pointer
 * before freeing the current edge avoids use-after-free accesses.
 */
void free_graph(Graph *g) {
    if (g == NULL) {
        return;
    }

    for (int v = 0; v < g->n; v++) {
        Edge *edge = g->adj[v];
        
        while (edge != NULL) {
            Edge *next = edge->next;
            free(edge);
            edge = next;
        }
    }

    free(g);
}
