class Solution {
    public int trap(int[] height) {
        int[] rightMax = getRightMax(height.clone());
        int[] leftMax = getLeftMax(height.clone());
        int sum=0;
        for(int i=0; i<height.length; i++){
            height[i] = Math.min(rightMax[i],leftMax[i]) - height[i];
            sum += height[i]>0?height[i]:0;
        }
        return sum;
    }
    private int[] getLeftMax(int[] arr){
        for(int i=0; i< arr.length;i++) arr[i] = i==0? arr[i]:Math.max(arr[i],arr[i-1]);
        return arr;
    }
     private int[] getRightMax(int[] arr){
        for(int i = arr.length-1; i>=0;i--) arr[i]= i==arr.length-1? arr[i]: Math.max(arr[i],arr[i+1]);
        return arr;
    }

}
