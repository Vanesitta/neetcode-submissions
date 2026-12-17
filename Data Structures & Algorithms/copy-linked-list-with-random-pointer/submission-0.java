class Solution {
        public Node copyRandomList(Node head) {
                if (head == null) {
                            return null;
                                    }

                                            Map<Node, Node> map = new HashMap<>();

                                                    // Pass 1: Create a copy of every node and map original -> copy
                                                            Node curr = head;
                                                                    while (curr != null) {
                                                                                map.put(curr, new Node(curr.val));
                                                                                            curr = curr.next;
                                                                                                    }

                                                                                                            // Pass 2: Assign next and random pointers using the map
                                                                                                                    curr = head;
                                                                                                                            while (curr != null) {
                                                                                                                                        Node copy = map.get(curr);
                                                                                                                                                    copy.next = map.get(curr.next);
                                                                                                                                                                copy.random = map.get(curr.random);
                                                                                                                                                                            curr = curr.next;
                                                                                                                                                                                    }

                                                                                                                                                                                            return map.get(head);
                                                                                                                                                                                                }
                                                                                                                                                                                                }