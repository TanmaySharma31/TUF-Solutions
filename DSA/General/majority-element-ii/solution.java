class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
        int n=nums.length;
        Map<Integer,Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
            if(map.get(num) > n/3 && !list.contains(num)) {
                list.add(num);
            }
        }
        return list;
        
    }
}