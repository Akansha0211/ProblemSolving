package CSESProblems.PracticeFrom28Nov;

/*
* https://www.geeksforgeeks.org/problems/allocate-minimum-number-of-pages0937/1
* low =>  max from the array ( considering k = length of array, we give one book each
* high => sum of the array ( considering k = 1, we give all the books to one student)
* in that range do Binary Search
*
* TC = O(Log(sum -max+1)) * O(N)
* */
public class AllocateBooks {
    public static void main(String[] args){
        int[] arr = {12, 34, 67, 90};
        int k = 2;

        System.out.println(findPages(arr, k));
    }
    public static int findPages(int[] arr, int k) {
        // code here
        if(k > arr.length)return -1;
        long min = Integer.MIN_VALUE;
        long sum = 0;
        for(int elem : arr){
            min = Math.max(min, elem);
            sum+=elem;
        }
        long low = min;
        long high = sum;
        while(low <= high){
            long mid = (low+ high)/2;
            int students = countStu(arr, mid);
            if(students > k)low = mid+1;
            else high = mid-1;
        }
        return (int) low;
    }
    private static int countStu(int[] arr, long mid){
        // with this number of pages, how many students required
        int studentCount = 1;
        int pagesStu = 0;
        int n = arr.length;
        for(int i = 0; i<n; i++){
            if(pagesStu + arr[i] <= mid)pagesStu+= arr[i];
            else{
                studentCount++;
                pagesStu = arr[i];
            }
        }
        return studentCount;
    }
}
