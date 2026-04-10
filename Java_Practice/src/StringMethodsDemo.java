import java.util.Arrays;

public class StringMethodsDemo {
    public static void main(String[] args) {
        System.out.println("=== STRING CLASS METHODS DEMONSTRATION ===\n");

        String str = "Hello World";
        String str2 = "hello world";
        String str3 = "  Java Programming  ";

        // 1. length() - Returns the length of the string
        System.out.println("1. length() - Get string length:");
        System.out.println("   \"" + str + "\" length: " + str.length());
        System.out.println();

        // 2. charAt(int index) - Returns character at specified index
        System.out.println("2. charAt() - Get character at index:");
        System.out.println("   Character at index 0: " + str.charAt(0));
        System.out.println("   Character at index 6: " + str.charAt(6));
        System.out.println();

        // 3. substring(int beginIndex) - Returns substring from beginIndex to end
        System.out.println("3. substring(beginIndex) - Extract substring:");
        System.out.println("   From index 6: \"" + str.substring(6) + "\"");
        System.out.println();

        // 4. substring(int beginIndex, int endIndex) - Returns substring from begin to
        // end-1
        System.out.println("4. substring(beginIndex, endIndex):");
        System.out.println("   From index 0 to 7: \"" + str.substring(0, 7) + "\"");
        System.out.println();

        // 5. concat(String str) - Concatenates specified string to the end
        System.out.println("5. concat() - Concatenate strings:");
        String concatenated = str.concat(" Java");
        System.out.println("   Result: \"" + concatenated + "\"");
        System.out.println();

        // 6. equals(Object obj) - Compares string content (case-sensitive)
        System.out.println("6. equals() - Compare strings (case-sensitive):");
        System.out.println("   \"" + str + "\".equals(\"" + str2 + "\"): " + str.equals(str2));
        System.out.println("   \"" + str + "\".equals(\"Hello World\"): " + str.equals("Hello World"));
        System.out.println();

        // 7. equalsIgnoreCase(String str) - Compares ignoring case
        System.out.println("7. equalsIgnoreCase() - Compare ignoring case:");
        System.out.println("   \"" + str + "\".equalsIgnoreCase(\"" + str2 + "\"): " + str.equalsIgnoreCase(str2));
        System.out.println();

        // 8. compareTo(String str) - Compares strings lexicographically
        System.out.println("8. compareTo() - Lexicographic comparison:");
        System.out.println("   \"Apple\".compareTo(\"Banana\"): " + "Apple".compareTo("Banana"));
        System.out.println("   \"Banana\".compareTo(\"Apple\"): " + "Banana".compareTo("Apple"));
        System.out.println("   \"Apple\".compareTo(\"Apple\"): " + "Apple".compareTo("Apple"));
        System.out.println();

        // 9. compareToIgnoreCase(String str) - Compares ignoring case
        System.out.println("9. compareToIgnoreCase():");
        System.out.println("   \"apple\".compareToIgnoreCase(\"APPLE\"): " + "apple".compareToIgnoreCase("APPLE"));
        System.out.println();

        // 10. toLowerCase() - Converts all characters to lowercase
        System.out.println("10. toLowerCase() - Convert to lowercase:");
        System.out.println("    \"" + str + "\" -> \"" + str.toLowerCase() + "\"");
        System.out.println();

        // 11. toUpperCase() - Converts all characters to uppercase
        System.out.println("11. toUpperCase() - Convert to uppercase:");
        System.out.println("    \"" + str + "\" -> \"" + str.toUpperCase() + "\"");
        System.out.println();

        // 12. trim() - Removes leading and trailing whitespace
        System.out.println("12. trim() - Remove leading/trailing spaces:");
        System.out.println("    Before: \"" + str3 + "\" (length: " + str3.length() + ")");
        System.out.println("    After:  \"" + str3.trim() + "\" (length: " + str3.trim().length() + ")");
        System.out.println();

        // 13. strip() - Removes leading and trailing whitespace (Java 11+,
        // Unicode-aware)
        System.out.println("13. strip() - Remove whitespace (Unicode-aware):");
        System.out.println("    Result: \"" + str3.strip() + "\"");
        System.out.println();

        // 14. stripLeading() - Removes leading whitespace (Java 11+)
        System.out.println("14. stripLeading() - Remove leading whitespace:");
        System.out.println("    Result: \"" + str3.stripLeading() + "\"");
        System.out.println();

        // 15. stripTrailing() - Removes trailing whitespace (Java 11+)
        System.out.println("15. stripTrailing() - Remove trailing whitespace:");
        System.out.println("    Result: \"" + str3.stripTrailing() + "\"");
        System.out.println();

        // 16. startsWith(String prefix) - Checks if string starts with prefix
        System.out.println("16. startsWith() - Check if starts with prefix:");
        System.out.println("    Starts with \"Hello\": " + str.startsWith("Hello"));
        System.out.println("    Starts with \"World\": " + str.startsWith("World"));
        System.out.println();

        // 17. startsWith(String prefix, int offset) - Checks from offset
        System.out.println("17. startsWith(prefix, offset):");
        System.out.println("    Starts with \"World\" at index 6: " + str.startsWith("World", 6));
        System.out.println();

        // 18. endsWith(String suffix) - Checks if string ends with suffix
        System.out.println("18. endsWith() - Check if ends with suffix:");
        System.out.println("    Ends with \"World\": " + str.endsWith("World"));
        System.out.println("    Ends with \"Hello\": " + str.endsWith("Hello"));
        System.out.println();

        // 19. contains(CharSequence s) - Checks if string contains sequence
        System.out.println("19. contains() - Check if contains substring:");
        System.out.println("    Contains \"Wo\": " + str.contains("Wo"));
        System.out.println("    Contains \"Java\": " + str.contains("Java"));
        System.out.println();

        // 20. indexOf(String str) - Returns first occurrence index
        System.out.println("20. indexOf() - Find first occurrence:");
        System.out.println("    Index of \"o\": " + str.indexOf("o"));
        System.out.println("    Index of \"World\": " + str.indexOf("World"));
        System.out.println("    Index of \"xyz\": " + str.indexOf("xyz"));
        System.out.println();

        // 21. indexOf(String str, int fromIndex) - Finds from specified index
        System.out.println("21. indexOf(str, fromIndex):");
        System.out.println("    Index of \"o\" from position 5: " + str.indexOf("o", 5));
        System.out.println();

        // 22. lastIndexOf(String str) - Returns last occurrence index
        System.out.println("22. lastIndexOf() - Find last occurrence:");
        String testStr = "hello hello world";
        System.out.println("    Last index of \"hello\" in \"" + testStr + "\": " + testStr.lastIndexOf("hello"));
        System.out.println();

        // 23. lastIndexOf(String str, int fromIndex) - Searches backward from index
        System.out.println("23. lastIndexOf(str, fromIndex):");
        System.out.println("    Last index of \"o\" before position 5: " + str.lastIndexOf("o", 5));
        System.out.println();

        // 24. replace(char oldChar, char newChar) - Replaces all occurrences of
        // character
        System.out.println("24. replace(char, char) - Replace characters:");
        System.out.println("    Replace 'o' with 'a': \"" + str.replace('o', 'a') + "\"");
        System.out.println();

        // 25. replace(CharSequence target, CharSequence replacement) - Replaces
        // substring
        System.out.println("25. replace(String, String) - Replace substring:");
        System.out.println("    Replace \"World\" with \"Java\": \"" + str.replace("World", "Java") + "\"");
        System.out.println();

        // 26. replaceAll(String regex, String replacement) - Replaces using regex
        System.out.println("26. replaceAll() - Replace using regex:");
        String phoneNumber = "123-456-7890";
        System.out.println("    Remove dashes: \"" + phoneNumber.replaceAll("-", "") + "\"");
        System.out.println("    Replace digits with X: \"" + phoneNumber.replaceAll("\\d", "X") + "\"");
        System.out.println();

        // 27. replaceFirst(String regex, String replacement) - Replaces first match
        System.out.println("27. replaceFirst() - Replace first occurrence:");
        System.out.println("    Replace first 'o': \"" + str.replaceFirst("o", "0") + "\"");
        System.out.println();

        // 28. split(String regex) - Splits string into array
        System.out.println("28. split() - Split string into array:");
        String csv = "apple,banana,cherry,date";
        String[] fruits = csv.split(",");
        System.out.println("    Split \"" + csv + "\": " + Arrays.toString(fruits));
        System.out.println();

        // 29. split(String regex, int limit) - Splits with limit
        System.out.println("29. split(regex, limit) - Split with limit:");
        String[] limited = csv.split(",", 2);
        System.out.println("    Split with limit 2: " + Arrays.toString(limited));
        System.out.println();

        // 30. join(CharSequence delimiter, CharSequence... elements) - Joins strings
        System.out.println("30. join() - Join strings with delimiter:");
        String joined = String.join(", ", "Apple", "Banana", "Cherry");
        System.out.println("    Joined: \"" + joined + "\"");
        System.out.println();

        // 31. toCharArray() - Converts string to character array
        System.out.println("31. toCharArray() - Convert to char array:");
        char[] chars = "ABC".toCharArray();
        System.out.println("    Char array: " + Arrays.toString(chars));
        System.out.println();

        // 32. getBytes() - Converts string to byte array
        System.out.println("32. getBytes() - Convert to byte array:");
        byte[] bytes = "Hello".getBytes();
        System.out.println("    Byte array: " + Arrays.toString(bytes));
        System.out.println();

        // 33. isEmpty() - Checks if string length is 0
        System.out.println("33. isEmpty() - Check if empty:");
        System.out.println("    \"\".isEmpty(): " + "".isEmpty());
        System.out.println("    \"Hello\".isEmpty(): " + "Hello".isEmpty());
        System.out.println();

        // 34. isBlank() - Checks if string is empty or contains only whitespace (Java
        // 11+)
        System.out.println("34. isBlank() - Check if blank:");
        System.out.println("    \"   \".isBlank(): " + "   ".isBlank());
        System.out.println("    \"Hello\".isBlank(): " + "Hello".isBlank());
        System.out.println();

        // 35. repeat(int count) - Repeats string n times (Java 11+)
        System.out.println("35. repeat() - Repeat string:");
        System.out.println("    \"Ha\".repeat(3): \"" + "Ha".repeat(3) + "\"");
        System.out.println();

        // 36. format(String format, Object... args) - Formats string
        System.out.println("36. format() - Format string:");
        String formatted = String.format("Name: %s, Age: %d, Score: %.2f", "Alice", 25, 95.5);
        System.out.println("    " + formatted);
        System.out.println();

        // 37. valueOf() - Converts different types to String
        System.out.println("37. valueOf() - Convert to String:");
        System.out.println("    valueOf(123): \"" + String.valueOf(123) + "\"");
        System.out.println("    valueOf(true): \"" + String.valueOf(true) + "\"");
        System.out.println("    valueOf(3.14): \"" + String.valueOf(3.14) + "\"");
        System.out.println();

        // 38. matches(String regex) - Checks if string matches regex
        System.out.println("38. matches() - Check if matches regex:");
        System.out.println("    \"12345\".matches(\"\\\\d+\"): " + "12345".matches("\\d+"));
        System.out.println("    \"abc123\".matches(\"\\\\d+\"): " + "abc123".matches("\\d+"));
        System.out.println();

        // 39. regionMatches() - Compares regions of strings
        System.out.println("39. regionMatches() - Compare regions:");
        String str1 = "Hello World";
        String str21 = "World Peace";
        boolean match = str1.regionMatches(6, str21, 0, 5);
        System.out.println("    Regions match: " + match);
        System.out.println();

        // 40. intern() - Returns canonical representation from string pool
        System.out.println("40. intern() - Get from string pool:");
        String s1 = new String("Hello");
        String s2 = s1.intern();
        String s3 = "Hello";
        System.out.println("    s1 == s2: " + (s1 == s2));
        System.out.println("    s2 == s3: " + (s2 == s3));
        System.out.println();

        // 41. codePointAt(int index) - Returns Unicode code point at index
        System.out.println("41. codePointAt() - Get Unicode code point:");
        System.out.println("    Code point of 'A': " + "ABC".codePointAt(0));
        System.out.println();

        // 42. lines() - Returns stream of lines (Java 11+)
        System.out.println("42. lines() - Split into lines stream:");
        String multiline = "Line 1\nLine 2\nLine 3";
        System.out.println("    Line count: " + multiline.lines().count());
        System.out.println();
    }
}