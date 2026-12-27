class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        List<Integer> a = new ArrayList<>();
        int n = 0,i=num.length-1;
        while(k>0 || i>=0){
            int sum = (i>=0 ? num[i] : 0)+(k%10);
            int digit = sum%10;
            k = sum/10+k/10;
            a.add(digit);
            i--;
        }
        Collections.reverse(a);
        return a;
    }
}