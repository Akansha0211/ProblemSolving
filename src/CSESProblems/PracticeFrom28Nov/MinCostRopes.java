package CSESProblems.PracticeFrom28Nov;

import java.util.PriorityQueue;

/*
* https://www.geeksforgeeks.org/problems/minimum-cost-of-ropes-1587115620/1
*
* */
public class MinCostRopes {

    public static void main(String[] args){
        int[] ropes = {4, 3, 2, 6};
        int[] ropes1 = {4, 2, 7, 6, 9};
//        System.out.println(minCost(ropes));
        System.out.println(minCost(ropes1));
    }
    public static int minCost(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int elem : arr){
            pq.add(elem);
        }
        int ans = 0;
        while(pq.size() > 1){
            int first = pq.poll();
            int second = pq.poll();
            int addition = first + second;
            ans += addition;
            pq.add(addition);
        }
        return ans;
    }
}
