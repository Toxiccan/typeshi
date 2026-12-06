from collections import deque

class Solution:
    def orangesRotting(self, grid):
        m = len(grid)
        n = len(grid[0])
        fresh = 0
        q = deque()

        for i in range(m):
            for j in range(n):
                if grid[i][j] == 2:
                    q.append((i, j))
                elif grid[i][j] == 1:
                    fresh += 1

        if fresh == 0:
            return 0

        minutes, fresh = self.bfs(grid, q, fresh)

        if fresh > 0:
            return -1

        return minutes

    def bfs(self, grid, q, fresh):
        m = len(grid)
        n = len(grid[0])

        minutes = 0

        dr = [0, 0, -1, 1]
        dc = [-1, 1, 0, 0]

        while q and fresh > 0:
            size = len(q)
            rotted = False

            for _ in range(size):
                row, col = q.popleft()

                for neighbour in range(4):
                    nr = row + dr[neighbour]
                    nc = col + dc[neighbour]

                    if (0 <= nr < m and 0 <= nc < n
                            and grid[nr][nc] == 1):

                        grid[nr][nc] = 2
                        fresh -= 1
                        q.append((nr, nc))
                        rotted = True

            if rotted:
                minutes += 1

        return minutes, fresh