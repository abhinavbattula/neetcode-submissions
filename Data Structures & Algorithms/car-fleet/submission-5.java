class Solution {
    public int carFleet(int target, int[] position, int[] speed) {

        Stack<Double> stack = new Stack<>();
        int[][] list = new int[position.length][2];

        for(int i=0; i<position.length; i++){
            list[i][0]= position[i];
            list[i][1]= speed[i]; 
        }
        Arrays.sort(list, (a,b)-> b[0]-a[0]);

        for(int[] i: list){
            stack.push((double)(target-i[0])/i[1]);
            if(stack.size()>=2 && stack.peek()<=stack.get(stack.size()-2)){
                stack.pop();
            }
        }

        return stack.size();
    }
}
