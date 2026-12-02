
class Solution:
    def smallestStringWithSwaps(self, s: str, pairs: list[list[int]]) -> str:
        n = len(s)
        p = list(range(n))
        r = [0] * n

        def find(x):
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        def union(x, y):
            px = find(x)
            py = find(y)

            if px == py:
                return

            if r[px] < r[py]:
                px, py = py, px

            p[py] = px

            if r[px] == r[py]:
                r[px] += 1

        for a, b in pairs:
            union(a, b)

        ch = {}
        ind = {}

        for i in range(n):
            root = find(i)

            if root not in ch:
                ch[root] = []
                ind[root] = []

            ch[root].append(s[i])
            ind[root].append(i)

        arr = list(s)

        for root in ch:
            chh = sorted(ch[root])
            indd = sorted(ind[root])

            for i in range(len(chh)):
                arr[indd[i]] = chh[i]

        return ''.join(arr)
