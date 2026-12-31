class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer> m = new HashMap<Integer,Integer>();
        for(int i=0; i<edges.length; i++){
            for(int j=0; j<2; j++){
            m.put(edges[i][j],m.getOrDefault(edges[i][j],0)+1);
        }
        }
        for(Map.Entry<Integer,Integer> e : m.entrySet()){
        if(e.getValue() == edges.length){
            return e.getKey();
        }
        }
        return -1;
    }
}