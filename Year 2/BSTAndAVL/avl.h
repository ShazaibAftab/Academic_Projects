/* avl.h -- CIS*2520 Lab 4: an AVL tree of ints */
#ifndef AVL_H
#define AVL_H

struct node {
    struct node *left;
    int data;
    int height;     /* height of the subtree rooted here: a single node has height 0 */
    struct node *right;
};

struct node *newNode(int data);
int height(struct node *n);              /* -1 for an empty tree (NULL) */
void updateHeight(struct node *n);       /* recompute n->height from its children */
int balanceFactor(struct node *n);       /* BF(n) = height(left) - height(right) */
struct node *rotateRight(struct node *x);
struct node *rotateLeft(struct node *x);
struct node *rebalance(struct node *n);
struct node *avlInsert(struct node *root, int data);
void freeTree(struct node *root);

#endif
