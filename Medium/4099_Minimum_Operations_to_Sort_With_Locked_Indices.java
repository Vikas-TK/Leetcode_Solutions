
class Solution {
    int n;
    int[] tree;

    void update(int node, int st, int end, int idx) {
        if (st == end) {
            tree[node]++;
            return;
        }

        int mid = (st + end) / 2;

        if (idx <= mid) {
            update(2 * node, st, mid, idx);
        } else {
            update(2 * node + 1, mid + 1, end, idx);
        }

        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    int query(int node, int st, int end, int l, int r) {
        if (r < st || end < l) return 0;

        if (l <= st && end <= r) {
            return tree[node];
        }

        int mid = (st + end) / 2;

        int left = query(2 * node, st, mid, l, r);
        int right = query(2 * node + 1, mid + 1, end, l, r);

        return left + right;
    }

    public int minOperations(int[] a, int[] l, int k) {
        n = a.length;
        tree = new int[4 * n];

        long mx = 0;

        // Count inversions
        for (int i = n - 1; i >= 0; i--) {
            int x = a[i];

            mx += query(1, 1, n, 1, x - 1);
            update(1, 1, n, x);
        }

        // Count necessary unlocks
        int un = 0;
        int val = 0;

        for (int i = 0; i < n; i++) {
            val = Math.max(val, a[i]);

            if (l[i] == 1 &&
                (a[i] != i + 1 || val > i + 1)) {
                un++;
            }
        }

        if (un > k) return -1;

        return (int)(mx + un);
    }
}
