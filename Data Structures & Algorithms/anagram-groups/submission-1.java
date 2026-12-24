class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,ArrayList<Integer>> sorted = new HashMap<>();
        List<List<String>> groups= new ArrayList<>();

        for(int i=0;i<strs.length;i++){
            String str= strs[i];
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sortedStr = new String(chars);
            if(sorted.containsKey(sortedStr)){
                sorted.get(sortedStr).add(i);
            }else{
            sorted.put(sortedStr, new ArrayList<>());
            sorted.get(sortedStr).add(i);
            }
        }
        for(String key : sorted.keySet()){
            ArrayList<String> finalL = new ArrayList<>();
            ArrayList <Integer> indices= sorted.get(key);
            for(int i=0; i<indices.size();i++){
                finalL.add(strs[indices.get(i)]);
            }
            groups.add(finalL);
        }
        return groups;
    }
}
