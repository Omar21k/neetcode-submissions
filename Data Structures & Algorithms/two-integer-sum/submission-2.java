class Solution {
    public int[] twoSum(int[] nums, int target) {
    HashMap<Integer,Integer> map= new HashMap<>();
    for(int i=0;i<nums.length;i++){
        map.put(nums[i],i);
    }
    for(int i=0; i<nums.length;i++){
        Integer needed= target-nums[i];
        if(map.containsKey(needed)&& map.get(needed)!=i){
            int result[]={i,map.get(needed)};
            return result;
        }
    }
    return new int[0];
}

}
