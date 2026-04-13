package dev.vmishra1.ds.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HasDuplicatesTest {

    @Test
    void noDuplicates() {
        HasDuplicates hasDuplicates = new HasDuplicates();
        int[] nums = {1, 2, 3, 4, 5};
        assertFalse(hasDuplicates.hasDuplicate(nums));
    }

    @Test
    void hasDuplicates() {
        HasDuplicates hasDuplicates = new HasDuplicates();
        int[] nums = {1, 2, 2, 3};
        assertTrue(hasDuplicates.hasDuplicate(nums));
    }
}
