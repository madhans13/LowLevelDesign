package zoho;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String S=sc.nextLine();
        String T=sc.nextLine();
        StringBuilder Sb=new StringBuilder(S);
        StringBuilder Sb2=new StringBuilder(T);
        String str1="";
        String str2="";
        removeChar(Sb);
        removeChar(Sb2);
        for(int i=0;i<Sb.length();i++){
            if(Character.isAlphabetic(Sb.charAt(i))){
                str1+=Sb.charAt(i);
            }
        }
        for(int i=0;i<Sb2.length();i++){
            if(Character.isAlphabetic(Sb2.charAt(i))){
                str2+=Sb2.charAt(i);
            }
        }
        System.out.println(str1 +"   "+str2);
        if(str1.equals(str2)){
            System.out.println("true");
        }
        else{
            System.out.println("False");
        }
    }
    public static StringBuilder removeChar(StringBuilder S){
        int p1=S.length()-1;
        int p2=S.length()-1;
        while(p1>=0 && p2>=0){
            char ch=S.charAt(p1);
            if(ch=='#'){
                while(p2>=0 && (S.charAt(p2)=='#' || S.charAt(p2)==' ' )){
                    p2--;
                }
                if(p2>=0) {
                    S.setCharAt(p1, ' ');
                    S.setCharAt(p2, ' ');
                }
                p1--;
            }
            else{
                p1--;
                p2--;
            }
        }
        return S;
    }
}
