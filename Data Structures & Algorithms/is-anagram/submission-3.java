class Solution {
    public boolean isAnagram(String s, String t) {
    if(s.length()!=t.length()){
        return false;
    }
    HashMap <String, Integer>  s1= new HashMap<>();
    HashMap <String, Integer>  s2= new HashMap<>();
    for(int i=0;i<s.length();i++){
        String charc1=s.substring(i,i+1);
        if(s1.containsKey(charc1)){
        s1.put(charc1,s1.get(charc1)+1);
        }else{
        s1.put(charc1,1);
        }
        String charc2=t.substring(i,i+1);
        if(s2.containsKey(charc2)){
        s2.put(charc2,s2.get(charc2)+1);
        }else{
        s2.put(charc2,1);
        }
    }

    return s1.equals(s2);
    

}
}