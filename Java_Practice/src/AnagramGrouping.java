import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class AnagramGrouping {

    public static void main(String[] args) {
        List<String> phoneNumbers = Arrays.asList(
                "9876543210",
                "0123456789",
                "1234567890",
                "1112223333",
                "3333221111", 
                "5556667777",
                "7776665555",
                "9998887776",
                "1231231234",
                "4321321321");

                

        List<List<String>> result = groupAnagrams(phoneNumbers);

        for (int i = 0; i < result.size() - 1; i++) {
            System.out.println("Group: " + (i + 1) + result.get(i));
            
        }

        System.out.println("Leftover Numbers: " + result.get(result.size() - 1));
    }

    public static List<List<String>> groupAnagrams(List<String> phoneNumbers) {
        Map<String, List<String>> signatureToNumbersMap = new HashMap<>();

        for (String phoneNumber : phoneNumbers) {
            String anagramSignature = sortNumberToDigits(phoneNumber);

            if (!signatureToNumbersMap.containsKey(anagramSignature)) {
                signatureToNumbersMap.put(anagramSignature, new ArrayList<>());
            }

            signatureToNumbersMap.get(anagramSignature).add(phoneNumber);
        }

        List<List<String>> anagramGroups = new ArrayList<>();
        List<String> leftoverNumbers = new ArrayList<>();

        for (List<String> group : signatureToNumbersMap.values()) {
            if (group.size() > 1) {
                anagramGroups.add(group);
            } else {
                leftoverNumbers.add(group.get(0));
            }
        }

        anagramGroups.add(leftoverNumbers);
        return anagramGroups;

    }

    public static String sortNumberToDigits(String phoneNumber) {
        char[] digits = phoneNumber.toCharArray();
        Arrays.sort(digits);
        return new String(digits);
    }

}
