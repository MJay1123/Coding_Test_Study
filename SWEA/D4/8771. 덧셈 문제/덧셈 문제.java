import java.util.*;
import java.io.*;

class Solution {
    static int N, A, B;
	public static void main(String args[]) throws Exception	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder sb = new StringBuilder();
        int T = Integer.parseInt(br.readLine());
        for(int tc=1; tc<=T; tc++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            A = Integer.parseInt(st.nextToken());
            B = Integer.parseInt(st.nextToken());
            long answer = 0;
            if(N == 1){
                if(A == B){
                    answer = 1;
                } else {
                    answer = 0;
                }
            } else if(B < A){
                answer = 0;
            } else {
                long count = N - 2;
                long max = count * B;
                long min = count * A;
                answer = max - min + 1;
            }
            sb.append("#").append(tc).append(" ").append(answer).append("\n");
		}
        bw.write(sb.toString());
        bw.flush();
	}
}