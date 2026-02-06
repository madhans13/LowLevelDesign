package zoho;

import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        int p1=0;
        int p2=arr.length-1;
        int area=0;
        while(p1<arr.length && p2>=0){
            int height=Math.min(arr[p1],arr[p2]);
            int width=p2-p1;
            area=Math.max(area,height*width);
            if(arr[p1]<arr[p2]){
                p1++;
            }
            else{
                p2--;
            }
        }
        System.out.println(area);
    }
}
