class Solution {
    public int numDecodings(String s) {

        Map<Integer, Integer> map = new HashMap<>();
        map.put(s.length(),1);
        return dp(0, s, map);
        
    }

    private int dp(int i, String s, Map<Integer, Integer> map){

        if(map.get(i)!=null){ //reached the last index + 1
            return map.get(i);
        }
        if (s.charAt(i) == '0') {
            return 0;
        }

        int result= dp(i+1, s, map);
        if(i+1<s.length() && (s.charAt(i)=='1' || s.charAt(i)=='2' && s.charAt(i+1)<'7')){
            result+=dp(i+2,s,map);
        }
        map.put(i,result);
        return result;

    }
    
}
