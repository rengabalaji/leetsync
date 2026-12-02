class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String , Integer>map = new HashMap<>();
        List<String>list = new ArrayList<>();
        for(String s :words){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        list.addAll(map.keySet());

        Collections.sort(list ,(a,b) ->{
            int fa = map.get(a);
            int fb = map.get(b);
            if(fa!=fb)return fb-fa;
            return a.compareTo(b);
        });
       return list.subList(0,k);
    }
}