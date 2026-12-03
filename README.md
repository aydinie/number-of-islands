# Number of Islands

`'1'` = land, `'0'` = water. Count separate islands.
They connect only up/down/left/right. Diagonal does not count.

---

## The idea

1. Look at every cell, top-left to bottom-right.
2. Found a `'1'`? That is a new island. Counter +1. Then call `dfs` to turn that whole island into `'0'`.
3. Because each island becomes `'0'`, it is never counted twice.

---

## The 3 parts

**countIslands** = the loops. Fires `dfs` once per island, returns the counter.

**dfs(grid, r, c)** =
- out of the grid? stop.
- cell is not `'1'` (water or already sunk)? stop.
- otherwise: set cell to `'0'`, then repeat on up, down, left, right.

**copy + gridToString** = just for printing. `dfs` destroys the grid, so we copy it first to show the original shape.

---

## Tests

| # | What it shows | Answer |
|---|---|---|
| 1 | normal grid | 3 |
| 2 | all water | 0 |
| 3 | all land | 1 |
| 4 | diagonal only (not connected) | 3 |
| 5 | one row | 3 |
| 6 | one column | 3 |

---

## Run it

```
javac -encoding UTF-8 Islands.java
java Islands
```

Output: `3, 0, 1, 3, 3, 3`

---

## If asked

- **Why `'0'`?** Marks it as seen. No extra visited array needed.
- **Why no diagonal?** Only 4 `dfs` calls, not 8.
- **Time?** `O(rows * cols)` — each cell visited once.
- **Space?** `O(rows * cols)` — recursion depth.
