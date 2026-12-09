class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
     int[] result=new int[2];
        HashSet<Integer> set=new HashSet<>();
        int sum=0;
        int n=grid.length;
        
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){

                if(set.contains(grid[i][j])){
                    result[0]=grid[i][j];
                }
                else{
                set.add(grid[i][j]);
                sum+=grid[i][j];
                }
            }
        }
         int totalElement=n*n;
         int totalsum=totalElement*(totalElement+1)/2;

         int missing=totalsum-sum;
         result[1]=missing;

         return  result;



    }
}