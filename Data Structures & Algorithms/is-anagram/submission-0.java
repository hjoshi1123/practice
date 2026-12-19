class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        HashMap<Character, Integer> map = new HashMap<Character, Integer>();
        for(int i = 0; i<s.length(); i++) {
            if(map.containsKey(s.charAt(i))) {
                int count = map.get(s.charAt(i));
                map.put(s.charAt(i), count + 1);
            } else {
                map.put(s.charAt(i), 1);
            }
        }
        for(int j = 0; j<t.length(); j++) {
            if(map.containsKey(t.charAt(j))) {
                int count = map.get(t.charAt(j));
                if (count == 0) return false;
                map.put(t.charAt(j), count - 1);
            } else {
                return false;
            }
        }
        return true;
    }
}
