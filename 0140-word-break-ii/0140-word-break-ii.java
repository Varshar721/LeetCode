class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        List<String> result = new ArrayList<>();
Set<String> set = new HashSet<>(wordDict);

return wordBreak(s, 0, set, new HashMap<>());
}

private List<String> wordBreak(String s, int start, Set<String> set, Map<Integer, List<String>> memo) {
    if (memo.containsKey(start)) {
        return memo.get(start);
    }

    List<String> result = new ArrayList<>();

    if (start == s.length()) {
        result.add("");
        return result;
    }

    for (int end = start + 1; end <= s.length(); end++) {
        String word = s.substring(start, end);

        if (set.contains(word)) {
            List<String> remaining = wordBreak(s, end, set, memo);

            for (String str : remaining) {
                if (str.isEmpty()) {
                    result.add(word);
                } else {
                    result.add(word + " " + str);
                }
            }
        }
    }

    memo.put(start, result);
    return result;

    }
}