class Solution {
    public boolean halvesAreAlike(String s) {
        int mid = s.length()/2;
      int   first = 0;
       int secound = 0;
        for(int i = 0 ; i < mid ; i++){
            char ch = s.charAt(i);
                if(isVowel(s.charAt(i))){
               first++;
                }
        }
        for(int i = mid ; i <  s.length(); i++){
            char ch = s.charAt(i);
            if(isVowel(s.charAt(i))){
                secound++;
            }
        }
        return first == secound;

    }
private boolean isVowel(char ch){
    if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
        ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ){
            return true;
        }
        return false;
}
}