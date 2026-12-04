
class Solution {
    public String minWindow(String s, String t) {

        if(s.length() == 0 || t.length() == 0 || t.length() > s.length()){
            return "";
        }

        int count[] = new int[128];

        for(int i = 0; i < t.length(); i++){
            count[t.charAt(i)]++;
        }

        int missing = t.length();

        int beststart = 0;
        int bestlength = Integer.MAX_VALUE;

        int left = 0;

        for(int right = 0; right < s.length(); right++){

            char added = s.charAt(right);

            if(count[added] > 0){
                missing--;
            }

            count[added]--;

            while(missing == 0){

                int length = right - left + 1;

                if(length < bestlength){
                    bestlength = length;
                    beststart = left;
                }

                char removed = s.charAt(left);

                count[removed]++;

                if(count[removed] > 0){
                    missing++;
                }

                left++;
            }
        }

        return bestlength == Integer.MAX_VALUE
            ? ""
            : s.substring(beststart, beststart + bestlength);
    }
}
