class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        HashMap<Integer, Integer> occu = new HashMap<>();
        ArrayList<Integer> temp = new ArrayList<>();

        for (int x : nums) {
            if (!occu.containsKey(x)) {
                temp.add(x);                 
            }
            occu.put(x, occu.getOrDefault(x, 0) + 1);
        }
        List<List<Integer>> r = new ArrayList<>();
        List<Integer> actu = new LinkedList<>();
        HashMap<Integer, Integer> occu_acc=new HashMap<>();

        dp(temp,0,occu,r,actu,occu_acc);
        return r;
    }

    private void dp(List<Integer> nums, int idx,HashMap<Integer, Integer> occu_n, List<List<Integer>> r, List<Integer> actu, HashMap<Integer, Integer> occu_ac){
        r.add(new ArrayList<Integer>(actu));
        if(idx>=nums.size()){return;}

        int dep =((!occu_ac.containsKey(nums.get(idx))) || occu_ac.get(nums.get(idx))<occu_n.get(nums.get(idx)))? idx : idx+1;
        for(int i=dep;i<nums.size();i++){
            actu.add(nums.get(i));
            if(occu_ac.containsKey(nums.get(i))){
                occu_ac.put(nums.get(i),occu_ac.get(nums.get(i))+1);
            }else{
                occu_ac.put(nums.get(i),1);
            }
            dp(nums,i,occu_n,r,actu,occu_ac);
            int g=actu.removeLast();
            occu_ac.put(g,occu_ac.get(g)-1);
        }
    }
}
