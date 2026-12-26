package CSESProblems.PracticeFrom28Nov;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
* https://codeforces.com/problemset/problem/1158/A
*
* */
public class ThePartyAndSweets {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] b = new int[n];
        int[] g = new int[m];

        st = new StringTokenizer(br.readLine());
        int max1 = -1; int max2 = -1; // max1 : maximum from b , max2 : second maximum from b
        long sum_b = 0;
        for(int i = 0; i<n; i++){
            b[i] =Integer.parseInt(st.nextToken());
            sum_b += b[i];
            if(b[i] > max1){
                max2 = max1;
                max1 = b[i];
            }
            else if(b[i] > max2){
                max2 = b[i];
            }
        }
        st = new StringTokenizer(br.readLine());
        int min_g = Integer.MAX_VALUE;
        long sum_g = 0;
        for(int i = 0; i<m; i++){
            g[i] =Integer.parseInt(st.nextToken());
            sum_g += g[i];
            min_g = Math.min(min_g, g[i]);
        }

        if(max1 > min_g){
            System.out.println(-1);
            return;
        }
        long ans= 0;
        if(max1 == min_g){
            ans = sum_b * m + sum_g - (long)max1*m;
        }else{
            ans = sum_b*m + sum_g - (long)max1*(m-1) - max2;
        }
        System.out.println(ans);
    }
}
