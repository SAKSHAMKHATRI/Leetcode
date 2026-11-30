class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        HashSet<String>set1= new HashSet<>();
        HashSet<String>set2 = new HashSet<>();
        String[] a = s1.split(" ");
        String[] b = s2.split(" ");
        String[] st = new String[1000];
        for(int i=0;i<a.length;i++){
            if(set1.contains(a[i])) set2.add(a[i]);
            else set1.add(a[i]);
        }
        for(int i=0;i<b.length;i++){
            if(set1.contains(b[i])) set2.add(b[i]);
            else set1.add(b[i]);
        }
        ArrayList<String>ans = new ArrayList<>();
        for(String word:set1){
            if(!set2.contains(word)){
                ans.add(word);
            }
        }
        return ans.toArray(new String[0]);
    }
}