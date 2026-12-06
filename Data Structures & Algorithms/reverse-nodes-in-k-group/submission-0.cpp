/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */

class Solution {
public:
    ListNode* reverseKGroup(ListNode* head, int k) {
        if (head == nullptr) {
            return nullptr;
        }

        int l = 0;
        ListNode* ptr = head;

        while (ptr != nullptr) {
            l += 1;
            ptr = ptr->next;
        }

        ptr = head;
        ListNode* ans = nullptr;
        ListNode* prevSeqEnd = nullptr;

        for (int i = 0; i < l / k; i++) {
            ListNode* fst = ptr;
            ListNode* prev = fst;
            ptr = ptr->next;

            for (int j = 0; j < k - 1; j++) {
                ListNode* tmp = ptr->next;
                ptr->next = prev;
                prev = ptr;
                ptr = tmp;
            }

            if (prevSeqEnd != nullptr) {
                prevSeqEnd->next = prev;
            }

            prevSeqEnd = fst;

            // Temporary point to the next, if the next will be reversed the prevSeqEnd fixes it on next iteration
            fst->next = ptr;

            if (ans == nullptr) {
                ans = prev;
            }
        }

        if (ans != nullptr) {
            return ans;
        }

        return head;
    }
};
