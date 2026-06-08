package Arrays;

import java.util.*;

public class AnagramPh {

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
            "4321321321"
        );

        List<List<String>> result = groupAnagrams(phoneNumbers);

        for (int i = 0; i < result.size() - 1; i++) {
            System.out.println("Anagram Group " + (i + 1) + ": " + result.get(i));
        }
        System.out.println("Leftover (no match): " + result.get(result.size() - 1));
        
    }

    public static List<List<String>> groupAnagrams(List<String> numbers){

        Map<String, List<String>> signatureToNumbersMap = new HashMap<>();

        for(String number : numbers){
            String signature = sortDigits(number);

            if(!signatureToNumbersMap.containsKey(signature)){
                signatureToNumbersMap.put(signature, new ArrayList<>());
            }

            signatureToNumbersMap.get(signature).add(number);
        }

        List<List<String>> anagramGroups = new ArrayList<>();
        List<String> leftOverNumbers = new ArrayList<>();

        for(List<String> group : signatureToNumbersMap.values()){
            if(group.size() > 1){
                anagramGroups.add(group);
            }
            else{
                leftOverNumbers.add(group.get(0));
            }
        }

        anagramGroups.add(leftOverNumbers);
        return anagramGroups;

    }



    public static String sortDigits(String number){
        char[] arr = number.toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }

}
