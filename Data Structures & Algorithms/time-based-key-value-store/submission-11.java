class TimeMap {
    Map<String, List<String[]>> map;
    public TimeMap() {
        this.map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)){
            map.put(key,new ArrayList<>());
        }
        map.get(key).add(new String[]{value, String.valueOf(timestamp)});
    }
    
    public String get(String key, int timestamp) {
        if (!map.containsKey(key)) {
            return "";
        }
        List<String[]> values= map.get(key);
        int l=0;
        int r=values.size()-1;
        String res="";
        while(l<=r){
            int mid= (l+r)/2;
            if(Integer.parseInt(values.get(mid)[1])<=timestamp){
                res=values.get(mid)[0];
                l=mid+1;
            } else {
                r=mid-1;
            }
        }
        return res;
    }
}