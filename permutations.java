public class permutations {
    public static void permut(String str, String permu) { // ← static added
        if (str.length() == 0) {
            System.out.println(permu);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char curChar = str.charAt(i);
            String newstr = str.substring(0, i) + str.substring(i + 1);
            permut(newstr, permu + curChar); // static call is valid now
        }
    }

    public static void main(String[] args) {
        String str = "abc";
        permut(str, ""); // valid static call
    }
}
