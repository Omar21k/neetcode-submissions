class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        TreeMap<Integer, ArrayList<Integer>> sorted = new TreeMap<>();
        HashMap<Integer,Integer> freq = new HashMap<>();
        for(int i=0; i<nums.length;i++){
            if(!freq.containsKey(nums[i])){
                freq.put(nums[i],1);
            }else{
                freq.put(nums[i],freq.get(nums[i])+1);
            }
        }
        for(Integer num: freq.keySet()){
         int freqs= freq.get(num);
         if(!sorted.containsKey(freqs)){
            sorted.put(freqs, new ArrayList<>());
         }
         sorted.get(freqs).add(num);
        }
        int[] finalList= new int[k];
        int counter=0;
        while(counter!=k){
            int biggestKey = sorted.lastKey();
            ArrayList<Integer> biggest= sorted.get(biggestKey);
            sorted.remove(biggestKey);
            for(int i=0;i<biggest.size();i++){
            finalList[counter]=biggest.get(i);
            counter++;
            }
        }
        return finalList;

    }

}
