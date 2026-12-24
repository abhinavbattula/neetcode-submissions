class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        
        Stack<Double> st = new Stack<>();
        List<Integer[]> al= new ArrayList<Integer[]>();

        for(int i=0; i< speed.length; i++){
        al.add(new Integer[]{position[i], speed[i]});
        }
        
        Collections.sort(al, (a,b)-> b[0]-a[0]);

        for(Integer[] i : al) {
            
            st.push((double)(target - i[0]) / i[1]);
            if(st.size() >= 2 && st.peek() <= st.get(st.size() - 2)) {
                st.pop();
            }
        }
        return st.size();
    } 

}
