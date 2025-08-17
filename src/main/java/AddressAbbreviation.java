import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AddressAbbreviation {


    // This is with contains method
    public String abbrToString(String text) {
        List<String> words = new ArrayList<>(Arrays.asList(text.split(" ")));

        for (int i = 0; i < words.size(); i++) {
            String word = words.get(i);
            if (word.length() <=4) {
                if (word.contains("Ave")) {
                    words.set(i, "Avenue");
                } else if (word.contains("St")) {
                    words.set(i, "Street");
                }
            }
        }

        return String.join(" ", words);
    }

    // This is with regEx
    public String abbrToStringWithRegEx(String text) {
        text = text.replaceAll("\\bAve\\b", "Avenue");

        text = text.replaceAll("\\bSt\\.?\\b", "Street");
        text = text.replaceAll("\\bStr\\b", "Street");

        return text;
    }



    public static void main(String[] args) {
        AddressAbbreviation addressAbbreviation = new AddressAbbreviation();
        System.out.println(addressAbbreviation.abbrToStringWithRegEx(
                "555 Straight Stave Ave, San Francisco, CA 94104 " +
                        "444 Ave Maria Stairway St., San Francisco, CA 94104" +
                        "9032 Flave Steep Str, San Francisco, CA 94104"
        ));
    }
}
