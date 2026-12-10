class Solution {
    public int maxProduct(int[] nums) {

    int maxsubarray=Integer.MIN_VALUE;
        int prefix=1;
        int postfix=1;
        int n=nums.length;
        for(int i=0;i<n;i++){
            prefix*=nums[i];
            postfix*=nums[n-1-i];

            maxsubarray=Math.max(maxsubarray,Math.max(prefix,postfix));
            if(prefix==0){
                prefix=1;
            }
            if(postfix==0){
                postfix=1;
            }
        }
        return maxsubarray;
    }
}