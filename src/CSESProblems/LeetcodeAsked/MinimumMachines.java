package CSESProblems.LeetcodeAsked;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class MinimumMachines {
    public static void main(String[] args) {
        List<Integer> start = List.of(1,8, 3, 9,6);
        List<Integer> end = List.of(7, 9, 6, 11, 7);
//        List<Integer> start = List.of(1,8);
//        List<Integer> end = List.of(7, 9); // just to check return pq.size() gives correct answer in this test case
        int ans = getMinMachines(start, end);
        System.out.println(ans);
    }
    /*
    Brute Force approach
    sort according to start
    (1, 7) , (3, 6), (6, 7), (8, 9), (9, 14)  N^2
    [1, 0, 0 , 1, 0] machine = 1
    [1, 2, 0, 1, 2] machine =2
    [1, 2, 3, 1, 2]  machines = 3
    starting from index 0 --> you see with how many pairs it dpesn't overlap
    i.e start = 1 , end = 7 , Machine 1 --> does not overalp with (8, 9)
    keep visited arr == > index 0 and index 3 marked as 1
    now machine++ --> Machine = 2
    check index = 1, then 2, .... so on
    Brute force Time complexity ==> N^2

    Better approach :
    sort the array on start ( ascending order)
    keep Min Priority Queue
    simulating kind of the end time is less and we give the machine to another task...


    */
    public static int getMinMachines(List<Integer> start, List<Integer> end){
        int n = start.size();
        int[][] tasks = new int[n][2];
        for(int i = 0; i<n; i++){
            tasks[i][0] = start.get(i);
            tasks[i][1] = end.get(i);
        }
        Arrays.sort(tasks, (a,b) -> a[0]- b[0]); // [[start_i, end_i], [start_j, end_j]} sorting on start
        int machines = 0;
        boolean flag = false;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int[] task : tasks){
//            if(!pq.isEmpty() && pq.peek() >= task[0]){
//                //cannot assign this machine to this task[]
//                machines++;
//                pq.offer(task[1]); // adding the end time in pq
//            }
//            else if(!pq.isEmpty() && pq.peek() < task[0]) {
//                pq.poll();
//            }

            // this above commented logic simplified below , above is vague
            // thought : pq.peek() < task[0] is the main condition to check for polling, and pq.offer toh krn hi hain har baari , why to put in if-else
            if(!pq.isEmpty() && pq.peek() < task[0]) {
                pq.poll();
                flag = true;
            }
            pq.offer(task[1]);
            if(!flag)machines++; // only when elements are not removed (i.e any other machine not taken by task)
            // can also simply return pq.size() won't need this flag logic

        }
        return machines;
//        return pq.size();

    }
}
