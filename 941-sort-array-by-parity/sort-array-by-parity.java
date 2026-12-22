class Solution {
    public int[] sortArrayByParity(int[] arr) {
        int low = 0;
        int high = arr.length-1;
        while(low<high){
            if(arr[low]%2==0){
                low++;
            }
            else if(arr[high]%2!=0){
                high--;
            } else{

            int temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;
            low++;
            high--;
            }
        }
        return arr;
    }
}