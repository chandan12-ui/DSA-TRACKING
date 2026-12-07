class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer> list=new ArrayList<>();

        int top=0;
        int button=matrix.length-1;
        int left=0;
        int right=matrix[0].length-1;
        while(top<=button && left <= right){
            for(int i=left;i<=right;i++){
                list.add(matrix[top][i]);
            }
            top++;
            for(int i=top;i<=button;i++){
                list.add(matrix[i][right]);
            }
            right--;
            if(top<=button){
                for(int i=right;i>=left;i--){
                    list.add(matrix[button][i]);
                }
                button--;
            }
            
            
            if(left<=right){
                for(int i=button;i>=top;i--){
                    list.add(matrix[i][left]);
                }
                left++;
                
            }
            
            
            
        }
        return list;
    }
}