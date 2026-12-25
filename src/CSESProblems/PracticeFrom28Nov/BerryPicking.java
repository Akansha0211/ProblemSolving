package CSESProblems.PracticeFrom28Nov;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Scanner;
import java.util.StringTokenizer;

/*
* https://usaco.org/index.php?page=viewproblem2&cpid=990
* */
public class BerryPicking {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[] B = new int[n];
        st = new StringTokenizer(br.readLine());
        int max = -1;
        for (int i = 0; i < n; i++) {
            B[i] = Integer.parseInt(st.nextToken());
            max = Integer.max(B[i], max);
        }

        int result = -1;
        for(int i = 1 ; i<=max; i++){
            int count = 0;
            int[] leftovers = new int[n];
            for(int j = 0; j<n; j++){
                count += B[j]/i;
                leftovers[j] = B[j] % i;
            }

            if(count >= k){
                result = Math.max((k/2)*i , result);
            }
            else if(count >=k/2){

                int bessieBerry  =0;
                bessieBerry += (count - k/2)*i; // full basket remaining
                // making from leftovers
                Arrays.sort(leftovers);
                int index = leftovers.length -1;
                // leftovers needed = k/2 - (count-k/2)
                for(int j = count - k/2 ; j< k/2 ; j++){
                    if(index < 0)continue;
                    bessieBerry += leftovers[index --];
                }


                result = Math.max(result, bessieBerry);
            }
        }
        System.out.println(result);



    }

}
