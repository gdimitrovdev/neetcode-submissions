class Solution {
private:
    pair<int, int> getMin(int* arr, int size) {
        int minIndex = 0;
        int minVal = INT_MAX;

        for (int i = 0; i < size; i++) {
            if (arr[i] < minVal) {
                minIndex = i;
                minVal = arr[i];
            }
        }

        return {minIndex, minVal};
    }

    pair<int, int> getMax(int* arr, int size) {
        int maxIndex = 0;
        int maxVal = INT_MIN;

        for (int i = 0; i < size; i++) {
            if (arr[i] > maxVal) {
                maxIndex = i;
                maxVal = arr[i];
            }
        }

        return {maxIndex, maxVal};
    }

public:
    int minDifference(vector<int>& nums) {
        if (nums.size() <= 4) return 0;

        int max4[4] = {INT_MIN, INT_MIN, INT_MIN, INT_MIN};
        int min4[4] = {INT_MAX, INT_MAX, INT_MAX, INT_MAX};

        for (int num : nums) {
            pair<int, int> minsOfMax = getMin(max4, 4);
            pair<int, int> maxsOfMin = getMax(min4, 4);

            if (minsOfMax.second < num) {
                max4[minsOfMax.first] = num;
            }
            if (maxsOfMin.second > num) {
                min4[maxsOfMin.first] = num;
            }
        }

        sort(max4, max4 + 4);
        sort(min4, min4 + 4);

        int options[4] = {max4[0] - min4[0], max4[1] - min4[1], max4[2] - min4[2], max4[3] - min4[3]};
        pair<int, int> ans = getMin(options, 4);

        return ans.second;
    }
};
