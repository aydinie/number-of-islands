import java.util.Arrays;

class Islands {

    // Grid içindeki ayrı adaların sayısını bulur.
    // '1' = kara, '0' = su
    static int countIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        int islandCount = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    // Daha önce görmediğimiz kara -> yeni bir ada
                    islandCount++;
                    dfs(grid, r, c);
                }
            }
        }

        return islandCount;
    }

    // (r, c) noktasından başlayıp adanın tamamını "batırır".
    // Karayı suya çeviriyoruz ki aynı adayı iki kere saymayalım.
    static void dfs(char[][] grid, int r, int c) {
        // Grid'in dışına çıktık mı?
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) {
            return;
        }
        // Su mu, yoksa zaten gezilmiş kara mı?
        if (grid[r][c] != '1') {
            return;
        }

        grid[r][c] = '0'; // gezildi olarak işaretle

        dfs(grid, r - 1, c); // yukarı
        dfs(grid, r + 1, c); // aşağı
        dfs(grid, r, c - 1); // sol
        dfs(grid, r, c + 1); // sağ
    }

    // Grid'i düzgün yazdırmak için küçük yardımcı
    static String gridToString(char[][] grid) {
        StringBuilder sb = new StringBuilder();
        for (char[] row : grid) {
            sb.append("  ").append(Arrays.toString(row)).append("\n");
        }
        return sb.toString();
    }

    // dfs grid'i değiştirdiği için test case'ler bozulmasın diye kopya alıyoruz
    static char[][] copy(char[][] grid) {
        char[][] result = new char[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            result[i] = grid[i].clone();
        }
        return result;
    }

    public static void main(String[] args) {

        // Test 1: klasik örnek
        char[][] t1 = {
                { '1', '1', '0', '0', '0' },
                { '1', '1', '0', '0', '0' },
                { '0', '0', '1', '0', '0' },
                { '0', '0', '0', '1', '1' }
        };
        char[][] t1copy = copy(t1);
        System.out.println("Test 1 - klasik grid:");
        System.out.print(gridToString(t1copy));
        System.out.println("Ada sayisi = " + countIslands(t1copy));
        System.out.println();

        // Test 2: tamamı su -> 0 ada
        char[][] t2 = {
                { '0', '0', '0' },
                { '0', '0', '0' }
        };
        char[][] t2copy = copy(t2);
        System.out.println("Test 2 - tamami su:");
        System.out.print(gridToString(t2copy));
        System.out.println("Ada sayisi = " + countIslands(t2copy));
        System.out.println();

        // Test 3: tamamı kara -> 1 ada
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

        // Test 4: sadece çapraz temas var -> çapraz bağlantı sayılmaz, 3 ada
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

        // Test 5: tek satır
        char[][] t5 = {
                { '1', '1', '0', '1', '0', '1', '1' }
        };
        char[][] t5copy = copy(t5);
        System.out.println("Test 5 - tek satir:");
        System.out.print(gridToString(t5copy));
        System.out.println("Ada sayisi = " + countIslands(t5copy));
        System.out.println();

        // Test 6: tek sütun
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
    }
}
