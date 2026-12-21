package CSESProblems.PracticeFrom28Nov;

import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

/*
* https://cses.fi/problemset/task/1090/
*
* There are n children who want to go to a Ferris wheel, and your task is to find a gondola for each child.
* Each gondola may have one or two children in it, and in addition, the total weight in a gondola may not exceed x.
* You know the weight of every child.
* What is the minimum number of gondolas needed for the children?
* */

public class FerrisWheel {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());

        int[] arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for(int i =0; i<arr.length; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int result = minGandolas(arr, n, x);
        System.out.println(result);
    }
    public static int minGandolas(int[] childrenWt,int n, int gandolaWeight){
        int count = 0;
        Arrays.sort(childrenWt);
        int i =0;
        int j = n-1;
        while(i<=j){
            if(childrenWt[i] + childrenWt[j] <= gandolaWeight){
                i++;
                j--;
            }
            else{
                j--;
            }

            count++;
        }
        return count;
    }
}
