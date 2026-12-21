//package CSESProblems.PracticeFrom28Nov;

import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class StickLength {
    public static void main(String[] args){
        Reader io = new Reader();

        int n = io.nextInt();
        int[] sticks = new int[n];
        for(int i =0; i<n; i++){
            sticks[i] = io.nextInt();
        }

        long result = minCost(sticks);
        System.out.println(result);
    }
    public static long minCost(int[] sticks){
        int n = sticks.length;
        Arrays.sort(sticks);
        int mid = (n/2);
        long ans = 0;
        for(int i = 0; i<n; i++){
            ans += Math.abs(sticks[i] - sticks[mid]);
        }
        return ans;
    }

    // use this snippet for efficient IO operations` (taking input of Long type)
    static class Reader extends PrintWriter {
        private BufferedReader r;
        private StringTokenizer st;
        // standard input
        public Reader() { this(System.in, System.out); }
        public Reader(InputStream i, OutputStream o) {
            super(o);
            r = new BufferedReader(new InputStreamReader(i));
        }
        // USACO-style file input
        public Reader(String problemName) throws IOException {
            super(problemName + ".out");
            r = new BufferedReader(new FileReader(problemName + ".in"));
        }
        // returns null if no more input
        public String next() {
            try {
                while (st == null || !st.hasMoreTokens())
                    st = new StringTokenizer(r.readLine());
                return st.nextToken();
            } catch (Exception e) { }
            return null;
        }
        public int nextInt() { return Integer.parseInt(next()); }
        public double nextDouble() { return Double.parseDouble(next()); }
        public long nextLong() { return Long.parseLong(next()); }
    }

}
