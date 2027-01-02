class Solution {
    public void sortColors(int[] nums){
    //    int index0=0;
    //    int index1=0;
    //    int index2=0;
    //    for(int i=0;i<nums.length;i++){
    //     if(nums[i]==0){
    //         index0++;
    //     }
    //     else if(nums[i]==1){
    //         index1++;
    //     }
    //     else{
    //         index2++;
    //     }
    //    }
    //    int index=0;
    //    for(int i=1;i<=index0;i++){
    //        nums[index++]=0;
    //    }
    //    for(int i=1;i<=index1;i++){
    //        nums[index++]=1;
    //    }
    //    for(int i=1;i<=index2;i++){
    //        nums[index++]=2;
    //    }

    HashMap<Integer,Integer> map=new HashMap<>();

    for(int i=0;i<nums.length;i++){
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);

    }
    int index=0;
    for(Map.Entry<Integer,Integer> entry:map.entrySet()){

        int freq=entry.getValue();

        for(int i=1;i<=freq;i++){
            nums[index++]=entry.getKey();
        }

    }
       
    }
}