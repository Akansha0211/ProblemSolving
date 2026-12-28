package CSESProblems.PracticeFrom28Nov;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class JobSequencing {
    public static void main(String[] args){
        int[] deadline = {4, 1, 1, 1};
        int[] profit = {20, 10, 40, 30};

        ArrayList<Integer> ans = jobSequencing(deadline, profit);
        System.out.println(ans.get(0));
        System.out.println(ans.get(1));

    }
    public static ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
        // code here

        int n = deadline.length;
        List<int[]> jobs = new ArrayList<>();
        for(int i =0; i<n; i++){
            jobs.add(new int[]{deadline[i], profit[i]});
        }

        jobs.sort(Comparator.comparingInt(a->a[0])); // ascending order of dedaline

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i =0; i<n; i++){
            int[] job = jobs.get(i);
            if(job[0] > pq.size()){
                pq.add(job[1]);
            }else if(!pq.isEmpty() && pq.peek() < job[1]){
                //replace
                pq.poll();
                pq.add(job[1]);
            }
        }
        int count =0;
        int maxProfit = 0;
        while(!pq.isEmpty()){
            count++;
            maxProfit+=pq.poll();
        }
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(count);
        ans.add(maxProfit);
        return ans;
    }

}
