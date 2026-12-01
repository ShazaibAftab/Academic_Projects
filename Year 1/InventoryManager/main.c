#include "lab1_header.h"

int main() {
    int inventory[MAX][MAX];
    int row_idx, col_idx;
    int stock_value;

    // Initialize data 
    initialize_inventory(inventory);

    // Get user input 
    get_user_choice(&row_idx, &col_idx);

    // Validate indices 
    if (is_valid(row_idx) && is_valid(col_idx)) {
        // Get and display stock if valid 
        stock_value = get_stock_count(inventory, row_idx, col_idx);
        printf("\nThe stock count for Location %d, Product %d is: %d\n", 
                row_idx, col_idx, stock_value);
    } else {
        printf("\nError: Invalid index entered. Please use values between 0 and %d.\n", MAX - 1);
    }

    return 0;
}