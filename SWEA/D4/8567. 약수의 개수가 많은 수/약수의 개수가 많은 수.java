import java.util.*;
import java.io.*;
class Solution {
	public static void main(String args[]) throws Exception	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder sb = new StringBuilder();
        int T = Integer.parseInt(br.readLine());
        boolean[] isPrime = new boolean[100001];
        List<Integer> primes = new ArrayList<>();
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;
        primes.add(1);
        for(int cur=2; cur<=100000; cur++){
            if(isPrime[cur]){
                primes.add(cur);
                for(int next=cur+cur; next <= 100000; next += cur){
                    isPrime[next] = false;
                }
            }
        }
        int[] counts = new int[100001];
        for(int i=1; i<=100000; i++){
            for(int temp = i; temp <= 100000; temp += i){
                counts[temp]++;
            }
        }
        int[] maxNumbers = new int[100001];
        int maxNum = 1;
        int maxCount = 1;
        for(int i=1; i<=100000; i++){
            int count = counts[i];
            if(count >= maxCount){
                maxCount = count;
                maxNum = i;
            }
            maxNumbers[i] = maxNum;
        }
        //System.out.println(primes);
        //System.out.println(Arrays.toString(counts));
        //System.out.println(Arrays.toString(maxNumbers));
		for(int tc=1; tc<=T; tc++){
            int N = Integer.parseInt(br.readLine());
            int answer = maxNumbers[N];
            sb.append("#").append(tc).append(" ").append(answer).append("\n");
        }
        bw.write(sb.toString());
        bw.flush();
	}
    public static int getCount(int num){
        int count = 0;
        for(int i=1; i<=num; i++){
            if(num % i == 0){
                count++;
            }
        }
        return count;
    }
}