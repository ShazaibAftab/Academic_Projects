# Inventory Manager

A small C program that looks up the stock count for one of four locations and four products. The code is split into input, initialization, lookup, and validation modules.

## Run

From this folder, use GCC and Make (WSL on Windows):

```text
make
./inventory_manager
```

Enter a location and product index between 0 and 3. Invalid input is rejected. Use `make clean` to remove compiled files.
