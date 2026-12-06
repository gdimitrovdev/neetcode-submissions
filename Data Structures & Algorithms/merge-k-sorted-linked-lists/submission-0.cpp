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
    ListNode* mergeKLists(vector<ListNode*>& lists) {
        using NodePair = std::pair<int, ListNode*>;

        struct Compare {
            bool operator()(const NodePair& a, const NodePair& b) const {
                return a.first > b.first;
            }
        };

        ListNode ans = ListNode();
        ListNode* tmp = &ans;
        std::priority_queue<NodePair, std::vector<NodePair>, Compare> minHeap;

        for (ListNode* l : lists) {
            if (l != nullptr) {
                minHeap.push({l->val, l});
            }
        }

        while (minHeap.size() > 0) {
            ListNode* nxt = minHeap.top().second;
            minHeap.pop();
            tmp->next = nxt;
            tmp = tmp->next;
            nxt = nxt->next;

            if (nxt != nullptr) {
                minHeap.push({nxt->val, nxt});
            }
        }

        return ans.next;
    }
};
