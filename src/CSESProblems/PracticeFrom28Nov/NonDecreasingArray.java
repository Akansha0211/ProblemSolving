package CSESProblems.PracticeFrom28Nov;

import java.util.Stack;

/*
*
* https://leetcode.com/problems/steps-to-make-array-non-decreasing/description/
*
* First Rephrase the problem.
Big eats small.
What is maximum number of right elements an element can eat.
Take a example [15,14,13]
It seems 15 can eat 2 elements, but 14 will eat 13 while 15 is eating 14.
Hence answer is 1
Take another example [16,15,13,14]
While 16 is eating 15, 15 will eat 13 and 14 will be left to be eaten by 16.
Hence answer is 2.
Take another example [16,4,5,6,13,12]
While 16 will eat 4,5 and 6, 13 would have already eaten 12, hence answer is 4.

We maintain a stack which stores elements in decreasing order from back.
WHY? Because if some biggger number comes, it will eat smaller ones and we will do some calculations there.
WHAT calculations? If current element is bigger than top of stack, what does it mean?
It can eat it, so what will be answer? Max of number of elements already eaten by current element + 1 and max elements that top of stack can eat if current element doesn't eat it.

Read that element lots of times, it's hard to understand.
maxEat[i] = max(maxEat[i]+1, maxEat[s.top()]);
Here I was struggling to understand
If bigger element has already eaten 3 elements and now is going to eat
smaller element which has already eaten 4 elements
Why answer won't be 3+4?
Because everyone is eating simultaneuosly, while bigger was eating other 3 elements
smaller was eating other three too, then what's left now for bigger element is only smaller element, not the elements smaller than smaller element.

* */
public class NonDecreasingArray {
    public static void main(String[] args){
        int[] nums = new int[]{5, 3, 4, 4, 7, 3, 6, 11, 8, 5, 11};
        System.out.println(totalSteps(nums));
    }
    public static int totalSteps(int[] nums) {
        int n = nums.length;
        int[] maxEat = new int[n];
        Stack<Integer> st = new Stack<>();
        int ans = 0;
        for(int i = n-1; i>=0; i--){
            while(!st.isEmpty() && nums[i] > nums[st.peek()]){
                maxEat[i] = Math.max(maxEat[i]+1, maxEat[st.peek()]);
                st.pop();
                ans = Math.max(ans, maxEat[i]);
            }
            st.push(i);
        }
        return ans;
    }
}
