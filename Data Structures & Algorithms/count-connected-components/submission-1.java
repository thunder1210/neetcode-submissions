class Solution {

    private int count = 0;

    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(new ArrayList<>());
        }
        for(int[] arr : edges) {
            int a = arr[0];
            int b = arr[1];
            list.get(a).add(b);
            list.get(b).add(a);
        }
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;
            Queue<Integer> q = new LinkedList<>();
            q.offer(i);
            visited[i] = true;

            while (!q.isEmpty()) {
                int cur = q.poll();
                for (int num : list.get(cur)) {
                    if (!visited[num]) {
                        visited[num] = true;
                        q.offer(num);
                    }
                }              
            }
            count++;
        }
        return count;
    }
}
