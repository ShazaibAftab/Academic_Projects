#include "lab1_header.h"

void initialize_inventory(int inventory[MAX][MAX]) {
    /* Row 0: Guelph */
    inventory[0][0] = 15;  /* Laptops */
    inventory[0][1] = 30;  /* Monitors */
    inventory[0][2] = 45;  /* Keyboards */
    inventory[0][3] = 100; /* Mice */

    /* Row 1: Kitchener */
    inventory[1][0] = 50;
    inventory[1][1] = 85;
    inventory[1][2] = 120;
    inventory[1][3] = 250;

    /* Row 2: Cambridge */
    inventory[2][0] = 22;
    inventory[2][1] = 40;
    inventory[2][2] = 60;
    inventory[2][3] = 110;

    /* Row 3: Waterloo */
    inventory[3][0] = 10;
    inventory[3][1] = 15;
    inventory[3][2] = 25;
    inventory[3][3] = 50;
}