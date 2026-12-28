package CSESProblems.PracticeFrom28Nov;

import java.util.Arrays;

/*
* https://www.geeksforgeeks.org/problems/minimum-platforms-1587115620/1
*
* Brute force approach :
* find inersection : O(n^2) apporach
*
* better approach :
* Tc = O( 2NLogn + 2N) = O(2(Nlogn + n))*
* sorted in order of time :
* (900, A) , (910, D) , (940, A), (950, A), (1100, A), (1120, D), (1130, D), (1500, A) , (1800, A), (1900, D) , (2000, D)
* min platforms needed : 3
* */
public class MinimumPlatforms {
    public static void main(String[] args){
        int[] arrival = {900, 940, 950, 1100, 1500, 1800};
        int[] departure = {910, 1200, 1120, 1130, 1900, 2000};
        System.out.println(minPlatform(arrival, departure));
    }
    public static int minPlatform(int arr[], int dep[]) {
        Arrays.sort(arr);
        Arrays.sort(dep);
        int n = arr.length;
        int i = 0;
        int j = 0;
        int count = 0;
        int maxCount = 0;
        while(i<n){
            if(arr[i] <= dep[j]){
                count++;
                i++;
            }else{
                count--;
                j++;
            }
            maxCount = Math.max(count, maxCount);
        }
        return maxCount;
    }
}
