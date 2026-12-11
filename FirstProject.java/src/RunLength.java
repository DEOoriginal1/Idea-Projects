public class RunLength {
    public static void main(String ... args){
        System.out.println(runLength("aaabbcc"));

    }




    public static String runLength(String word){
        int counter = 0;
        String letters = "";
        for(int index = 0; index < word.length(); index++){
            for(int count = 0; count < word.length(); count++) {
                if (word.charAt(index) == word.charAt(count) || word.charAt(index) < 2) {
                        counter++;
                }
            }
                    return word.charAt(index) + "" + counter;
        }
                    return word;
    }
}

