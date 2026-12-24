class Solution {
    public String multiply(String num1, String num2) {
        if(num1.equals("0") || num2.equals("0")){
            return "0";
        }

        int[] res = new int[num1.length()+num2.length()];
        String s1 = new StringBuilder(num1).reverse().toString();
        String s2 = new StringBuilder(num2).reverse().toString();

        char[] n1 = s1.toCharArray();
        char[] n2 = s2.toCharArray();

        for(int i=0; i<n1.length; i++){
            for(int j=0; j<n2.length; j++){
                int digit = (n1[i] - '0') * (n2[j] - '0');
                res[i+j]+= digit; // adding with previous value could lead to 2 digits number
                res[i+j+1]+=res[i+j]/10; // think about 99*99 example
                res[i+j]= res[i+j]%10; // adding with previous value could lead to 2 digits number
            }
        }

        StringBuilder s = new StringBuilder("");
        int i= res.length-1;
        while(i>=0 && res[i]==0){
            i--;
        }
        for(int j=0; j<=i; j++){
            s.append(res[j]);
        }

        return s.reverse().toString();
    }
}
