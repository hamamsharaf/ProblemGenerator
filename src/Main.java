import java.io.*;
public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());

        while (t-- > 0) {
            String[] nm = br.readLine().split(" ");
            int n = Integer.parseInt(nm[0]);
            int m = Integer.parseInt(nm[1]);

            String problems = br.readLine();

            int[] freq = new int[7];
            for (int i = 0; i < n; i++) {
                char c = problems.charAt(i);
                freq[c - 'A']++;
            }

            int additional = 0;
            for (int i = 0; i < 7; i++) {
                if (freq[i] < m) {
                    additional += (m - freq[i]);
                }
            }

            System.out.println(additional);
        }
    }
}