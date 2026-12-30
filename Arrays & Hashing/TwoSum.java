
class Solution {
    public int[] twoSum(int[] nums, int target) {
       int count[]=new int[2];
      int sum = Integer.MAX_VALUE;
       for(int i=0;i<nums.length-1;i++){
        for(int j=i+1;j<nums.length;j++){
            if(target==(nums[i]+nums[j])){
                if(sum>(i+j)){
                    sum=(i+j);
                    count[0]=i;
                    count[1]=j;
                }
            }
        }
       }
       return count; 
    }
}
