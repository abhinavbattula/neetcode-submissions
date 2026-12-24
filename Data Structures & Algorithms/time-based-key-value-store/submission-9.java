class TimeMap {

    Map<String,List<String[]>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {

        if(map.containsKey(key)){
            map.get(key).add(new String[]{value, String.valueOf(timestamp)});
        }
        else{
            List<String[]> list = new ArrayList<>();
            list.add(new String[]{value,String.valueOf(timestamp)});
            map.put(key, list);
        }
        
    }
    
    public String get(String key, int timestamp) {
        
        List<String[]> list = map.get(key);
        if(list== null || list.isEmpty()){
            return "";
        }
        int lowest=-1;

        int l=0;
        int r=list.size()-1;
        while(l<=r){
            int mid= l+(r-l)/2;
            
             if(Integer.parseInt(list.get(mid)[1]) <= timestamp) {
                lowest= mid;
                l= mid+1;
            }
            else{
                r=mid-1;
                
            }
        }
        return lowest == -1 ? "" : list.get(lowest)[0];

    }
}
