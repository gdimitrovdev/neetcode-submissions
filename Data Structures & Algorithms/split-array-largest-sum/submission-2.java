class Solution {
    public int splitArray(int[] nums, int k) {
        int[] prefixSum = new int[nums.length];
        prefixSum[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }

        if (k == 1) {
            return prefixSum[prefixSum.length - 1];
        }

        return this.helper(nums, prefixSum, 0, 0, k);
    }

    private int helper(int[] nums, int[] prefixSum, int startPoint, int totalPicked, int k) {
        if (startPoint >= prefixSum.length) {
            return 0;
        }

        double sum = prefixSum[prefixSum.length - 1];
        if (startPoint > 0) {
            sum -= prefixSum[startPoint - 1];
        }

        if (k <= 1) {
            return (int)sum;
        }
        double expected = sum / k + totalPicked;

        int l = startPoint, r = prefixSum.length - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            
            if (prefixSum[mid] < expected) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        List<Integer> toCheck = new ArrayList<>();

        if (prefixSum[l] == expected) {
            if (l > 0) {
                toCheck.add(l - 1);
            }
            toCheck.add(l);
            if (l < prefixSum.length - 1) {
                toCheck.add(l + 1);
            }
        } else if (prefixSum[l] < expected) {
            toCheck.add(l);
            if (l < prefixSum.length - 1) {
                toCheck.add(l + 1);
            }
        } else {
            if (l > 0) {
                toCheck.add(l - 1);
            }
            toCheck.add(l);
        }

        int ans = Integer.MAX_VALUE;

        System.out.println("Start");
        System.out.println(startPoint);
        for (Integer index: toCheck) {
            System.out.print(index);
            System.out.print(" ");
        }
        System.out.println("");

        for (Integer index: toCheck) {
            if (startPoint == 0) {
                int minOthers = this.helper(nums, prefixSum, index + 1, prefixSum[index], k - 1);
                if (minOthers > prefixSum[index]) {
                    if (minOthers < ans) ans = minOthers;
                } else {
                    if (prefixSum[index] < ans) ans = prefixSum[index];
                }
            } else {
                int minOthers = this.helper(nums, prefixSum, index + 1, totalPicked + prefixSum[index] - prefixSum[startPoint - 1], k - 1);
                if (minOthers > prefixSum[index] - prefixSum[startPoint - 1]) {
                    if (minOthers < ans) ans = minOthers;
                } else {
                    if (prefixSum[index] - prefixSum[startPoint - 1] < ans) {
                        ans = prefixSum[index] - prefixSum[startPoint - 1];
                    }
                }
            }
        }

        return ans;
    }
}