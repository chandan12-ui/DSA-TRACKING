class Solution {
    public void rotate(int[][] matrix) {

        int arrayrow=matrix.length;
        int arraycol=matrix[0].length;
        int col=matrix[0].length-1;

        int[][] array=new int[arrayrow][arraycol];

        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                array[j][col]=matrix[i][j];
            }
            col--;
        }

        for(int i=0;i<array.length;i++){
            for(int j=0;j<array[i].length;j++){
                matrix[i][j]=array[i][j];
            }
            
        }
        
    }
}