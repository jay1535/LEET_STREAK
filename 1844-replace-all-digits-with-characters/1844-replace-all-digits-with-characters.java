class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        for(int i = 0; i < s.length(); i++){
            if(i%2==0){
                sb.append(s.charAt(i));
            }
            else{
               int dig = Character.getNumericValue(s.charAt(i));
               char prev = s.charAt(i-1);
               char replacement = (char)(prev + dig);
               sb.append(replacement);
            }
        }
        return sb.toString();
    }
}