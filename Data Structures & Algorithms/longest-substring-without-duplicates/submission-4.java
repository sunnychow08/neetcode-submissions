class Solution {
    public int lengthOfLongestSubstring(String s) {
       HashMap<Character, Integer> count= new HashMap<>();
       int l=0;
       int res=0;
       for(int i=0;i<s.length();i++){
           count.put(s.charAt(i),count.getOrDefault(s.charAt(i),0)+1);
       
       while(count.get(s.charAt(i))>1){
          char out=s.charAt(l);
          count.put(out,count.get(out)-1);
          l++;
       }
       res=Math.max(res,i-l+1);
       }
       return res;
    }
}
