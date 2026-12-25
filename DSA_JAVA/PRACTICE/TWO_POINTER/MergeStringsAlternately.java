public class MergeStringsAlternately {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder res = new StringBuilder();
        int n = min(word1.length(), word2.length());
        
        for (int i = 0; i<n; i++) {
            res.append(word1.charAt(i));
            res.append(word2.charAt(i));
        }
        if (word1.length() > n) {
            for (int i = n; i<word1.length(); i++) {
                res.append(word1.charAt(i));
            }
        }
        else if (word2.length() > n) {
            for (int i = n; i<word2.length(); i++) {
                res.append(word2.charAt(i));
            }
        }
        else {
            return res.toString();
        }

        return res.toString();
    }

    public int min(int a, int b) {
        if (a > b) {return b;}
        else if (a < b) {return a;}
        return a;
    }

    public static void main(String[] args) {
        var sol = new MergeStringsAlternately();
        var res = sol.mergeAlternately("aceg", "bdf");
        System.out.println(res);
    }
}
