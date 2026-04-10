public class ReverseWords {

    public static void main(String[] args) {
        reverseSentence("Hello World from Java");
    }

    // public static void reverseSentence(String sentence) {
    // String[] words = sentence.split(" ");
    // String reversed = "";
    // for (int i = words.length - 1; i >= 0; i--) {
    // reversed += words[i];
    // if (i > 0)
    // reversed += " ";
    // }
    // System.out.println(reversed);
    // }

    public static void reverseSentence(String sentence) {

        String[] words = sentence.split(" ");

        String reversed = "";

        for (int i = words.length - 1; i >= 0; i--) {
            reversed += words[i];
            if (i > 0) {
                reversed += " ";
            }
        }
        System.out.println(reversed);

    }

}
