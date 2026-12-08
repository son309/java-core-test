import java.util.*;

public class Main {

    public static List<String> maskEmails(List<String> list) {
        List<String> result = new ArrayList<>();
        for (String s : list) {
            int last = s.lastIndexOf('@');
            if (last >= 0) {
                // bỏ hết '@' phía trước, giữ lại 1 '@' cuối và thay phần sau bằng "..."
                String prefix = s.substring(0, last).replace("@", "");
                result.add(prefix + "@...");
            }
        }
        return result;
    }

    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList(
            "Java", "JavaCore", "List", "ArrayList",
            "tran.the.dung@vsi-international.com",
            "dungtt@gmail.com",
            "d@ung@vsi-international.com",
            "VietSoftw@re@vsi-international.com",
            "@@@gmail.com"));

        System.out.println(maskEmails(list));
    }
}
