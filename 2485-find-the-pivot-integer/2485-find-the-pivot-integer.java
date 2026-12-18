class Solution {
    public int pivotInteger(int n) {
        if(n==1) return 1;
        int sum= (n*(n+1))/2;
        int x= (int) Math.sqrt(sum);
        return x*x==sum?x:-1;
    }
}