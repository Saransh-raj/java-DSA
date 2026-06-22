import java.util.*;
public class string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "Saransh";
        System.out.println(s.charAt(3)); // a
        System.out.println(s.length()); // 7

        String str = "SARANSH RAJ";
        for(int i=0 ; i<str.length();i++){
            System.out.print(str.charAt(i));
        }
        System.out.println();

        // for checking the palindrome
        System.out.print("Enter a word: ");
        String stri = sc.next();
        String rev = "";
        for(int i = stri.length() - 1; i >= 0; i--){
            rev = rev + stri.charAt(i);
        }
        if(rev.equals(stri)){
            System.out.println("Palindrome");
        }
        else
            System.out.println("Not a Palindrome");

        // lexographically smaller :- ex -  raghav < saransh (see the ASCII value of first letter) , ex - Raghav < aditya (a - 97 and R - 82)
        String a = "saransh";
        String b = "raghav";
        System.out.println(a.compareTo(b)); // return 1 b'coz s is one greater than r  

        // concatenate in java string
        String x = "amrit";
        String y = "neha";

        x = x.concat(y);
        System.out.println(x);
        // System.out.println(x.concat(y)); <-- you can also write like this

        String z = "Saransh";
        z += " is doing coding ";
        z += 10; // this will also concatenate 
        System.out.println(z);

        System.out.println("roll "+10+" saransh marks "+ 99); // roll 10 saransh marks 99
        System.out.println('a'+2+ " hello i am DJ"); // 'a' = 97 and +2 = 99 o/p :- 99 hello i am DJ

        // how to convert integer to string
        System.out.print("Enter integer it which will convert to string: ");
        int num = sc.nextInt();
        String s1 = Integer.toString(num);  // it will convert into string
        System.out.println(s1);

        // how to convert string to integer
        String str2 = "1234567";
        int n = Integer.parseInt(str2); // converted to integer
        System.out.println(n + 1); // 1234568

        // how to conert string into array
        String str3 = "SARANSH";
        char[] arr = str3.toCharArray(); 
        for(char ele : arr){
            System.out.print(ele+ "");
        }System.out.println();

        // substring topic
        String str4 = "Sjaishankar";
        System.out.println(str4.substring(1,5)); // 1 to 4 (jais)

        // substring of character 
        String str5 = "Saransh";
        for(int i=0;i<str5.length();i++){
            for(int j=i+1;j<=str5.length();j++){
                System.out.println(str5.substring(i,j));
            }
        }

        // interning in string 
        String s3 = "hello";
        String s4 = "hello";
        System.out.println(s3==s4); // return True

        // without interning 
        String s5 = new String("hello");
        String s6 = new String("hello");
        System.out.println(s5==s6); // return False

        
        sc.close();
    }
}