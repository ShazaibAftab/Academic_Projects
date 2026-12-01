#include "lab1_header.h"

void get_user_choice(int *row, int *col)
{
    printf("Enter location index (0–3): ");
    if (scanf("%d", row) != 1)
    {
        *row = -1;
        *col = -1;
        return;
    }

    printf("Enter product index (0–3): ");
    if (scanf("%d", col) != 1)
    {
        *col = -1;
    }
}