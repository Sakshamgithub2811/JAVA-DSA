import java.util.*;

class MonotonicStack_Base{

    static int[] nextGreater(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for(int i = n - 1;i>=0;i--){    
            while(!st.isEmpty() && st.peek() <= arr[i]) 
            st.pop();

            if(st.isEmpty()){
                ans[i] = -1;
            } else {
                ans[i] = st.peek();
            }
            st.push(arr[i]);
        }
        return ans;
    }

    static int[] prevGreater(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && st.peek() <= arr[i]) 
            st.pop();

            if(st.isEmpty()){
                ans[i] = -1;
            } else {
                ans[i] = st.peek();
            }
            st.push(arr[i]);
        }
        return ans;
    }

    static int[] nextSmaller(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for(int i = n - 1; i >= 0; i--){
            while(!st.isEmpty() && st.peek() >= arr[i])
            st.pop();

            if(st.isEmpty()){
                ans[i] = -1;
            } else {
                ans[i] = st.peek();
            }
            st.push(arr[i]);
        }
        return ans;
    }

    static int[] prevSmaller(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && st.peek() >= arr[i])
            st.pop();

            if(st.isEmpty()){
                ans[i] = -1;
            } else {
                ans[i] = st.peek();
            }
            st.push(arr[i]);
        }
        return ans;
    }





    public static void main(String[] args){
        int[] arr = {4,5,2,10,8};
        System.out.println("NGE  : " + Arrays.toString(nextGreater(arr)));
        System.out.println("PGE  : " + Arrays.toString(prevGreater(arr)));
        System.out.println("NSE  : " + Arrays.toString(nextSmaller(arr)));
        System.out.println("PSE  : " + Arrays.toString(prevSmaller(arr)));

    }
}