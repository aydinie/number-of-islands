/*
 * ============================================================================
 *  NUMBER OF ISLANDS
 * ============================================================================
 *  '1' = land
 *  '0' = water
 *
 *  Islands connect only in 4 directions:
 *      up / down / left / right
 *
 *  Diagonal touching does NOT count as connected.
 *
 *  Method: DFS (Depth-First Search)
 * ----------------------------------------------------------------------------
 *  Time  = O(rows x cols)   -> every cell is visited once
 *  Space = O(rows x cols)   -> from the recursion depth of dfs
 * ----------------------------------------------------------------------------
 *  How to run:
 *      javac -encoding UTF-8 Islands.java
 *      java Islands
 *
 *  Expected output: 3, 0, 1, 3, 3, 3
 * ============================================================================
 */

// Needed for Arrays.toString (printing an array).
import java.util.Arrays;

// All code in Java must be inside a class.
class Islands {

    // ========================================================================
    // countIslands
    // Returns the number of separate islands in the grid.
    //
    //   static   = call it without making an object (no "new")
    //   int      = returns a whole number
    //   char[][] = input is a 2D table of characters
    // ========================================================================
    static int countIslands(char[][] grid) {

        // If the grid does not exist (null) or has no rows (empty),
        // there are no islands. Return 0.
        //
        // "||" means OR. Java checks the left side first; if it is null,
        // it never touches the right side (that is why this line is safe).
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

    // ========================================================================
    // dfs
    // Sinks one whole island starting at (r, c).
    // It changes land '1' into water '0', so we never count it again.
    //
    //   void = returns nothing, it only does work
    // ========================================================================
    static void dfs(char[][] grid, int r, int c) {

        // STOP 1: are we outside the grid?
        //   r < 0                -> above the first row
        //   r >= grid.length     -> below the last row
        //   c < 0                -> left of the first column
        //   c >= grid[0].length  -> right of the last column
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) {
            return;
        }

        // STOP 2: is this cell water, or land we already sank?
        // ("!=" means not equal)
        if (grid[r][c] != '1') {
            return;
        }

        // This cell is land. Sink it to mark it as visited.
        // This is the most important line: it stops double counting.
        grid[r][c] = '0';

        // Now do the same for the 4 neighbours (recursion = the call repeats itself):
        dfs(grid, r - 1, c); // up
        dfs(grid, r + 1, c); // down
        dfs(grid, r, c - 1); // left
        dfs(grid, r, c + 1); // right
        // Only 4 calls -> that is why diagonals do not count.
    }

    // ========================================================================
    // gridToString
    // Turns the grid into a String so it prints nicely, like:
    //   [1, 1, 0]
    // ========================================================================
    static String gridToString(char[][] grid) {

        // StringBuilder is a String you can keep adding to.
        // Normal Strings in Java cannot be changed, so we use this instead (faster).
        StringBuilder sb = new StringBuilder();

        // for-each loop: take every row of the grid.
        // Each "row" is itself a 1D array.
        for (char[] row : grid) {
            // Add to the String: 2 spaces + the row + a new line.
            sb.append("  ").append(Arrays.toString(row)).append("\n");
        }

        return sb.toString(); // return the finished String
    }

    // ========================================================================
    // copy
    // dfs changes the grid (everything becomes '0').
    // So we make a copy first, to keep the original shape for printing.
    // ========================================================================
    static char[][] copy(char[][] grid) {

        // New array with the same number of rows.
        // Columns are empty for now ([]) and filled below.
        char[][] result = new char[grid.length][];

        for (int i = 0; i < grid.length; i++) {
            // clone() makes an independent copy of row i,
            // so changing the copy does not change the original.
            result[i] = grid[i].clone();
        }

        return result;
    }

    // ========================================================================
    // main
    // Where the program starts.
    //
    //   public        = can be called from outside the class
    //   static        = no object needed
    //   void          = returns nothing
    //   String[] args = command-line arguments (not used here)
    // ========================================================================
    public static void main(String[] args) {

        // ====================================================================
        // TEST 1: classic example   (expected: 3 islands)
        // ====================================================================
        // Each { ... } inside is one row of the table.
        char[][] t1 = {
                { '1', '1', '0', '0', '0' },
                { '1', '1', '0', '0', '0' },
                { '0', '0', '1', '0', '0' },
                { '0', '0', '0', '1', '1' }
        };
        char[][] t1copy = copy(t1); // work on a copy so t1 stays unchanged

        // println = print and move to the next line
        System.out.println("Test 1 - klasik grid:");

        // print = print without adding a new line
        // (the grid String already ends with \n)
        System.out.print(gridToString(t1copy));

        // "+" glues text and a number together.
        // The 3 islands are:
        //   a 2x2 block in the top-left,
        //   a single '1' in the middle,
        //   a pair of '1' in the bottom-right.
        System.out.println("Ada sayisi = " + countIslands(t1copy));

        System.out.println(); // empty line between tests

        // ====================================================================
        // TEST 2: all water -> no islands   (expected: 0)
        // ====================================================================
        char[][] t2 = {
                { '0', '0', '0' },
                { '0', '0', '0' }
        };
        char[][] t2copy = copy(t2);
        System.out.println("Test 2 - tamami su:");
        System.out.print(gridToString(t2copy));
        System.out.println("Ada sayisi = " + countIslands(t2copy));
        System.out.println();

        // ====================================================================
        // TEST 3: all land -> all connected, so 1 island   (expected: 1)
        // ====================================================================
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

        // ====================================================================
        // TEST 4: only diagonal contact
        //   dfs moves only up/down/left/right, so these 3 cells are NOT connected
        //   and are counted separately.   (expected: 3)
        //   This is the most important test to explain in a presentation.
        // ====================================================================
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

        // ====================================================================
        // TEST 5: single row (edge case)
        //   1 1 0 1 0 1 1  ->  groups: "11", "1", "11"   (expected: 3)
        // ====================================================================
        char[][] t5 = {
                { '1', '1', '0', '1', '0', '1', '1' }
        };
        char[][] t5copy = copy(t5);
        System.out.println("Test 5 - tek satir:");
        System.out.print(gridToString(t5copy));
        System.out.println("Ada sayisi = " + countIslands(t5copy));
        System.out.println();

        // ====================================================================
        // TEST 6: single column (edge case)
        //   1, 0, 1, 1, 0, 1  ->  groups: "1", "11", "1"   (expected: 3)
        // ====================================================================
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

        // ====================================================================
        // QUICK ANSWERS IF THE TEACHER ASKS:
        //
        //  1) Why set it to '0'?
        //     It marks the cell as "already seen",
        //     so we do not need a separate visited array.
        //
        //  2) Why do diagonals not count?
        //     dfs only has 4 calls, not 8.
        //
        //  3) Why copy()?
        //     dfs changes the grid, but we want to print the original shape.
        //
        //  4) '1' vs "1"?
        //     '1' is a char (one character), "1" is a String (text).
        // ====================================================================
    }
}
