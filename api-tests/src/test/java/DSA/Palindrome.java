package DSA;


public class Palindrome {

    //fn to add only alphanumeric character ascii char a-z=97-122 and 0-9 =48-57
    static String isLetterorDigit(String input){
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<input.length();i++){
            char c=input.charAt(i);
            if(Character.isLetterOrDigit(c))// us can use this or that to check((c>=97 && c<=122) || c>=48 && c<=57)
                sb.append(c);
        }
        return sb.toString();
    }
    static void palindrome(String input){
        String output=isLetterorDigit(input.toLowerCase());
        boolean isPalindrome=true;
        int left=0;
        int right=output.length()-1;
        while(left<=right){
            if((output.charAt(left)!=output.charAt(right))) {
                isPalindrome =false;
                break;
            }
            left++;
            right--;
        }
        if(isPalindrome==true){
            System.out.println("String "+output+"  is palindrome");
        }
        else
            System.out.println("String "+output+"  is not palindrome");
    }
    public static void main(String[] args){
        String i1="hello";
        String i2="Mad:am";
        String i3="M7ada7m";
        String i4="are you ready";
        String i5="Maam";
        palindrome(i1);
        palindrome(i2);
        palindrome(i3);
        palindrome(i4);
        palindrome(i5);
    }
}
