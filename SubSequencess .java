public class SubSequences{
    public static void sub(String str, int idx, String newStr,HashSet <String set>) {
        if (idx == str.length()) {
        	if(set.contains(newstr)) {
        		return;
        	}else
        	{
        		System.out.println(newstr);
        		set.add(newstr);
        		return;
        	}
            System.out.println(newStr);
            return;
        }
        char curChar = str.charAt(idx);
        // Include current character
        sub(str, idx + 1, newStr + curChar);
        // Exclude current character
        sub(str, idx + 1, newStr);
    }

    public static void main(String[] args) {
        String str = "aaa";
        HashSet<String> set=new HashSet<>();
        sub(str, 0,"",set);
    }
}
