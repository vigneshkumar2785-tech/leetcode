class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new HashSet<>();
        for(int b:bulbs)
        {
            if(set.contains(b))
            {
                set.remove(b);
            }
            else{
                set.add(b);
            }
        }
        List<Integer> bul = new ArrayList<>(set);
        Collections.sort(bul);
        return bul;
    }
}