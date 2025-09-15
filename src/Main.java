import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] board = new int[n][n];
        
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                board[i][j] = sc.nextInt();
            }
        }
        
        int mainDiag = 0;
        int secDiag = 0;
        
        for(int i = 0; i < n; i++) {
            mainDiag += board[i][i];
            secDiag += board[i][n - 1 - i];
        }
        
        System.out.println(mainDiag + " " + secDiag);
    }
}
