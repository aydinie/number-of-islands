# Number of Islands

Eshgham look, we made a code that solves the game of "number of islands". it sees a table of numbers that is made of either `'1'` or `'0'`.

`'1'` = land, `'0'` = water.

an example of a table:

                 |1|1|0|0|0|
                 |1|1|0|0|0|
                 |0|0|1|0|0|
                 |0|0|0|1|1|

in this table there are 3 groups of 1's so that means there is 3 islands in this test. our code counts this and gives us the resault `'3'`.
They connect only up/down/left/right. Diagonal does not count.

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

## If teacher asked

- **Why `'0'`?** Marks it as seen. No extra visited array needed.
- **Why no diagonal?** Only 4 `dfs` calls, not 8.
- **Time?** `O(rows * cols)` — each cell visited once.
- **Space?** `O(rows * cols)` — recursion depth.
