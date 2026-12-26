class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set = new HashSet<>();
for (int i = 0; i < bulbs.size(); i++) {
    int b = bulbs.get(i);
    if (set.contains(b)) set.remove(b);
    else set.add(b);
}
List<Integer> ans = new ArrayList<>(set);
Collections.sort(ans);
return ans;
    }
}