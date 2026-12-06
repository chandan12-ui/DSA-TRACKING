class Solution {
    public void rotate(int[] nums, int k) {

        k=k%nums.length;
        int n=nums.length;
        int arrayIndex=0;
        
        int[]array=new int[n];
        for(int i=n-k;i<n;i++){
            array[arrayIndex++]=nums[i];
        }

        for(int i=0;i<n-k;i++){
            array[arrayIndex++]=nums[i];
        }
        
        
         for (int i = 0; i < n; i++) {
            nums[i] = array[i];
        }
    }
}