package pr2;

public class ProcessStrings implements StringProcessor {

    @Override
    public int countCharacters(String s) {
        return s.length();
    }

    @Override
    public String getOddCharacters(String s) {
        String result = "";

        for (int i = 0; i < s.length(); i += 2) {
            result += s.charAt(i);
        }

        return result;
    }

    @Override
    public String reverseString(String s) {
        String result = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            result += s.charAt(i);
        }

        return result;
    }
}
