class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<bulbs.size();i++)
        {
            if(hs.contains(bulbs.get(i)))
            {
                hs.remove(bulbs.get(i));
            }
            else
            {
                hs.add(bulbs.get(i));
            }
        }
        List<Integer> li = new ArrayList<>(hs);
       Collections.sort(li);
        return li;
    }
}