class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        HashMap<Character, Integer> f = new HashMap<>();
        int i =0, j=0;
        int ans = 0, tmp = 0;
        while(j<n) {
            char ch = s.charAt(j);
            f.put(ch, f.getOrDefault(ch, 0) + 1);

            while (f.get(ch) > 1) {
                f.put(s.charAt(i), f.get(s.charAt(i))-1);
                i++;
            }
            
            ans = Math.max(ans, j-i+1);
            j++;
        }
        return ans;
    }
}
