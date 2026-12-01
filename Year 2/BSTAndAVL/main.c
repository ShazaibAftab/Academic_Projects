#include <stdio.h>
#include <stdlib.h>
#include "bst.h"
#include "avl.h"

static void printAVL(struct node *root)
{
    if (root == NULL)
        return;
    printAVL(root->left);
    printf("%d ", root->data);
    printAVL(root->right);
}

int main(int argc, char *argv[])
{
    struct Node *bst = NULL;
    struct node *avl = NULL;
    int examples[] = {30, 20, 40, 10, 25, 35, 50};
    int count = argc > 1 ? argc - 1 : 7;

    for (int i = 0; i < count; i++) {
        int key = examples[i % 7];
        if (argc > 1) {
            char *end;
            long value = strtol(argv[i + 1], &end, 10);
            if (*end != '\0' || end == argv[i + 1] || value < -2147483647L - 1 || value > 2147483647L) {
                fprintf(stderr, "Use integer keys.\n");
                freeBST(bst);
                freeTree(avl);
                return 1;
            }
            key = (int)value;
        }
        bstInsert(&bst, key);
        avl = avlInsert(avl, key);
    }

    printf("BST postorder: ");
    postorder(bst);
    printf("\nAVL inorder: ");
    printAVL(avl);
    printf("\nAVL height: %d\n", height(avl));
    freeBST(bst);
    freeTree(avl);
    return 0;
}
