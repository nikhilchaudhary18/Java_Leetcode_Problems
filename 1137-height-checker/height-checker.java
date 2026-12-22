class Solution {
    public int heightChecker(int[] arr) {
        int expected [] = arr.clone();
        Arrays.sort(expected);
        // int sorted[] = new int[arr.length];
        // for(int i=0;i<arr.length;i++){
        //     sorted[i] = arr[i];
        // }
        // int n = sorted.length;
        // for(int i=0;i<n-1;i++){
        //     for(int j=0;j<n-1-i;j++){
        //         if(sorted[j]>sorted[j+1]){
        //             int temp = sorted[j];
        //             sorted[j]= sorted[j+1];
        //             sorted[j+1] = temp;
        //         }
        //     }
        // }
        int wrongIndex = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=expected[i]){
                wrongIndex++;
            }
        }
        return wrongIndex;
       
    }
}