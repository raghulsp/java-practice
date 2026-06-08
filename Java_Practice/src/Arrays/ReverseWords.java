package Arrays;

public class ReverseWords {

    public static void main(String[] args) {
        String sentence = "This is words reverse program";
        sentence = reveseWords(sentence);
        System.out.println(sentence);

    }

    public static String reveseWords(String sentence){
        String[] words = sentence.trim().split("\\s+");

        int left = 0;
        int right = words.length - 1;

        while(left < right){
            String temp = words[left];
            words[left] = words[right];
            words[right] = temp;
            left++;
            right--;
        }

        return String.join(" ", words);
    }

}
