/*
 * Name: Shazaib Aftab
 * Date: 2026/11/09
 * Assignment: CIS*2520 F26 Assignment 2 - Question 1: Expression Trees
 *
 * A2Tree.c: command-line interface for the expression-tree program.
 */

#include "A2Tree.h"

/*
 * Validate the command before parsing the postfix expression. The
 * requested traversal prints its nodes with formatting handled by the
 * tree functions, while calculation first loads optional variables.
 * Errors go exclusively to stderr, return failure, and leave no tree
 * memory allocated. A successful run prints exactly one output line.
 */
int main(int argc, char *argv[]) {
    Node *root;
    Variable vars[MAX_VARIABLES];
    int count = 0;
    int status;
    double answer;

    if (argc < 2 || (strcmp(argv[1], "preorder") != 0 && strcmp(argv[1], "inorder") != 0 && strcmp(argv[1], "levelorder") != 0 && strcmp(argv[1], "calculate") != 0)) {
        fprintf(stderr, "%s\n", MSG_COMMAND);
        return 1;
    }

    if (argc < 3 || (root = build_tree(argv[2])) == NULL) {
        fprintf(stderr, "%s\n", MSG_SYNTAX);
        return 1;
    }

    if (strcmp(argv[1], "preorder") == 0) {
        print_preorder(root);
        putchar('\n');
    }
    else if (strcmp(argv[1], "inorder") == 0) {
        print_inorder(root);
        putchar('\n');
    }
    else if (strcmp(argv[1], "levelorder") == 0) {
        print_levelorder(root);
        putchar('\n');
    }
    else {
        if (argc >= 4) {
            count = read_variables(argv[3], vars);
        }

        status = calculate(root, vars, count, &answer);

        if (status != CALC_OK) {
            fprintf(stderr, "%s\n", status == CALC_UNDEFINED ? MSG_UNDEFINED : MSG_DIV_ZERO);
            free_tree(root);
            return 1;
        }
        
        printf("%4.2f\n", round_answer(answer));
    }

    free_tree(root);
    return 0;
}
