package Strings;

public class Q1961_Check_If_String_Is_a_Prefix_of_Array {

    public boolean isPrefixString(String s, String[] words) {

        StringBuilder sb = new StringBuilder();

        for (String str : words) {

            sb.append(str);

            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }

            if (sb.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
