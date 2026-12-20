class Solution {
    public int[] rearrangeArray(int[] nums) {

        ArrayList<Integer> possitive=new ArrayList<>();
        ArrayList<Integer> negative=new ArrayList<>();

        for(int i=0;i<nums.length;i++){

          if(nums[i]>0){
            possitive.add(nums[i]);
          }
          else{
            negative.add(nums[i]);
          }

        }

        int posIndex=0;
        int negIndex=0;

        for(int i=0;i<nums.length;i++){
            if(i%2==0){
                nums[i]=possitive.get(posIndex++);
            }
            else{
                nums[i]=negative.get(negIndex++);
            }
        }
        return nums;



        
    }
}