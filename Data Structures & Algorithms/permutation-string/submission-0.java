class Solution {
        public boolean checkInclusion(String s1, String s2) {
                int n1 = s1.length();
                        int n2 = s2.length();
                                if (n1 > n2) {
                                            return false;
                                                    }

                                                            int[] count1 = new int[26];
                                                                    int[] count2 = new int[26];

                                                                            for (int i = 0; i < n1; i++) {
                                                                                        count1[s1.charAt(i) - 'a']++;
                                                                                                    count2[s2.charAt(i) - 'a']++;
                                                                                                            }

                                                                                                                    int matches = 0;
                                                                                                                            for (int i = 0; i < 26; i++) {
                                                                                                                                        if (count1[i] == count2[i]) {
                                                                                                                                                        matches++;
                                                                                                                                                                    }
                                                                                                                                                                            }

                                                                                                                                                                                    for (int i = 0; i < n2 - n1; i++) {
                                                                                                                                                                                                if (matches == 26) {
                                                                                                                                                                                                                return true;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                        int rightIdx = s2.charAt(i + n1) - 'a';
                                                                                                                                                                                                                                                    count2[rightIdx]++;
                                                                                                                                                                                                                                                                if (count2[rightIdx] == count1[rightIdx]) {
                                                                                                                                                                                                                                                                                matches++;
                                                                                                                                                                                                                                                                                            } else if (count2[rightIdx] - 1 == count1[rightIdx]) {
                                                                                                                                                                                                                                                                                                            matches--;
                                                                                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                                                                                                    int leftIdx = s2.charAt(i) - 'a';
                                                                                                                                                                                                                                                                                                                                                count2[leftIdx]--;
                                                                                                                                                                                                                                                                                                                                                            if (count2[leftIdx] == count1[leftIdx]) {
                                                                                                                                                                                                                                                                                                                                                                            matches++;
                                                                                                                                                                                                                                                                                                                                                                                        } else if (count2[leftIdx] + 1 == count1[leftIdx]) {
                                                                                                                                                                                                                                                                                                                                                                                                        matches--;
                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                                                                                                                                                    return matches == 26;
        }
}