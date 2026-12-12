import java.util.ArrayList;
import java.util.List;

class Solution {
    private final List<String> ans = new ArrayList<>();
    private final StringBuilder sb = new StringBuilder();
    private int n;

    public List<String> validStrings(int n) {
        this.n = n;
        dfs();
        return ans;
    }

    private void dfs() {
        if (sb.length() == n) {
            ans.add(sb.toString());
            return;
        }

        if (sb.length() == 0 || sb.charAt(sb.length() - 1) == '1') {
            sb.append('0');
            dfs();
            sb.deleteCharAt(sb.length() - 1);
        }

        sb.append('1');
        dfs();
        sb.deleteCharAt(sb.length() - 1);
    }
}
