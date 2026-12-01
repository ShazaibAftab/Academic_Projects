# Expression Trees and Job Scheduler

Two C programs: a postfix expression tree with traversals and evaluation, and a max-heap job scheduler.

## Run

Use Clang and Make (WSL on Windows). From this folder:

```text
make
./A2Tree calculate "2 3 + 4 *"
./A2Heap jobs.txt
```

A2Tree accepts `preorder`, `inorder`, `levelorder`, or `calculate`, followed by a quoted postfix expression. Variable assignments can be supplied as another argument, for example `"x1=2;x2=3"`.

Create a scheduler command file with `INSERT job1 50`, `PEEK`, and `REMOVE` on separate lines. Job IDs have 1-8 letters/digits; priorities range from 0 to 99. The heap holds up to 100 jobs. Malformed commands are ignored. Use `make clean` to remove build files.
