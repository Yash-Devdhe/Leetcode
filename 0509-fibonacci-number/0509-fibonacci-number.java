class Solution {
    public int fib(int n) {
        int fib = 0;
        if(n == 1){
            return 1;
        }
        if(n == 0){
            return 0;
        }
         fib = fib(n-1)+fib(n-2);
        return fib;
    }
}