#include "lab1_header.h"

int is_valid(int index)
{
    if (index >= 0 && index < MAX)
    {
        return 1;
    }
    return 0;
}