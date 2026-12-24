class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        if(s1.length()+s2.length() != s3.length()){
            return false;
        }

        return dp(0,0,0,s1,s2,s3, new HashMap<String,Boolean>());
    }

    private boolean dp(int i, int j, int k, String s1, String s2, String s3, Map<String,Boolean> map){

        if(k==s3.length()){
            return i==s1.length() && j==s2.length();
        } 
        String chachekey= i+"_"+j;
        if(map.containsKey(chachekey)){
            return map.get(chachekey);
        }
        if(i<s1.length() && s1.charAt(i)==s3.charAt(k)){
            if(dp(i+1, j, k+1, s1,s2,s3, map)) {
            return true;
            }
        }
        
        if(j<s2.length() && s2.charAt(j)==s3.charAt(k)){
            if(dp(i, j+1, k+1, s1,s2,s3, map)) {
                 return true;
            }
        }
        map.put(chachekey, false);
        return false;
        
    }
}
