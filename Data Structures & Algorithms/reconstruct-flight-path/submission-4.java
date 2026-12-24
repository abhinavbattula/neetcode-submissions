class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {

        Map<String, List<String>> map = new HashMap<>();
        tickets.sort((a,b)-> a.get(1).compareTo(b.get(1)));
        for(List<String> ticket : tickets) {
            if(map.get(ticket.get(0))==null){
                map.put(ticket.get(0), new ArrayList<>());
            }
            map.get(ticket.get(0)).add(ticket.get(1));
        }

        List<String> result= new ArrayList<>();
        result.add("JFK");

        if(dfs("JFK", map, tickets.size()+1, result)){
            return result;
        }

        return new ArrayList<>();
    }

    private boolean dfs(String node, Map<String, List<String>> map, int targetLength, List<String> result){
        if(targetLength==result.size()){
            return true;
        }
        if(!map.containsKey(node)) {
            return false;
        }

        for(int i=0; i<map.get(node).size(); i++){
            String vertexNode = map.get(node).get(i);
            map.get(node).remove(i);
            result.add(vertexNode);
            if(dfs(vertexNode,map,targetLength,result)){
                return true;
            }
            map.get(node).add(i,vertexNode);
            result.remove(result.size()-1);
        }

        return false;
    }
}
