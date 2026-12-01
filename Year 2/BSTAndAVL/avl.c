/* avl.c -- CIS*2520 Lab 4: AVL insert
 *
 * Change only the place marked TODO: the BF -2 case of rebalance (Item 3).
 */
#include <stdio.h>
#include <stdlib.h>
#include "avl.h"

struct node *newNode(int data)
{
    struct node *n = malloc(sizeof(struct node));
    if (n == NULL) {
        printf("out of memory\n");
        exit(1);
    }
    n->left = NULL;
    n->data = data;
    n->height = 0;
    n->right = NULL;
    return n;
}

int height(struct node *n)
{
    if (n == NULL)
        return -1;
    return n->height;
}

void updateHeight(struct node *n)
{
    int hl = height(n->left);
    int hr = height(n->right);

    if (hl > hr)
        n->height = hl + 1;
    else
        n->height = hr + 1;
}

int balanceFactor(struct node *n)
{
    return height(n->left) - height(n->right);
}

/* Right rotation at x (the zyBooks left-left case; general case 1 in the
 * slides, where x is f and y is b).  Returns y, the new root of this subtree.
 *
 *          x                y
 *         / \              / \
 *        y   C    ->      A   x
 *       / \                  / \
 *      A   B                B   C
 */
struct node *rotateRight(struct node *x)
{
    struct node *y = x->left;

    x->left = y->right;     /* B moves across: from y's right to x's left */
    y->right = x;           /* x moves down: it becomes y's right child */

    updateHeight(x);        /* x first: x is now below y, */
    updateHeight(y);        /* and y's height depends on x's new height */
    return y;
}

/* Left rotation at x (the zyBooks right-right case): the mirror image of
 * rotateRight.  Returns y, the new root of this subtree.
 *
 *        x                    y
 *       / \                  / \
 *      A   y      ->        x   C
 *         / \              / \
 *        B   C            A   B
 */
struct node *rotateLeft(struct node *x)
{
    struct node *y = x->right;

    x->right = y->left;     /* B moves across: from y's left to x's right */
    y->left = x;            /* x moves down: it becomes y's left child */

    updateHeight(x);        /* x first: x is now below y */
    updateHeight(y);
    return y;
}

/* Restore the AVL property at n, after an insert below it.  n's subtrees are
 * already AVL trees, and every height below n, and n's own, is up to date.
 * Return the root of this subtree: n itself if n has the AVL property,
 * otherwise the node a rotation moved up.
 *
 *   BF(n)   n's child on the taller side    rotation
 *   +2      left child:  BF +1 or 0         right rotation at n
 *   +2      left child:  BF -1              Left-Right rotation: left rotation at
 *                                           n->left, then right rotation at n
 *   -2      right child: BF -1 or 0         left rotation at n
 *   -2      right child: BF +1              Right-Left rotation: right rotation at
 *                                           n->right, then left rotation at n
 */
struct node *rebalance(struct node *n)
{
    int bf = balanceFactor(n);

    if (bf == 2) {
        if (balanceFactor(n->left) < 0)         /* left child BF -1: Left-Right */
            n->left = rotateLeft(n->left);      /* store the new root of n's left subtree */
        return rotateRight(n);                  /* return the new root of this subtree */
    }

    if (bf == -2) {
        if (balanceFactor(n->right) > 0)
            n->right = rotateRight(n->right);
        return rotateLeft(n);
    }

    return n;       /* n has the AVL property: no rotation */
}

/* BST insert, then rebalance every node on the way back up.  Returns the root
 * of the tree.  A key already in the tree is not inserted again. */
struct node *avlInsert(struct node *root, int data)
{
    if (root == NULL)
        return newNode(data);
    if (data < root->data)
        root->left = avlInsert(root->left, data);
    else if (data > root->data)
        root->right = avlInsert(root->right, data);
    else
        return root;

    updateHeight(root);
    return rebalance(root);
}

/* Free the children before the parent. */
void freeTree(struct node *root)
{
    if (root == NULL)
        return;
    freeTree(root->left);
    freeTree(root->right);
    free(root);
}
