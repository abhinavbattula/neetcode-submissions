class Solution {
    public double myPow(double x, int n) {
        if(x==0){
            return 0;
        }

        double res= dfs(x, Math.abs(n));
        if(n<0){
            return 1/res;
        }
        return res;
    }

    private double dfs(double x, int n) {
        if(n==0){ //x power 0 is x==> 2 power 0 is 2
            return 1;
        }

        double res = dfs(x, n/2);
        res= res*res;
        if(n%2==1){
            return x * res;
        }
        return res;
    }
}
