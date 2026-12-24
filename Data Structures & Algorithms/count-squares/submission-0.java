class CountSquares {

    Map<String, Integer> map;
    List<int[]> list;

    public CountSquares() {
        this.map= new HashMap<>();
        this.list = new ArrayList<>(); 

    }
    
    public void add(int[] point) {
        map.put(Arrays.toString(point), map.getOrDefault(Arrays.toString(point),0)+1);
        list.add(point);
    }
    
    public int count(int[] point) {
        
        int px=point[0];
        int py=point[1];
        int result=0;

        for(int[] i : list) {
            int x= i[0];
            int y= i[1];
            if((Math.abs(x-px) != Math.abs(y-py)) || x==px || y==py){
                continue;
            }

            result+= map.getOrDefault(Arrays.toString(new int[]{x,py}),0) *
                         map.getOrDefault(Arrays.toString(new int[]{px,y}),0);
        }

        return result;
    }
}
