package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
    int pastWeight = 10;
    int currentWeight =30;
    int result = currentWeight - pastWeight;
    System.out.println(result);
        // 問2
    int n = 50;
    int m = 3;
    int p = 10;
    int result2 = n - (m*p);
    System.out.println(result);
        // 問3
    String[] words = {"book","pen","car","computer"};
    int max = words[0].length();
    int min = words[0].length();
    for (int i = 0; i < words.length; i++) {
         int len = words[i].length();
    if (len > max){
        max = len;
     }
    if (len < min){
        min = len;
    }
    }
    int result3 = max - min;
    System.out.println(result3);
    }
}
