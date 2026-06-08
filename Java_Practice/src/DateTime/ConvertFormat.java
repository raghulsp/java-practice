import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ConvertFormat {

    public static void main(String[] args) {

        String input = "12-05-2026";
        System.out.println(LocalDate.parse(input, DateTimeFormatter.ofPattern("dd-MM-yyyy")).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
    }

}
