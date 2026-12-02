class Solution {
    int[] parent;
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for(int i =0;i<n;i++){
            parent[i] =i;
        }
        for(List<Integer> p : pairs){
            union(p.get(0),p.get(1));
        }
        Map<Integer,PriorityQueue<Character>> map = new HashMap<>();
        for(int i =0;i<n;i++){
            int root = find(i);
            map.computeIfAbsent(root,k -> new PriorityQueue<>()).offer(s.charAt(i));
        }
        StringBuilder sb = new StringBuilder();
        for(int i =0;i<n;i++){
            sb.append(map.get(find(i)).poll());
        }
        return sb.toString();
    }
    private int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    private void union(int a,int b){
        int ra  = find(a);
        int rb = find(b);
        if(ra != rb){
            parent[ra] = rb;
        }
    }
}