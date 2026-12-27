class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        Map<Integer,Integer>map = new HashMap<>();
        for(int value:nums){
            map.put(value,map.getOrDefault(value,0)+1);
            if(map.get(value)>n/2 ){
                return value;
            }
        }
        return -1;
        
    }
}