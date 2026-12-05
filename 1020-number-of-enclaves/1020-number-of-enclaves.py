class Solution(object):
    def numEnclaves(self, grid):
        m = len(grid)
        n = len(grid[0])

        visited = [[False] * n for _ in range(m)]

        for i in range(m):
            if grid[i][0] == 1 and not visited[i][0]:
                self.dfs(grid, visited, i, 0)

            if grid[i][n-1] == 1 and not visited[i][n-1]:
                self.dfs(grid, visited, i, n-1)

        for j in range(n):
            if grid[0][j] == 1 and not visited[0][j]:
                self.dfs(grid, visited, 0, j)

            if grid[m-1][j] == 1 and not visited[m-1][j]:
                self.dfs(grid, visited, m-1, j)

        count = 0

        for i in range(m):
            for j in range(n):
                if grid[i][j] == 1 and not visited[i][j]:
                    count += 1

        return count

    def dfs(self, grid, visited, row, col):
        m = len(grid)
        n = len(grid[0])

        visited[row][col] = True

        dr = [0, 0, -1, 1]
        dc = [1, -1, 0, 0]

        for k in range(4):
            nr = row + dr[k]
            nc = col + dc[k]

            if (0 <= nr < m and 0 <= nc < n
                and grid[nr][nc] == 1
                and not visited[nr][nc]):

                self.dfs(grid, visited, nr, nc)
        