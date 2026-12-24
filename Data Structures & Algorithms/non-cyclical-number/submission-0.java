class Solution {
    public boolean isHappy(int n) {

        Set<Integer> set = new HashSet<>();

        while(!set.contains(n)) {
            set.add(n);
            n=calSum(n);
            if(n==1){
                return true;
            }
        }
        return false;
    }

    private int calSum(int n){
        int res=0;
        while(n>0){
            int remainder = n%10;
            res+= remainder*remainder;
            n= n/10;
        }
        return res;
    }
}
