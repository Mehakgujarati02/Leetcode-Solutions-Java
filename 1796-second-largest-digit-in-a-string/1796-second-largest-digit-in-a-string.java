class Solution {
    public int secondHighest(String s) {
        HashMap<Integer, Integer> map= new HashMap<>();
        int index= 0;

        for(char c: s.toCharArray()){
            if(Character.isDigit(c)){
                int digit= Character.getNumericValue(c);
                map.put(index++, digit);

            }
        }

        int highest = -1;
        int secondHighest = -1;

        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
             int value = entry.getValue();

            if (value > highest) {
                secondHighest = highest;
                highest = value;
            }else if (value > secondHighest && value != highest) {
                secondHighest = value;
            }
                     
        }

        if(secondHighest == highest){
            return -1;
        }
        return secondHighest;
    }
}