package dev.vmishra1.ds.arrays;

import java.util.HashMap;
import java.util.Map;

public class HasDuplicates {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> numsMap = new HashMap<>();

        if (nums == null || nums.length <= 0) {
            return false;
        }

        for (Integer n : nums) {
            Integer occuranceCount = numsMap.getOrDefault(n, 0);
            if (occuranceCount == 0) {
                numsMap.put(n, 1);
            } else if (occuranceCount >= 1) {
                return true;
            }
        }

        return false;
    }
}
