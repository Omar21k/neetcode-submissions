class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] indices= new int[2];
        boolean found=false;
        int index1=0;
        int index2= numbers.length-1;
        while(index1<index2){
            int sum= numbers[index1]+numbers[index2];
            if(sum==target){
                break;
            }
            if(sum<target){
                index1+=1;
            }else{
                index2-=1;
            }
        }
        indices[0]= index1+1;
        indices[1]= index2+1;
        return indices;
    }
}
