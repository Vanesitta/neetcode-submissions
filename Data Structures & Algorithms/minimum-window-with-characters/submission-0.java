class Solution {
        public String minWindow(String s, String t) {
                if (s == null || t == null || s.length() < t.length()) {
                            return "";
                                    }

                                            java.util.Map<Character, Integer> need = new java.util.HashMap<>();
                                                    for (char c : t.toCharArray()) {
                                                                need.put(c, need.getOrDefault(c, 0) + 1);
                                                                        }

                                                                                java.util.Map<Character, Integer> window = new java.util.HashMap<>();
                                                                                        int required = need.size();
                                                                                                int formed = 0;

                                                                                                        int left = 0;
                                                                                                                int minLen = Integer.MAX_VALUE;
                                                                                                                        int bestLeft = 0;

                                                                                                                                for (int right = 0; right < s.length(); right++) {
                                                                                                                                            char c = s.charAt(right);
                                                                                                                                                        window.put(c, window.getOrDefault(c, 0) + 1);

                                                                                                                                                                    if (need.containsKey(c) && window.get(c).intValue() == need.get(c).intValue()) {
                                                                                                                                                                                    formed++;
                                                                                                                                                                                                }

                                                                                                                                                                                                            while (left <= right && formed == required) {
                                                                                                                                                                                                                            int currentLen = right - left + 1;
                                                                                                                                                                                                                                            if (currentLen < minLen) {
                                                                                                                                                                                                                                                                minLen = currentLen;
                                                                                                                                                                                                                                                                                    bestLeft = left;
                                                                                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                                                                                                    char drop = s.charAt(left);
                                                                                                                                                                                                                                                                                                                                    window.put(drop, window.get(drop) - 1);
                                                                                                                                                                                                                                                                                                                                                    if (need.containsKey(drop) && window.get(drop) < need.get(drop)) {
                                                                                                                                                                                                                                                                                                                                                                        formed--;
                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                        left++;
                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                                                                                                                                                    return minLen == Integer.MAX_VALUE ? "" : s.substring(bestLeft, bestLeft + minLen);
                                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                                        }
