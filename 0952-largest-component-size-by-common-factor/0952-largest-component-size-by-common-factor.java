class Solution {
    class DSU {
        int[] parent;
        int[] size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int pa = find(a);
            int pb = find(b);

            if (pa == pb) {
                return;
            }

            if (size[pa] < size[pb]) {
                int temp = pa;
                pa = pb;
                pb = temp;
            }

            parent[pb] = pa;
            size[pa] += size[pb];
        }
    }

    public int largestComponentSize(int[] nums) {
        int n = nums.length;

        DSU dsu = new DSU(n);

        Map<Integer, Integer> factorIndex = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int x = nums[i];

            for (int f = 2; f * f <= x; f++) {
                if (x % f == 0) {
                    if (factorIndex.containsKey(f)) {
                        dsu.union(i, factorIndex.get(f));
                    } else {
                        factorIndex.put(f, i);
                    }

                    while (x % f == 0) {
                        x /= f;
                    }
                }
            }

            if (x > 1) {
                if (factorIndex.containsKey(x)) {
                    dsu.union(i, factorIndex.get(x));
                } else {
                    factorIndex.put(x, i);
                }
            }
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, dsu.size[dsu.find(i)]);
        }

        return ans;
    }
}