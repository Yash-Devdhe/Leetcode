class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        Set<Integer> s = new HashSet<Integer>();
        for(int num:bulbs){
            if(s.contains(num)){
                s.remove(num);
            }
            else{
                s.add(num);
            }
        }
        List<Integer> a = new ArrayList<>(s);
        Collections.sort(a);

        return a;
    }
}