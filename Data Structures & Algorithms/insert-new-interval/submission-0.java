class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int[]> res=new ArrayList<>();
        int i = 0;
        int n = intervals.length;
        while (i < n && intervals[i][0] < newInterval[0]) {
            res.add(intervals[i]);
            i++;
        }
        res.add(newInterval);
        while (i < n) {
            res.add(intervals[i]);
            i++;
        }
        return clean(res);
    }

    private int[][] clean(ArrayList<int[]> r){
        ArrayList<int[]> out = new ArrayList<>();
        for (int[] it : r) {
            if (out.isEmpty() || out.get(out.size() - 1)[1] < it[0]) {
                out.add(new int[]{it[0], it[1]});
            } else {
                int[] last = out.get(out.size() - 1);
                last[1] = Math.max(last[1], it[1]);
            }
        }
        return out.toArray(new int[0][]);
    }
}
