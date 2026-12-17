class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]>arr[j]){
                    int n= arr[i];
                    arr[i]=arr[j];
                    arr[j]=n;
                }
            }
        }
        int a=arr[1]-arr[0];
        for(int i=0; i<arr.length-1; i++){
            if(a!=arr[i+1]-arr[i]) return false;
        }
        return true;
        
    }
}