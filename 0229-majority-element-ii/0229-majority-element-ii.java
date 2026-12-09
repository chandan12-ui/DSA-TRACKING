class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        int maxFreq=nums.length/3;

        ArrayList<Integer> list=new ArrayList<>();

        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()>maxFreq){
                list.add(entry.getKey());
            }
        }

        return list;
        
    }
}