# Grid içindeki ayrı adaların sayısını bulur.
# '1' = kara, '0' = su
def count_islands(grid):
    if grid is None or len(grid) == 0:
        return 0

    rows = len(grid)
    cols = len(grid[0])
    island_count = 0

    for r in range(rows):
        for c in range(cols):
            if grid[r][c] == '1':
                # Daha önce görmediğimiz kara -> yeni bir ada
                island_count += 1
                dfs(grid, r, c)

    return island_count


# (r, c) noktasından başlayıp adanın tamamını "batırır".
# Karayı suya çeviriyoruz ki aynı adayı iki kere saymayalım.
def dfs(grid, r, c):
    # Grid'in dışına çıktık mı?
    if r < 0 or r >= len(grid) or c < 0 or c >= len(grid[0]):
        return
    # Su mu, yoksa zaten gezilmiş kara mı?
    if grid[r][c] != '1':
        return

    grid[r][c] = '0'  # gezildi olarak işaretle

    dfs(grid, r - 1, c)  # yukarı
    dfs(grid, r + 1, c)  # aşağı
    dfs(grid, r, c - 1)  # sol
    dfs(grid, r, c + 1)  # sağ


# Grid'i düzgün yazdırmak için küçük yardımcı
def grid_to_string(grid):
    lines = []
    for row in grid:
        lines.append("  " + str(row))
    return "\n".join(lines) + "\n"


# dfs grid'i değiştirdiği için test case'ler bozulmasın diye kopya alıyoruz
def copy_grid(grid):
    result = []
    for row in grid:
        result.append(list(row))
    return result


def main():
    # Test 1: klasik örnek
    t1 = [
        ['1', '1', '0', '0', '0'],
        ['1', '1', '0', '0', '0'],
        ['0', '0', '1', '0', '0'],
        ['0', '0', '0', '1', '1']
    ]
    t1copy = copy_grid(t1)
    print("Test 1 - klasik grid:")
    print(grid_to_string(t1copy), end="")
    print("Ada sayisi = " + str(count_islands(t1copy)))
    print()

    # Test 2: tamamı su -> 0 ada
    t2 = [
        ['0', '0', '0'],
        ['0', '0', '0']
    ]
    t2copy = copy_grid(t2)
    print("Test 2 - tamami su:")
    print(grid_to_string(t2copy), end="")
    print("Ada sayisi = " + str(count_islands(t2copy)))
    print()

    # Test 3: tamamı kara -> 1 ada
    t3 = [
        ['1', '1', '1'],
        ['1', '1', '1'],
        ['1', '1', '1']
    ]
    t3copy = copy_grid(t3)
    print("Test 3 - tamami kara:")
    print(grid_to_string(t3copy), end="")
    print("Ada sayisi = " + str(count_islands(t3copy)))
    print()

    # Test 4: sadece çapraz temas var -> çapraz bağlantı sayılmaz, 3 ada
    t4 = [
        ['1', '0', '0'],
        ['0', '1', '0'],
        ['0', '0', '1']
    ]
    t4copy = copy_grid(t4)
    print("Test 4 - sadece capraz temas (bagli degil):")
    print(grid_to_string(t4copy), end="")
    print("Ada sayisi = " + str(count_islands(t4copy)))
    print()

    # Test 5: tek satır
    t5 = [
        ['1', '1', '0', '1', '0', '1', '1']
    ]
    t5copy = copy_grid(t5)
    print("Test 5 - tek satir:")
    print(grid_to_string(t5copy), end="")
    print("Ada sayisi = " + str(count_islands(t5copy)))
    print()

    # Test 6: tek sütun
    t6 = [
        ['1'],
        ['0'],
        ['1'],
        ['1'],
        ['0'],
        ['1']
    ]
    t6copy = copy_grid(t6)
    print("Test 6 - tek sutun:")
    print(grid_to_string(t6copy), end="")
    print("Ada sayisi = " + str(count_islands(t6copy)))
    print()


if __name__ == "__main__":
    main()
