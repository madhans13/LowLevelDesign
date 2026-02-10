import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Solution {
//    public static int[][] matrixReshape(int[][] mat, int r, int c) {
//        int[][] ans=new int[r][c];
//        int curr=mat.length*mat[0].length;
//        int des=r*c;
//        if(des>curr){
//            return mat;
//        }
//        int row=0;
//        int col=0;
//        for(int i=0;i<mat.length;i++){
//            for(int j=0;j<mat[0].length;j++){
//                if(row<r && col<c){
//                    ans[row][col]=mat[i][j];
//                    col++;
//                }
//                if(col>=c){
//                    row++;
//                    col=0;
//                }
//
//            }
//
//        }
//        return ans;
//    }
    public static ArrayList<Integer> matching(String str, String pattern, int[] lps){
        int i=0;
        int j=0;
        int start=0;
        ArrayList<Integer> ans=new ArrayList<>();
        while(i<str.length() && j<pattern.length()){
            if(str.charAt(i)==pattern.charAt(j)){
                i++;
                j++;
            }
            else{
                if(j != 0){  // ✅ ADD THIS CHECK!
                    j = lps[j-1];
                }
                else{
                    i++;  // ✅ Move to next character in text
                }
            }
            if(j==pattern.length()){
                ans.add(i-j);
                j=lps[j-1];
            }
        }
        return ans;
    }
    public static int[] lps(String pattern){
        int i=1;
        int length=0;
        int[] lps=new int[pattern.length()];
        int m=pattern.length();
        while(i<m){
            if(pattern.charAt(i)==pattern.charAt(length)){
                length++;
                lps[i]=length;
                i++;

            }
            else{
                if(length!=0){
                    length=lps[length-1];
                }
                else{
                    lps[i]=0;
                    i++;
                }
            }
        }
        return lps;
    }
    public static int minimumCost(int[] cost) {
        int ans=0;
        Arrays.sort(cost);
        int index=cost.length/3;
        int j=cost.length-1;
        for(int i=0;i<index;i++){
            ans+=cost[j]+cost[j-1];
            j-=2;
        }
        if(j<0 && j!=-2){
            j+=2;
        }
        if(j==0){
            return ans;
        }
        while(j>=0){

            ans+=cost[j--];
        }
        return ans;
    }
    public static boolean isIsomorphic(String s, String t) {
        HashMap<Character, List<Integer>> map1=new HashMap<>();
        HashMap<Character,List<Integer>> map2=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch1=s.charAt(i);
            char ch2=t.charAt(i);
            List<Integer> list = map1.getOrDefault(ch1, new ArrayList<>());
            list.add(i);
            map1.put(ch1, list);
            List<Integer> list2 = map2.getOrDefault(ch2, new ArrayList<>());
            list2.add(i);
            map2.put(ch2, list2);
        }
        for(int i=0;i<s.length();i++){
            char ch1=s.charAt(i);
            char ch2=t.charAt(i);
            System.out.println(map1.get(ch1));
            System.out.println(map2.get(ch2));
        }
        return true;
    }
    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        for(int i=0;i<flowerbed.length;i++){
            if(flowerbed[i]==0 && i>0 && i!=flowerbed.length-1){
                if(flowerbed[i-1]==0 && flowerbed[i+1]==0){
                    n-=1;
                    flowerbed[i]=1;
                }
            }
            else if(i==0){
                if(flowerbed[i+1]==0){
                    n-=1;
                    flowerbed[i]=1;
                }
            }
            else if(i==flowerbed.length-1){
                if(flowerbed[i-1]==0){
                    n-=1;
                    flowerbed[i]=1;
                }
            }
        }
        if(n==0){
            return true;
        }
        return false;
    }
    public static int[] constructTransformedArray(int[] nums) {
        int[] ans=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            int index=i+num;
            if(index<0){
                index=nums.length+index;
            }
            ans[i]=nums[index];
        }
        return ans;
    }
    public static void main(String[] args) {
//        int[] lps=lps("AAAABAAAAAB");
//        System.out.println("lps"+Arrays.toString(lps));
//        ArrayList<Integer> list=matching("BABABABABCABABCABAB","ABABCABAB",lps);
//        System.out.println(list);
//        System.out.println(minimumCost(new int[]{1,2,3}));
        int[] ans=constructTransformedArray(new int[]{3,-2,1,1});
        System.out.println(Arrays.toString(ans));

    }
}
