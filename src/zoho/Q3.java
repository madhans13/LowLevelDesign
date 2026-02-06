package zoho;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int R=sc.nextInt();
        int C=sc.nextInt();
        int[][] arr=new int[R][C];
        int[] rowZeroes=new int[arr.length];
        int[] colZeroes=new int[arr[0].length];
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                arr[i][j]=sc.nextInt();
            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if(arr[i][j]==0) {
                    rowZeroes[i]++;
                    colZeroes[j]++;
                }
            }
        }
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if(arr[i][j]==1){
                    if(rowZeroes[i]==arr[i].length-1 && colZeroes[j]==arr.length-1){
                        count++;
                    }
                }
            }
        }

        System.out.println(count);
    }
}
