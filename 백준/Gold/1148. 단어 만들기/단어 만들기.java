import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringBuilder sb = new StringBuilder();
		HashSet<String> hs = new HashSet<>();
		while(true) {
			String str = br.readLine();
			if(str.length() == 1 && str.charAt(0) == '-') {
				break;
			}
			hs.add(str);
		}
		int[][] alphabets = new int [hs.size()][26];
		int temp=0; 
		for(String str : hs) {
			for(int j=0; j<str.length(); j++) {
				int index = str.charAt(j) - 'A';
				alphabets[temp][index]++;
			}
//			System.out.println(str);
//			System.out.println(Arrays.toString(alphabets[temp]));
			temp++;
		}
		while(true) {
			String board = br.readLine();
			if(board.length() == 1 && board.charAt(0) == '#') {
				break;
			}
//			System.out.println("board : " + board);
			
			int[] boardAlphabets = new int[26];
			for(int i=0; i<board.length(); i++) {
				int index = board.charAt(i) - 'A';
				boardAlphabets[index]++;
			}
//			System.out.println("boardAlphabets : " + Arrays.toString(boardAlphabets));
			
			int[] counts = new int[26];
			Arrays.fill(counts, -1);
			for(int i=0; i<board.length(); i++) {
				counts[board.charAt(i) - 'A'] = 0;
			}
			for(int i=0; i<alphabets.length; i++) {
				boolean possible = getPossible(boardAlphabets, alphabets[i]);
				if(possible) {
					for(int j=0; j<26; j++) {
						if(alphabets[i][j] > 0) {
							counts[j]++;
						}
					}
				}
			}			
//			System.out.println("counts : " + Arrays.toString(counts));
			
			int min = 200000;
			int max = 0;
			for(int i=0; i<board.length(); i++) {
				int index = board.charAt(i) - 'A';
				min = Math.min(min, counts[index]);
				max = Math.max(max, counts[index]);
			}
//			System.out.println("min : " + min + ", max : " + max);
			
			for(int i=0; i<26; i++) {
				if(counts[i] == min) {
					char ch = (char)('A' + i);
					sb.append(ch);
				}
			}
			sb.append(" ").append(min).append(" ");
			for(int i=0; i<26; i++) {
				if(counts[i] == max) {
					char ch = (char)('A' + i);
					sb.append(ch);
				}
			}
			sb.append(" ").append(max).append("\n");
		}
		bw.write(sb.toString());
		bw.flush();
	}
	public static boolean getPossible(int[] boardAlphabets, int[] alphabet) {
		for(int i=0; i<26; i++) {
			if(boardAlphabets[i] >= alphabet[i]) {
				continue;
			} else {
				return false;
			}
		}
		return true;
	}
}
