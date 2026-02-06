package zoho;

import java.util.HashMap;
import java.util.Scanner;
import java.util.*;
public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        HashMap<Character, Integer> freq = new HashMap<>();
        for (char ch:str.toCharArray()) {
            freq.put(ch,freq.getOrDefault(ch,0)+1);
        }
        boolean check_odd=false;
        for (char ch:str.toCharArray()) {
            if(freq.get(ch)%2!=0){
                if(check_odd){
                    System.out.println("False");
                    return;
                }
                else{
                    check_odd=true;
                }

            }
        }
        System.out.println("True");

    }
}
