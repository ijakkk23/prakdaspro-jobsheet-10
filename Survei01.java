import java.util.Scanner;

public class Survei01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] survei = new int[10][6];

        for (int i = 0; i < 10; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < 6; j++) {
                System.out.print("Input nilai pertanyaan ke-" + (j + 1) + ": ");
                survei[i][j] = sc.nextInt();
            }
        }
    }
}