/*
 * Name: Shazaib Aftab
 * Date: 2026/11/27
 * Assignment: CIS*2520 F26 Assignment 3 - Graphs, A3Graph
 *
 * A3Graph.c: command-line entry point for directed graph jobs.
 * Usage: ./A3Graph graphfile jobfile
 */

#include "A3Graph.h"

/*
 * Open and load the graph, then execute each job against the same graph.
 * Failures to open either input file are checked BEFORE printing results.
 * Every successful job prints one properly spaced line (LIST prints its
 * heading and one separate line per vertex). Close both input streams
 * and free the adjacency lists before returning.
 */
int main(int argc, char *argv[]) {
    if (argc < 2) {
        fprintf(stderr, MSG_NO_GRAPH);
        return 1;
    }

    FILE *graphFile = fopen(argv[1], "r");

    if (graphFile == NULL) {
        fprintf(stderr, MSG_NO_GRAPH);
        return 1;
    }

    if (argc < 3) {
        fprintf(stderr, MSG_NO_JOBS);
        fclose(graphFile);
        return 1;
    }

    FILE *jobFile = fopen(argv[2], "r");

    if (jobFile == NULL) {
        fprintf(stderr, MSG_NO_JOBS);
        fclose(graphFile);
        return 1;
    }

    Graph *graph = read_graph(graphFile);
    fclose(graphFile);

    if (graph == NULL) {
        /* A valid graph file can still fail to load if allocation fails. */
        fclose(jobFile);
        return 1;
    }

    char line[MAX_LINE + 2];
    int order[MAX_VERTICES];
    int distance[MAX_VERTICES];
    int predecessor[MAX_VERTICES];
    int path[MAX_VERTICES];

    while (fgets(line, sizeof(line), jobFile) != NULL) {
        int first = NO_VERTEX;
        int second = NO_VERTEX;
        int job = parse_job(line, &first, &second);
        if ((job == JOB_BFS || job == JOB_DFS || job == JOB_PATH) &&
            (first < 0 || first >= graph->n)) {
            continue;
        }
        if (job == JOB_PATH && (second < 0 || second >= graph->n)) {
            continue;
        }

        if (job == JOB_LIST) {
            puts("LIST");
            print_list(graph);
        }
        else if (job == JOB_BFS) {
            int count = bfs(graph, first, order, distance);
            printf("BFS %c:", vertex_name(first));

            for (int i = 0; i < count; i++) {
                int v = order[i];
                printf(" %c(%d)", vertex_name(v), distance[v]);
            }

            putchar('\n');
        }
        else if (job == JOB_DFS) {
            int count = dfs(graph, first, order);
            printf("DFS %c:", vertex_name(first));

            for (int i = 0; i < count; i++) {
                printf(" %c", vertex_name(order[i]));
            }

            putchar('\n');
        }
        else if (job == JOB_PATH) {
            dijkstra(graph, first, distance, predecessor);
            int count = build_path(predecessor, first, second, path);

            printf("PATH %c %c:", vertex_name(first), vertex_name(second));

            if (count == 0) {
                printf(" no path");
            }
            else {
                for (int i = 0; i < count; i++) {
                    printf(" %c", vertex_name(path[i]));
                }
                
                printf(" length %d", distance[second]);
            }
            putchar('\n');
        }
    }

    fclose(jobFile);
    free_graph(graph);
    return 0;
}
