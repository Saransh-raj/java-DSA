import java.util.*;
public class stringSecond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // String builder topic :- 
        StringBuilder s = new StringBuilder("Saransh");
        s.append("raj");
        System.out.println(s);

        StringBuilder sb = new StringBuilder("JAVA");
        sb.append(" PROGRAMMING");
        System.out.println(sb); // JAVA PROGRAMMING

        sb.reverse();
        System.out.println(sb); // GNIMMARGORP AVAJ

        System.out.println(sb.capacity()); // capacity = initial length + 16

        // setCharAt method
        StringBuilder str = new StringBuilder("Saransh");
        str.setCharAt(2, 'v');
        System.out.println(str);

        // reverse the string 
        int i=0, j=str.length()-1;
        while(i<=j){
            char temp1 = str.charAt(i);
            char temp2 = str.charAt(j);
            str.setCharAt(i, temp2);
            str.setCharAt(j, temp1);
            i++;
            j--;
        }
        System.out.println(str);

        
        str.deleteCharAt(3);
        System.out.println(str);

        sc.close();
    }
}