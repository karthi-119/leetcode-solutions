class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character,Integer> have =new HashMap<>();
        HashMap<Character,Integer> need=new HashMap<>();
        int s=0;
        int e=0;
        for(int i=0;i<s1.length();i++){
            need.put(s1.charAt(i),need.getOrDefault(s1.charAt(i),0)+1);
        }
        while(e<s2.length()){
            if(!need.containsKey(s2.charAt(e))){
                have.clear();
                e++;
                s=e;
                continue;
            }
            have.put(s2.charAt(e),have.getOrDefault(s2.charAt(e),0)+1);
            while(need.get(s2.charAt(e))<have.get(s2.charAt(e))){
                have.put(s2.charAt(s),have.get(s2.charAt(s))-1);
                s++;
            }
            int l=e-s+1;
            if(s1.length()==l){
                return true;
            }
            e++;
        }
        return false;
    }
}