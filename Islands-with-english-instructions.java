/*
 * NUMBER OF ISLANDS
 * '1' = land, '0' = water.
 * Connect only up/down/left/right. Diagonal does not count.
 * Method: DFS.  Time O(rows*cols), Space O(rows*cols).
 * Expected output: 3, 0, 1, 3, 3, 3
 */

// Needed for Arrays.toString. //
import java.util.Arrays;

// All code in Java must be inside a class.
class Islands {

    // Call without an object. Returns a whole number. Input is a 2D char table.
    static int countIslands(char[][] grid) {

        // No grid, or no rows -> 0 islands.
        // "||" = OR. If the left side is null, Java never reads the right side.
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int rows = grid.length;    // number of rows
        int cols = grid[0].length; // number of columns (length of the first row)
        int islandCount = 0;       // island counter, starts at 0

        // Outer loop: go through every row.  r = row number.
        for (int r = 0; r < rows; r++) {

            // Inner loop: go through every column.  c = column number.
            for (int c = 0; c < cols; c++) {

                // Land that is still '1' means we found a new island
                // (because every island found before was already sunk to '0').
                if (grid[r][c] == '1') {
                    islandCount++;   // add 1 to the counter (++ means +1)
                    dfs(grid, r, c); // sink this whole island starting from here
                }
            }
        }

        return islandCount; // final number of islands
    }

    // dfs: sinks one whole island starting at (r, c). void = returns nothing.
    static void dfs(char[][] grid, int r, int c) {

        // STOP 1: outside the grid? (above / below / left / right)
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) {
            return;
        }

        // STOP 2: water, or land we already sank? ("!=" = not equal)
        if (grid[r][c] != '1') {
            return;
        }

        // Sink it so it is marked as seen. This stops double counting.
        grid[r][c] = '0';

        // Repeat on the 4 neighbours. Only 4 -> diagonals do not count.
        dfs(grid, r - 1, c); // up
        dfs(grid, r + 1, c); // down
        dfs(grid, r, c - 1); // left
        dfs(grid, r, c + 1); // right
    }

    // Turns the grid into printable text, like [1, 1, 0] per line.
    static String gridToString(char[][] grid) {

        // StringBuilder = a String you can keep adding to (faster than +).
        StringBuilder sb = new StringBuilder();

        // for-each: go through every row (each row is a 1D array).
        for (char[] row : grid) {
            sb.append("  ").append(Arrays.toString(row)).append("\n");
        }

        return sb.toString(); // return the finished String
    }

    // dfs destroys the grid, so copy it first to print the original shape.
    static char[][] copy(char[][] grid) {

        // Same number of rows; columns are empty for now.
        char[][] result = new char[grid.length][];

        for (int i = 0; i < grid.length; i++) {
            // clone() = independent copy of row i.
            result[i] = grid[i].clone();
        }

        return result;
    }

    // START HERE.
    // public = callable from outside. static = no object. void = returns nothing.
    // String[] args = command-line arguments (not used here).
    public static void main(String[] args) {

        // TEST 1: classic example. Expected 3.
        // Each { ... } is one row.
        char[][] t1 = {
                { '1', '1', '0', '0', '0' },
                { '1', '1', '0', '0', '0' },
                { '0', '0', '1', '0', '0' },
                { '0', '0', '0', '1', '1' }
        };
        char[][] t1copy = copy(t1); // copy so t1 stays unchanged

        System.out.println("Test 1 - klasik grid:");
        // print (no "ln") = no extra newline; the grid text already has \n.
        System.out.print(gridToString(t1copy));
        // "+" glues text and number. 3 islands = 2x2 block + single 1 + pair 1.
        System.out.println("Ada sayisi = " + countIslands(t1copy));

        System.out.println(); // blank line between tests

        // TEST 2: all water. Expected 0.
        char[][] t2 = {
                { '0', '0', '0' },
                { '0', '0', '0' }
        };
        char[][] t2copy = copy(t2);
        System.out.println("Test 2 - tamami su:");
        System.out.print(gridToString(t2copy));
        System.out.println("Ada sayisi = " + countIslands(t2copy));
        System.out.println();

        // TEST 3: all land, all connected. Expected 1.
        char[][] t3 = {
                { '1', '1', '1' },
                { '1', '1', '1' },
                { '1', '1', '1' }
        };
        char[][] t3copy = copy(t3);
        System.out.println("Test 3 - tamami kara:");
        System.out.print(gridToString(t3copy));
        System.out.println("Ada sayisi = " + countIslands(t3copy));
        System.out.println();

        // TEST 4: only diagonal contact. DFS moves only 4 ways, so these are
        // 3 separate islands. Expected 3. (Best test to explain in the talk.)
        char[][] t4 = {
                { '1', '0', '0' },
                { '0', '1', '0' },
                { '0', '0', '1' }
        };
        char[][] t4copy = copy(t4);
        System.out.println("Test 4 - sadece capraz temas (bagli degil):");
        System.out.print(gridToString(t4copy));
        System.out.println("Ada sayisi = " + countIslands(t4copy));
        System.out.println();

        // TEST 5: one row. Groups "11", "1", "11". Expected 3.
        char[][] t5 = {
                { '1', '1', '0', '1', '0', '1', '1' }
        };
        char[][] t5copy = copy(t5);
        System.out.println("Test 5 - tek satir:");
        System.out.print(gridToString(t5copy));
        System.out.println("Ada sayisi = " + countIslands(t5copy));
        System.out.println();

        // TEST 6: one column. Groups "1", "11", "1". Expected 3.
        char[][] t6 = {
                { '1' },
                { '0' },
                { '1' },
                { '1' },
                { '0' },
                { '1' }
        };
        char[][] t6copy = copy(t6);
        System.out.println("Test 6 - tek sutun:");
        System.out.print(gridToString(t6copy));
        System.out.println("Ada sayisi = " + countIslands(t6copy));
        System.out.println();

        // ANSWERS IF ASKED:
        //  - Why '0'? marks the cell as seen, no extra visited array needed.
        //  - Why no diagonal? dfs has 4 calls, not 8.
        //  - Why copy()? dfs changes the grid but we print the original.
        //  - '1' vs "1"? '1' = char, "1" = String.
    }
}
