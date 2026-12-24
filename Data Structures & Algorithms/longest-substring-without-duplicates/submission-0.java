
class Solution {
    public int lengthOfLongestSubstring(String s) {
            Set<Character> window = new HashSet<>();
                    int left = 0;
                            int maxLen = 0;

                                    for (int right = 0; right < s.length(); right++) {
                                                char c = s.charAt(right);

                                                            // Shrink window from the left until `c` is no longer a duplicate
                                                                        while (window.contains(c)) {
                                                                                        window.remove(s.charAt(left));
                                                                                                        left++;
                                                                                                                    }

                                                                                                                                window.add(c);
                                                                                                                                            maxLen = Math.max(maxLen, right - left + 1);
                                                                                                                                                    }

                                                                                                                                                            return maxLen;
                                                                                                                                                                }
                                                                                                                                                                }