class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> set = new TreeSet<>();

for (int i = 0; i < nums.length; i++) {
    long value = nums[i];

    Long ceiling = set.ceiling(value - valueDiff);

    if (ceiling != null && ceiling <= value + valueDiff) {
        return true;
    }

    set.add(value);

    if (i >= indexDiff) {
        set.remove((long) nums[i - indexDiff]);
    }
}

return false;
    }
}