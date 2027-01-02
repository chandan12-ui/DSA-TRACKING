class Solution {
    public int maxProduct(int[] nums) {

    int maxproduct=Integer.MIN_VALUE;
    int prefix=1;
    int postfix=1;
    for(int i=0;i<nums.length;i++){
        prefix*=nums[i];
        postfix*=nums[nums.length-1-i];

        maxproduct=Math.max(maxproduct,Math.max(prefix,postfix));

        if(prefix==0){
            prefix=1;
        }

        if(postfix==0){
            postfix=1;
        }


    }

    return maxproduct;

    }
}