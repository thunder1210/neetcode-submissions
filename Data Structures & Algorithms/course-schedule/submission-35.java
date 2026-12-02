class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> list = new ArrayList<>();
        
        int[] table = new int[numCourses];
        int takenCount = 0;

        for (int i = 0; i < numCourses; i++) {
            list.add(new ArrayList<>());
        }

        for (int[] arr : prerequisites) {
            int course = arr[0];
            int preCourse = arr[1];
            list.get(preCourse).add(course);

            table[course]++;         
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (table[i] == 0) q.offer(i);
        }
        while (!q.isEmpty()) {
            int course = q.poll();
            takenCount++;
            if (table[course] <= 0) {
                for (int cur :list.get(course)) {
                    table[cur]--;
                    if (table[cur] == 0) q.offer(cur);
                }
            }
        }
        return takenCount == numCourses;        
    }
}
