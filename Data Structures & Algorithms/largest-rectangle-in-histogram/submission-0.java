class Solution {
    public int largestRectangleArea(int[] heights) {
            int maxArea = 0;
                    // Stack stores pairs of [startIndex, height]
                            Stack<int[]> stack = new Stack<>();

                                    for (int i = 0; i < heights.length; i++) {
                                                int start = i;
                                                            
                                                                        // Pop taller bars and calculate their max possible area
                                                                                    while (!stack.isEmpty() && stack.peek()[1] > heights[i]) {
                                                                                                    int[] top = stack.pop();
                                                                                                                    int index = top[0];
                                                                                                                                    int height = top[1];
                                                                                                                                                    
                                                                                                                                                                    maxArea = Math.max(maxArea, height * (i - index));
                                                                                                                                                                                    start = index; // Current shorter bar can extend left to this index
                                                                                                                                                                                                }
                                                                                                                                                                                                            
                                                                                                                                                                                                                        stack.push(new int[]{start, heights[i]});
                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                        // Compute areas for remaining bars that extended all the way to the end
                                                                                                                                                                                                                                                for (int[] pair : stack) {
                                                                                                                                                                                                                                                            int index = pair[0];
                                                                                                                                                                                                                                                                        int height = pair[1];
                                                                                                                                                                                                                                                                                    maxArea = Math.max(maxArea, height * (heights.length - index));
                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                    return maxArea;
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                        