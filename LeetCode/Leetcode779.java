package LeetCode;
public class Leetcode779 {
    public int kthGrammar(int n, int k) {
        if(n==1) return 0;
        int length = 1<<(n-1);
        int half = length/2;
        if(k<=half) return kthGrammar(n-1, k);
        return 1-kthGrammar(n-1, k-half);
    }
}

/*
0
01
0110
0110 1001
*/

