/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    private Map<Integer, Integer> checked = new HashMap<>();

    public int getValue(int index, MountainArray mountainArr) {
        if (this.checked.containsKey(index)) {
            return this.checked.get(index);
        }

        int val = mountainArr.get(index);
        this.checked.put(index, val);
        return val;
    }

    public int findInMountainArray(int target, MountainArray mountainArr) {
        int l = 0, r = mountainArr.length() - 1;
        int peak = -1;
        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (mid == 0 || mid == mountainArr.length() - 1) {
                peak = mid;
                break;
            }

            int midVal = getValue(mid, mountainArr);
            int prevVal = getValue(mid - 1, mountainArr);
            int nextVal = getValue(mid + 1, mountainArr);

            if (prevVal < midVal && midVal > nextVal) {
                peak = mid;
                break;
            }

            if (prevVal < midVal) {
                l = mid + 1;
                continue;
            }

            r = mid - 1;
            continue;
        }

        if (peak == -1) {
            peak = l;
        }

        if (getValue(peak, mountainArr) == target) {
            return peak;
        }

        l = 0;
        r = peak - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (getValue(mid, mountainArr) == target) {
                return mid;
            } else if (getValue(mid, mountainArr) > target) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        
        if (l < mountainArr.length() - 1 && getValue(l, mountainArr) == target) {
            return l;
        }
        if (r > 0 && getValue(r, mountainArr) == target) {
            return r;
        }

        l = peak + 1;
        r = mountainArr.length() - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (getValue(mid, mountainArr) == target) {
                return mid;
            } else if (getValue(mid, mountainArr) > target) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        
        if (l < mountainArr.length() - 1 && getValue(l, mountainArr) == target) {
            return l;
        }
        if (r > 0 && getValue(r, mountainArr) == target) {
            return r;
        }

        return -1;
    }
}