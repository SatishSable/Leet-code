class Solution {
    public boolean detectCapitalUse(String word) {
        int upperCount = 0;

        for(int i = 0; i < word.length() ; i++){
            char ch = word.charAt(i);

            if(ch >= 'A' && ch <= 'Z'){
                upperCount++;
            }
        }
        if(upperCount == word.length()){
            return true;
        }
        if(upperCount == 0){
            return true;
        }
        if(upperCount == 1 && word.charAt(0) >= 'A' && word.charAt(0) <= 'Z'){
            return true;
        }
        return false;
    }
}