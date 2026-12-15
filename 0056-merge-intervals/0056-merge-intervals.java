class Solution {
    public int[][] merge(int[][] intervals) {

        if(intervals == null || intervals.length == 0){
            return new int[0][];
        }
        
        int n = intervals.length;

        List<int[]> result = new ArrayList<>();

        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        int[] current = intervals[0];

        for(int i=1; i<n; i++){

            int[] next = intervals[i];

            if(next[0] <= current[1]){
                current[1] = Math.max(current[1], next[1]);
            }

            else{
                result.add(current);
                current = next;
            } 
        }

        result.add(current);

        return result.toArray(new int[result.size()][]);
    }
}