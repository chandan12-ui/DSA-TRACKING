class Solution {
    public int[] rearrangeArray(int[] nums) {

        ArrayList<Integer> nagative=new ArrayList<Integer>();
        ArrayList<Integer> possitive=new ArrayList<Integer>();

        int[] total=new int[nums.length];

        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                possitive.add(nums[i]);
            }
            else{
                nagative.add(nums[i]);
            }

        }
        int possitiveIndex=0;
        int nagativeIndex=0;
        for(int i=0;i<total.length;i++){

            if(i%2==0){
                total[i]=possitive.get(possitiveIndex++);
            }
            else{
                total[i]=nagative.get(nagativeIndex++);
            }

        }
        return total;
        
    }
}