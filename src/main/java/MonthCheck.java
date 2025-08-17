import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MonthCheck {

    public static List<Integer> test(String substring) {
        return Arrays.stream(Month.values())
                .map(Month::toString)
                .filter(name -> name.contains(substring))
                .map(String::length)
                .distinct()
                .collect(Collectors.toList());
    }


    public static void main(String[] args) {
        System.out.println(test("J"));
    }

}
