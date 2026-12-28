class Solution {
    public boolean isPalindrome(String s) {
        String cleanS="";
        char[] s2= (s.toLowerCase()).toCharArray();
        for(int i=0;i<s2.length;i++){
            if(Character.isLetter(s2[i])||Character.isDigit(s2[i])){
                cleanS+=s2[i];
            }
        }
        int index=0;
        int index2=cleanS.length()-1;
        while(index2>index){
            if(!(cleanS.substring(index,index+1).equals(cleanS.substring(index2,index2+1)))){
                return false;
            }
            index++;
            index2--;
        }
        return true;
    }
}
