class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set = new HashSet<>(wordList);
        if(!set.contains(endWord)) return 0;

        int ans = 1;

        HashSet<String> beginSet = new HashSet<>();
        HashSet<String> endSet = new HashSet<>();
        beginSet.add(beginWord);
        endSet.add(endWord);
        set.remove(beginWord);
        set.remove(endWord);

        while(!beginSet.isEmpty() && !endSet.isEmpty()){
            if(beginSet.size() > endSet.size()){
                HashSet<String> temp = beginSet;
                beginSet = endSet;
                endSet = temp;
            }
            HashSet<String> next = new HashSet<>();

            for(String curr : beginSet){
                char arr[] = curr.toCharArray();

                for(int i = 0; i<arr.length ; i++){
                    char original = arr[i];

                    for(char a = 'a'; a<='z' ; a++){
                        arr[i] = a;

                        String newWord = new String(arr);

                        if(endSet.contains(newWord)){
                            return ans+1;
                        }

                        if(set.contains(newWord)){
                            set.remove(newWord);
                            next.add(newWord);
                        }
                    }
                    arr[i] = original;
                }
            }
            ans++;
            beginSet = next;
        }
        return 0;
    }
}