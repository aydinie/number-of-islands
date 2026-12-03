# Number of Islands

Simple notes for the presentation.

---

## What the program does

Count how many separate islands are in a grid.

- `'1'` = land
- `'0'` = water
- Islands connect only **up / down / left / right**
- Diagonal touching does **not** count

Method: **DFS** (Depth-First Search)

---

## Files

| File | What it is |
|---|---|
| `Islands.java` | The program, with a comment on every line |
| `README.md` | These notes |

---

## How to run

```
javac -encoding UTF-8 Islands.java
java Islands
```

Expected output: **3, 0, 1, 3, 3, 3**

<details>
<summary>Full expected output (click to open)</summary>

```
Test 1 - klasik grid:
  [1, 1, 0, 0, 0]
  [1, 1, 0, 0, 0]
  [0, 0, 1, 0, 0]
  [0, 0, 0, 1, 1]
Ada sayisi = 3

Test 2 - tamami su:
  [0, 0, 0]
  [0, 0, 0]
Ada sayisi = 0

Test 3 - tamami kara:
  [1, 1, 1]
  [1, 1, 1]
  [1, 1, 1]
Ada sayisi = 1

Test 4 - sadece capraz temas (bagli degil):
  [1, 0, 0]
  [0, 1, 0]
  [0, 0, 1]
Ada sayisi = 3

Test 5 - tek satir:
  [1, 1, 0, 1, 0, 1, 1]
Ada sayisi = 3

Test 6 - tek sutun:
  [1]
  [0]
  [1]
  [1]
  [0]
  [1]
Ada sayisi = 3
```

</details>

---

## The idea (3 steps)

1. Walk through every cell, top-left to bottom-right.
2. When you find a `'1'` that is still there, it is a **new island**:
   - add 1 to the counter
   - call `dfs` to sink that whole island to `'0'`
3. Because every island is turned to `'0'` when found,
   no island can ever be counted twice.

---

## The 4 functions

| Function | What it does |
|---|---|
| `countIslands(grid)` | Finds islands, counts them, returns the total |
| `dfs(grid, r, c)` | Sinks one whole island starting at one cell |
| `gridToString(grid)` | Turns the grid into printable text |
| `copy(grid)` | Makes a copy so the original grid stays intact for printing |

---

## The 2 stop conditions in `dfs`

1. **Outside the grid?** `r` or `c` is out of range -> stop.
2. **Water or already sunk?** cell is not `'1'` -> stop.

Without these, the recursion never ends and the program crashes.

---

## Tests

| Test | Grid | Expected | Why |
|---|---|---|---|
| 1 | 4x5 classic | **3** | 2x2 block + single `1` + pair `1` |
| 2 | all water | **0** | no land |
| 3 | all land | **1** | everything connected |
| 4 | diagonal only | **3** | only 4 directions, so diagonal cells are separate |
| 5 | single row | **3** | groups: `11`, `1`, `11` |
| 6 | single column | **3** | groups: `1`, `11`, `1` |

---

## Complexity

| | Value | Why |
|---|---|---|
| Time | `O(rows x cols)` | each cell is visited at most once |
| Space | `O(rows x cols)` | recursion depth of `dfs` |

---

## If the teacher asks

**Why set land to `'0'`?**
It marks the cell as "already seen", so no separate visited array is needed.

**Why do diagonals not count?**
`dfs` only makes 4 calls (up/down/left/right), not 8.

**Why is `copy()` needed?**
`dfs` changes the grid, but we want to print the original shape.

**`'1'` vs `"1"`?**
`'1'` is a `char` (one character). `"1"` is a `String` (text).

**Why not use a `visited` array instead?**
We are allowed to change the grid here, so marking it to `'0'` is enough and saves memory.
