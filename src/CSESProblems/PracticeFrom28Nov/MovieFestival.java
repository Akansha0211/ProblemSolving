package CSESProblems.PracticeFrom28Nov;


import java.io.*;
import java.util.Arrays;
import java.util.Comparator;
import java.util.InputMismatchException;

/*
* https://cses.fi/problemset/task/1629
*
* Time limit: 1.00 s
Memory limit: 512 MB

In a movie festival n movies will be shown. You know the starting and ending time of each movie. What is the maximum number of movies you can watch entirely?
Input
The first input line has an integer n: the number of movies.
After this, there are n lines that describe the movies. Each line has two integers a and b: the starting and ending times of a movie.
Output
Print one integer: the maximum number of movies.
Constraints
1 <= n <= 2 * 10^5
1 <= a < b <= 10^9

Example
Input:
3
3 5
4 9
5 8

Output:
2
*
*
* */
public class MovieFestival {
    public static int movieFestival(int[][] arr){
        Arrays.sort(arr, Comparator.comparingInt(a -> a[1])); // sort in increasing order of end time
        int count = 1;
        int j = 0;
        for(int i =1; i<arr.length; i++){
            if(arr[i][0] >=arr[j][1]){
                count++;
                j=i;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        FastIO io = new FastIO();
        int n = io.nextInt();
        int[][] movies = new int[n][2];
        for(int i=0; i<n; i++){
            movies[i][0] = io.nextInt();
            movies[i][1] = io.nextInt();
        }
        int ans = movieFestival(movies);
        System.out.println(ans);
    }

    // Template for Fast IO....
    static class FastIO extends PrintWriter {
        private InputStream stream;
        private byte[] buf = new byte[1 << 16];
        private int curChar, numChars;

        // standard input
        public FastIO() { this(System.in, System.out); }
        public FastIO(InputStream i, OutputStream o) {
            super(o);
            stream = i;
        }
        // file input
        public FastIO(String i, String o) throws IOException {
            super(new FileWriter(o));
            stream = new FileInputStream(i);
        }

        // throws InputMismatchException() if previously detected end of file
        private int nextByte() {
            if (numChars == -1) throw new InputMismatchException();
            if (curChar >= numChars) {
                curChar = 0;
                try {
                    numChars = stream.read(buf);
                } catch (IOException e) { throw new InputMismatchException(); }
                if (numChars == -1) return -1;  // end of file
            }
            return buf[curChar++];
        }

        // to read in entire lines, replace c <= ' '
        // with a function that checks whether c is a line break
        public String next() {
            int c;
            do { c = nextByte(); } while (c <= ' ');
            StringBuilder res = new StringBuilder();
            do {
                res.appendCodePoint(c);
                c = nextByte();
            } while (c > ' ');
            return res.toString();
        }
        public int nextInt() {  // nextLong() would be implemented similarly
            int c;
            do { c = nextByte(); } while (c <= ' ');
            int sgn = 1;
            if (c == '-') {
                sgn = -1;
                c = nextByte();
            }
            int res = 0;
            do {
                if (c < '0' || c > '9') throw new InputMismatchException();
                res = 10 * res + c - '0';
                c = nextByte();
            } while (c > ' ');
            return res * sgn;
        }
        public double nextDouble() { return Double.parseDouble(next()); }
    }
}

















