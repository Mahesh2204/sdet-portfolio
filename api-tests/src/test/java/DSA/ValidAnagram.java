package DSA;

import java.util.HashMap;

public class ValidAnagram {

    static boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
            return false;
       HashMap<Character,Integer>first=new HashMap<>();
       HashMap<Character,Integer>second=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            char b=t.charAt(i);
            first.put(a, first.getOrDefault(a,0)+1);
            second.put(b, second.getOrDefault(b,0)+1);
        }
        return first.equals(second);
    }
    public static void main(String[] args){
        System.out.println(isAnagram("silent","listen"));
        System.out.println(isAnagram("abb","aab"));

    }
}
