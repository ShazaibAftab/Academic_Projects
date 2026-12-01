/*
 * Name: Shazaib Aftab
 * Date: 2026/11/09
 * Assignment: CIS*2520 F26 Assignment 2 - Question 1: Expression Trees
 *
 * A2Tree_functions.c: expression-tree construction, traversal and evaluation.
 */

#include "A2Tree.h"

/*
 * Print the preorder sequence while tracking whether another token has
 * already been printed. Passing the same flag down the recursion ensures
 * spaces occur only between tokens, never at the beginning or end.
 * The public print_preorder() function initializes that flag for a call.
 */
static void preorder_visit(Node *root, bool *printed) {
    if (root == NULL) {
        return;
    }

    if (*printed) {
        putchar(' ');
    }

    printf("%s", root->data);
    *printed = true;
    preorder_visit(root->left, printed);
    preorder_visit(root->right, printed);
}

/*
 * Determine whether all variables in the complete expression tree have
 * definitions in the supplied assignment array. Checking every branch
 * before evaluating prevents a divide-by-zero from taking precedence
 * over an undefined variable elsewhere in the expression.
 */
static bool all_variables_defined(Node *root, Variable vars[], int count) {
    int i;
    bool found = false;

    if (root == NULL) {
        return true;
    }

    if (token_type(root->data) == TOKEN_VARIABLE) {
        for (i = 0; i < count; i++) {
            if (strcmp(root->data, vars[i].name) == 0) {
                found = true;
                break;
            }
        }

        if (!found) {
            return false;
        }
    }
    return all_variables_defined(root->left, vars, count) && all_variables_defined(root->right, vars, count);
}

/*
 * Evaluate an already validated expression tree recursively. Numbers and
 * variables supply leaf values, while operators combine the values of
 * their two child subtrees. An error is propagated immediately from a
 * child, and a zero right operand is checked before dividing.
 */
static int evaluate_subtree(Node *root, Variable vars[], int count, double *result) {
    int type = token_type(root->data);
    double left_value;
    double right_value;
    int status;
    int i;

    if (type == TOKEN_NUMBER) {
        *result = strtod(root->data, NULL);
        return CALC_OK;
    }

    if (type == TOKEN_VARIABLE) {
        for (i = 0; i < count; i++) {
            if (strcmp(root->data, vars[i].name) == 0) {
                *result = vars[i].value;
                return CALC_OK;
            }
        }

        return CALC_UNDEFINED;
    }

    status = evaluate_subtree(root->left, vars, count, &left_value);

    if (status != CALC_OK) {
        return status;
    }

    status = evaluate_subtree(root->right, vars, count, &right_value);

    if (status != CALC_OK) {
        return status;
    }

    switch (root->data[0]) {
        case '+': *result = left_value + right_value; break;
        case '-': *result = left_value - right_value; break;
        case '*': *result = left_value * right_value; break;
        case '/':
            if (right_value == 0.0) {
                return CALC_DIV_ZERO;
            }

            *result = left_value / right_value;
            break;
        default:
            return CALC_UNDEFINED;
    }

    return CALC_OK;
}

/*
 * Classifies a token using the exact input formats. A number must have
 * one digit, a decimal point, then two more digits; a variable must be
 * lowercase x with a digit 1 through 9. Only the four supported binary
 * operator characters are accepted, with no extra characters.
 */
int token_type(const char *token) {
    size_t len;

    if (token == NULL) {
        return TOKEN_BAD;
    }

    len = strlen(token);

    if (len == 4 && isdigit((unsigned char)token[0]) && token[1] == '.' && isdigit((unsigned char)token[2]) && isdigit((unsigned char)token[3])) {
        return TOKEN_NUMBER;
    }
    if (len == 2 && token[0] == 'x' && token[1] >= '1' && token[1] <= '9') {
        return TOKEN_VARIABLE;
    }
    if (len == 1 && (token[0] == '+' || token[0] == '-' || token[0] == '*' || token[0] == '/')) {
        return TOKEN_OPERATOR;
    }

    return TOKEN_BAD;
}

/*
 * Allocate a node to hold one token. Both links start as NULL so that
 * the node can be used safely as a leaf until it is connected to other
 * subtrees. Copy the complete token, including its terminating null
 * character, into the node's fixed-size data array.
 */
Node *create_node(const char *token) {
    Node *node = malloc(sizeof(*node));

    if (node == NULL) {
        return NULL;
    }

    strcpy(node->data, token);
    node->left = NULL;
    node->right = NULL;
    return node;
}

/*
 * Read a postfix expression without changing the caller's string.
 * Leaves are pushed as independent node pointers; an operator pops its
 * right and left operand trees and pushes the new combined subtree.
 * Reject invalid token boundaries, stack underflow, and extra operands;
 * every allocated partial tree is freed if construction fails.
 */
