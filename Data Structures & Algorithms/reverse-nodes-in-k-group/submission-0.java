/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

/**
 * Definition for singly-linked list.
  * public class ListNode {
   *     int val;
    *     ListNode next;
     *     ListNode() {}
      *     ListNode(int val) { this.val = val; }
       *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
        * }
         */
         class Solution {
             public ListNode reverseKGroup(ListNode head, int k) {
                     if (head == null || k <= 1) {
                                 return head;
                                         }

                                                 ListNode dummy = new ListNode(0, head);
                                                         ListNode prevGroupEnd = dummy;

                                                                 while (true) {
                                                                             // 1. Check if there are at least k nodes left
                                                                                         ListNode groupEnd = prevGroupEnd;
                                                                                                     for (int i = 0; i < k && groupEnd != null; i++) {
                                                                                                                     groupEnd = groupEnd.next;
                                                                                                                                 }
                                                                                                                                             if (groupEnd == null) {
                                                                                                                                                             break;
                                                                                                                                                                         }

                                                                                                                                                                                     ListNode groupStart = prevGroupEnd.next;
                                                                                                                                                                                                 ListNode nextGroupStart = groupEnd.next;

                                                                                                                                                                                                             // 2. Reverse [groupStart ... groupEnd] in-place
                                                                                                                                                                                                                         ListNode prev = nextGroupStart;
                                                                                                                                                                                                                                     ListNode curr = groupStart;
                                                                                                                                                                                                                                                 while (curr != nextGroupStart) {
                                                                                                                                                                                                                                                                 ListNode next = curr.next;
                                                                                                                                                                                                                                                                                 curr.next = prev;
                                                                                                                                                                                                                                                                                                 prev = curr;
                                                                                                                                                                                                                                                                                                                 curr = next;
                                                                                                                                                                                                                                                                                                                             }

                                                                                                                                                                                                                                                                                                                                         // 3. Reconnect with surrounding list
                                                                                                                                                                                                                                                                                                                                                     prevGroupEnd.next = groupEnd;
                                                                                                                                                                                                                                                                                                                                                                 prevGroupEnd = groupStart;
                                                                                                                                                                                                                                                                                                                                                                         }

                                                                                                                                                                                                                                                                                                                                                                                 return dummy.next;
                                                                                                                                                                                                                                                                                                                                                                                     }
                                                                                                                                                                                                                                                                                                                                                                                     }
