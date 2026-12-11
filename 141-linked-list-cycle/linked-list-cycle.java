/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {

        // HashSet<ListNode> visited_nodes = new HashSet<>();

        // ListNode curr_node = head;

        // while(curr_node != null){

        //     if(visited_nodes.contains(curr_node))
        //         return true;
        //     visited_nodes.add(curr_node);
        //     curr_node = curr_node.next;
        // }
        // return false;

        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){

            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast) return true;
        }

        return false;

        
    }
}