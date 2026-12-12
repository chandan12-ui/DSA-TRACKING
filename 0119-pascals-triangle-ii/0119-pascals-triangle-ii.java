class Solution {
    public List<Integer> getRow(int rowIndex) {
       List<Integer> result = new ArrayList<>();
        int num = 1;

        for (int j = 0; j <= rowIndex; j++) {
            result.add(num);
        
            num = (int)((long)num * (rowIndex - j) / (j + 1));
        }

        return result;
    }
}