package LeetCode;

import java.util.List;
import java.util.ArrayList;

public class Leetcode78 {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0, nums, new ArrayList<>(), ans);
        return ans;
    }

    private void solve(int index, int[] nums, List<Integer> curr, List<List<Integer>> ans){
        if(index==nums.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }
        //Include
        curr.add(nums[index]);
        solve(index+1, nums, curr, ans);
        //Remove
        curr.remove(curr.size()-1);
        solve(index+1, nums, curr, ans);
    }
}

