class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        
        List<List<String>> result = new ArrayList<>();
        int N = s1.length();
        int i = 0;

        while(i < N){
            if(s1.charAt(i) == s2.charAt(i)){
                i++;
                continue;
            }

            int start = i;

            while(i < N && s1.charAt(i) != s2.charAt(i)) i++;

            String sub1 = s1.substring(start, i);
            String sub2 = s2.substring(start, i);

            result.add(Arrays.asList(sub1, sub2));
        }

        return result;
        
    }
}