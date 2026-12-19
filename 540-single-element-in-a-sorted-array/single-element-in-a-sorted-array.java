import java.util.*;
class Solution {
    public int singleNonDuplicate(int[] nums) {
        Hashtable<Integer, Integer> ap=new Hashtable<>();
        int uniqueNum=0;
        for(int i=0; i<nums.length; i++){
            ap.put(nums[i], ap.getOrDefault(nums[i], 0)+1);
        }

        for(int x:ap.keySet()){
            if(ap.get(x)==1){
                uniqueNum=x;
            }
        }
        return uniqueNum;
    }
}