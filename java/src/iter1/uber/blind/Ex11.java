package iter1.uber.blind;

import java.util.HashSet;
import java.util.Set;

//https://leetcode.com/problems/longest-consecutive-sequence/
public class Ex11 {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num: nums){
            set.add(num);
        }

        int maxCombo = 0;
        for(int num: nums){
            int cur = num;
            if(!set.contains(cur-1) && set.contains(cur+maxCombo)){
                int combo = 0;
                while(set.contains(cur)){
                    cur++;
                    combo++;
                }

                maxCombo = Math.max(maxCombo, combo);
            } else {
                continue;
            }
        }

        return maxCombo;
    }
}
