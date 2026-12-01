#ifndef LAB1_HEADER_H
#define LAB1_HEADER_H

#include <stdio.h>

#define MAX 4

/* Data module */
void initialize_inventory(int inventory[MAX][MAX]);

/* Logic module */
int get_stock_count(int inventory[MAX][MAX], int row, int col);

/* Input module */
void get_user_choice(int *row, int *col);

/* Validation module */
int is_valid(int index);

#endif