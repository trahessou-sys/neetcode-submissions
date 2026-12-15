class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        ArrayList<int[]> out=new ArrayList<>();
        for (int i=0;i<intervals.length;i++){
            if(out.isEmpty() || out.get(out.size()-1)[1]<intervals[i][0]){
                out.add(new int[]{intervals[i][0],intervals[i][1]});
            }else{
                int[] last = out.get(out.size() - 1);
                last[1] = Math.max(last[1], intervals[i][1]);
            }
        }
        return out.toArray(new int[0][]);
    }
}
