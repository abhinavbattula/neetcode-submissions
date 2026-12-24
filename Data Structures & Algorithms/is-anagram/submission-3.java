class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length()!=t.length()){
            return false;
        }

        int[] i = new int[26];
        int[] j = new int[26];
        for(int k=0; k<s.length(); k++){
            i[s.charAt(k)-'a']++;
            j[t.charAt(k)-'a']++;
        }

        System.out.println(Arrays.toString(i));
        System.out.println(Arrays.toString(j));

        for(int k=0; k<26; k++){
            if(i[k]!=j[k]){
                return false;
            }
        }

        return true;
    }
}