Node *build_tree(const char *expr) {
    Node *stack[MAX_TOKENS];
    int top = 0;
    int count = 0;
    size_t pos = 0;
    size_t start;
    size_t len;
    char token[MAX_TOKEN + 1];
    Node *new_node;
    int type;

    if (expr == NULL || expr[0] == '\0') {
        return NULL;
    }

    while (expr[pos] != '\0') {
        if (expr[pos] == ' ' || count >= MAX_TOKENS) {
            goto syntax_error;
        }

        start = pos;

        while (expr[pos] != '\0' && expr[pos] != ' ') {
            pos++;
        }

        len = pos - start;

        if (len == 0 || len > MAX_TOKEN) {
            goto syntax_error;
        }

        memcpy(token, expr + start, len);
        token[len] = '\0';
        type = token_type(token);

        if (type == TOKEN_BAD) {
            goto syntax_error;
        }
        if (type == TOKEN_OPERATOR && top < 2) {
            goto syntax_error;
        }

        new_node = create_node(token);

        if (new_node == NULL) {
            goto syntax_error;
        }
        if (type == TOKEN_OPERATOR) {
            new_node->right = stack[--top];
            new_node->left = stack[--top];
        }

        stack[top++] = new_node;
        count++;

        if (expr[pos] == ' ') {
            pos++;

            if (expr[pos] == '\0' || expr[pos] == ' ') {
                goto syntax_error;
            }
        }
    }

    if (top == 1) {
        return stack[0];
    }

syntax_error:
    while (top > 0) {
        free_tree(stack[--top]);
    }

    return NULL;
}

/*
 * Print root, then left subtree, then right subtree. A shared boolean
 * flag allows the recursive helper to insert a separating space only
 * after the first printed token. This function does not print a final
 * newline because the caller is responsible for that output.
 */
void print_preorder(Node *root) {
    bool printed = false;
    preorder_visit(root, &printed);
}

/*
 * Print a fully parenthesized infix expression. Binary operator nodes
 * receive parentheses around their left expression, operator and right
 * expression. Number and variable leaves print without parentheses.
 * No spaces or trailing newline are printed by this function.
 */
void print_inorder(Node *root) {
    if (root == NULL) {
        return;
    }

    if (token_type(root->data) == TOKEN_OPERATOR) {
        putchar('(');
        print_inorder(root->left);
        printf("%s", root->data);
        print_inorder(root->right);
        putchar(')');
    }
    else {
        printf("%s", root->data);
    }
}

/*
 * Print tree nodes breadth-first using a queue of node pointers. Each
 * dequeued node is printed and its children are enqueued left before
 * right. Track whether output has started to prevent leading/trailing
 * spaces, and leave printing the newline to the caller.
 */
void print_levelorder(Node *root) {
    Node *queue[MAX_TOKENS];
    int front = 0;
    int rear = 0;

    if (root == NULL) {
        return;
    }

    queue[rear++] = root;

    while (front < rear) {
        Node *current = queue[front++];

        if (front > 1) {
            putchar(' ');
        }

        printf("%s", current->data);

        if (current->left != NULL) {
            queue[rear++] = current->left;
        }
        if (current->right != NULL) {
            queue[rear++] = current->right;
        }
    }
}

/*
 * Parse the valid semicolon-separated assignments into the array in
 * their original order. Each assignment has the form xN=Y.YY, so the
 * name is exactly two characters and the numeric value starts after
 * the equals sign. A missing or empty argument represents zero values.
 */
int read_variables(const char *assignments, Variable vars[]) {
    int count = 0;
    const char *pos = assignments;
    char *end;

    if (pos == NULL || *pos == '\0') {
        return 0;
    }

    while (*pos != '\0' && count < MAX_VARIABLES) {
        vars[count].name[0] = pos[0];
        vars[count].name[1] = pos[1];
        vars[count].name[2] = '\0';
        vars[count].value = strtod(pos + 3, &end);
        count++;

        if (*end == ';') {
            pos = end + 1;
        }
        else {
            break;
        }
    }

    return count;
}

/*
 * Evaluate the tree only after checking every variable reference in
 * the complete tree. This gives missing variable definitions the
 * required precedence over any division-by-zero error. Store into the
 * output argument only after a successful evaluation of the tree.
 */
int calculate(Node *root, Variable vars[], int count, double *answer) {
    double result = 0.0;
    int status;

    if (!all_variables_defined(root, vars, count)) {
        return CALC_UNDEFINED;
    }
    if (root == NULL) {
        *answer = 0.0;
        return CALC_OK;
    }

    status = evaluate_subtree(root, vars, count, &result);

    if (status == CALC_OK) {
        *answer = result;
    }

    return status;
}

/*
 * Round to two decimals by first working with the absolute magnitude
 * of the value. Adding a half-cent before taking the integer part
 * implements the rule that the third decimal digit of five rounds up.
 * Restore the sign afterwards and normalize a zero result to +0.0.
 */
double round_answer(double answer) {
    double magnitude = answer < 0.0 ? -answer : answer;
    double scaled;
    long long cents;
    double rounded;

    /* Large doubles have no reliable fractional cents; avoid integer overflow. */
    if (magnitude >= 1.0e15) {
        return answer;
    }

    scaled = magnitude * 100.0;
    cents = (long long)(scaled + 0.500000000001);
    rounded = (double)cents / 100.0;

    if (cents == 0) {
        return 0.0;
    }

    return answer < 0.0 ? -rounded : rounded;
}

/*
 * Release all dynamically allocated nodes in a subtree. Postorder
 * recursion frees each child's entire subtree before freeing the
 * parent, so no freed node needs to be accessed again. NULL roots
 * are permitted and require no action.
 */
void free_tree(Node *root) {
    if (root == NULL) {
        return;
    }
    
    free_tree(root->left);
    free_tree(root->right);
    free(root);
}
