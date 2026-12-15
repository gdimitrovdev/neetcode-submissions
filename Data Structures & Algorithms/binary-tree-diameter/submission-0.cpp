/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */

class Solution {
public:
    int diameterOfBinaryTree(TreeNode* root) {
        return helper(root).second;
    }

    pair<int, int> helper(TreeNode* root) {
        if (root == nullptr) return {0, 0};

        pair<int, int> leftSolution = helper(root->left);
        pair<int, int> rightSolution = helper(root->right);

        return {1 + max(leftSolution.first, rightSolution.first), max(max(leftSolution.second, rightSolution.second), leftSolution.first + rightSolution.first)};
    }
};
