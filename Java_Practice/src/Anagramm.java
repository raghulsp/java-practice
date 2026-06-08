public class Anagramm{

    public static void main(String[] args) {
        System.out.println(areAnagrams("listen", "silent"));
    }

    public static boolean areAnagrams(String s1, String s2){


        int[] charCounts = new int[26];

        for(int i = 0; i < s1.length(); i++){

            int s1CharIndex = s1.charAt(i) - 'a';
            int s2CharIndex = s2.charAt(i) - 'a';

            charCounts[s1CharIndex]++;
            charCounts[s2CharIndex]--;

        }

        for(int count: charCounts){
            if(count != 0){
                return false;
            }
        }

        return true;
    }




}