class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);                      // start from the smallest order
        list.add(Arrays.stream(nums).boxed().toList());

        while (true) {
            int i = n - 1;
            while (i > 0 && nums[i - 1] > nums[i]) i--;   // scan from the right
            if (i == 0) break;                  // fully descending, so done

            int j = n - 1;
            while (nums[j] < nums[i - 1]) j--;  // next bigger number
            swap(nums, i - 1, j);

            for (int l = i, r = n - 1; l < r; l++, r--) {
                swap(nums, l, r);               // make the tail smallest again
            }
            list.add(Arrays.stream(nums).boxed().toList());
        }
        return list;
    }

    private void swap(int[] nums, int a, int b) {
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }
}