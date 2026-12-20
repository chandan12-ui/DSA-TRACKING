class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        HashSet<Integer> set=new HashSet<>();
        ArrayList<Integer> list=new ArrayList<>();
        for(int i:nums1){
            set.add(i);
        }

        for(int i:nums2){
            if(set.contains(i)){
                list.add(i);
                set.remove(i);
            }
        }

        int[] array=new int[list.size()];

        for(int i=0;i<array.length;i++){
            array[i]=list.get(i);
        }

        return array;



    }
}