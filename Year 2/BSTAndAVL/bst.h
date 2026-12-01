/* bst.h -- CIS*2520 Lab 4: a binary search tree of ints */
#ifndef BST_H
#define BST_H

struct Node {
    int data;
    struct Node *left;
    struct Node *right;
};

struct Node *createNode(int k);
void bstInsert(struct Node **root, int k);
void postorderLoop(struct Node *root);
void postorder(struct Node *root);
void freeBST(struct Node *root);

#endif
