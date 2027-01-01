class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums){
            if(!set.contains(num)){
                set.add(num);
            }
        }
        
        int maxC=1;
        for(int i=0;i<n;i++){
            int count=1;
            int num=nums[i];
            if(!set.contains(num-1)){
                while(set.contains(num+1)){
                    count++;
                    num++;
                }
                maxC=Math.max(maxC,count);
                    

            }
        }
        return maxC;
    }
        
}
