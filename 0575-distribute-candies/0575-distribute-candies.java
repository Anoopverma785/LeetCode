class Solution {
    public int distributeCandies(int[] candyType) {
       Set<Integer> uniqueTypes = new HashSet<>();
        int maxAllowed = candyType.length / 2;
        
        for (int candy : candyType) {
            uniqueTypes.add(candy);
            if (uniqueTypes.size() == maxAllowed) {
                return maxAllowed;
            }
        }
        
        return uniqueTypes.size();
 
    }
}