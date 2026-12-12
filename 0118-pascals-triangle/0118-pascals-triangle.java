class Solution {
    public List<List<Integer>> generate(int numRows) {
       List<List<Integer>> traingle= new ArrayList<>();
       for(int i=0; i<numRows; i++){
        List<Integer> raw= new ArrayList<>();
        int num=1;
        for(int j=0;j<=i;j++){
            raw.add(num);
            num=num*(i-j)/(j+1);
        }
        traingle.add(raw);
       }
       return traingle;
    }
}
