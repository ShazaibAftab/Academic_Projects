/* bst.c -- CIS*2520 Lab 4: BST insert and post-order
 *
 * Change only the two functions marked TODO: bstInsert and postorder (Item 2).
 */
#include <stdio.h>
#include <stdlib.h>
#include "bst.h"

#define STACK_MAX 1000      /* the deepest tree postorderLoop can print */

struct Node *createNode(int k)
{
    struct Node *n = malloc(sizeof(struct Node));
    if (n == NULL) {
        printf("out of memory\n");
        exit(1);
    }
    n->data = k;
    n->left = NULL;
    n->right = NULL;
    return n;
}

/* TODO (Item 2).  Insert k into the BST *root: smaller keys go left, larger
 * keys go right, and a key already in the tree is not inserted again.  Use
 * createNode(k) for the new node.  For an empty tree *root is NULL, and the
 * new node becomes the root. */
void bstInsert(struct Node **root, int k)
{
    if (root == NULL)
        return;
    if (*root == NULL)
        *root = createNode(k);
    else if (k < (*root)->data)
        bstInsert(&(*root)->left, k);
    else if (k > (*root)->data)
        bstInsert(&(*root)->right, k);
}

/* Post-order with a loop and a stack: the left subtree, the right subtree,
 * then the node.  Prints each key followed by a space. */
void postorderLoop(struct Node *root)
{
    struct Node *stack[STACK_MAX];
    int top = 0;
    struct Node *cur = root;
    struct Node *last = NULL;       /* the node printed last */
    struct Node *peek;

    while (cur != NULL || top > 0) {
        if (cur != NULL) {              /* go left as far as possible */
            stack[top++] = cur;
            cur = cur->left;
        } else {
            peek = stack[top - 1];
            if (peek->right != NULL && peek->right != last) {
                cur = peek->right;      /* its right subtree is not printed yet */
            } else {
                printf("%d ", peek->data);
                last = peek;
                top--;
            }
        }
    }
}

/* TODO (Item 2).  The same output as postorderLoop, written recursively:
 * no loop and no stack. */
void postorder(struct Node *root)
{
    if (root == NULL)
        return;
    postorder(root->left);
    postorder(root->right);
    printf("%d ", root->data);
}

/* Free the children before the parent. */
void freeBST(struct Node *root)
{
    if (root == NULL)
        return;
    freeBST(root->left);
    freeBST(root->right);
    free(root);
}
