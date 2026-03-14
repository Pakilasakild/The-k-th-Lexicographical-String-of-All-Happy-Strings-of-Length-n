import java.util.ArrayList;
import java.util.List;

public class GetHappyString {
    List<String> str = new ArrayList<>();
    StringBuilder path = new StringBuilder();
    char[] letters = {'a', 'b', 'c'};

    public String getHappyString(int n, int k) {
        str.clear();
        path.setLength(0);
        genString(n);
        return k <= str.size() ? str.get(k - 1) : "";
    }

    private void genString(int n) {
        if (path.length() == n) {
            str.add(path.toString());
            return;
        }

        for (char ch : letters) {
            if (path.length() == 0 || path.charAt(path.length() - 1) != ch) {
                path.append(ch);
                genString(n);
                path.deleteCharAt(path.length() - 1);
            }
        }
    }

    public GetHappyString() {
    }
}
