class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        
        Map<String, List<String>> map = new HashMap<>();
        List<String>res = new ArrayList<>();
        Collections.sort(tickets, (a,b)-> a.get(1).compareTo(b.get(1))); //sort based on the second position

        for(int i=0; i<tickets.size(); i++){
            if(map.get(tickets.get(i).get(0))==null){
                map.put(tickets.get(i).get(0), new ArrayList<>());
            }
            map.get(tickets.get(i).get(0)).add(tickets.get(i).get(1));
        }
        res.add("JFK");

        if(dfs("JFK", res, map, tickets.size())){
            return res;
        }
        return new ArrayList<>();
    }

    private boolean dfs(String node, List<String> res, Map<String, List<String>> map, int length ){
        if(res.size()==length+1){
            return true;
        }
        if(!map.containsKey(node)){
            return false;
        }


        for(int i=0; i<map.get(node).size(); i++){
            String curNode = map.get(node).get(i);
            map.get(node).remove(i);
            res.add(curNode);
            if(dfs(curNode,res,map,length)) {
                return true;
            }
            map.get(node).add(i, curNode);
            res.remove(res.size()-1);
        }

        return false;
    }
}
