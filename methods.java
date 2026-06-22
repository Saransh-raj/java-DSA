// A method in Java is a block of code inside a class that performs a specific task and is executed when it is called.

public class methods {

    // method creation in java name (hey)
    public static void hey(){
        name();  // calling name method
        System.out.println("Hello i am a method");
    }

    public static void name(){
        System.out.println("My name is SARANSH RAJ");
        branch(); // calling branch method
    }

    public static void branch(){
        System.out.println("My branch is B.Tech");
    }

    public static void sum(int a,int b){//parameterized method(it's use to do the sum of two no.by passing argumrnt)
        System.out.println(a+b);
    }

    public static void max(int a,int b,int c){ //give the maximum of three digit using built-in method
        System.out.println(Math.max(a, Math.max(b,c)));
    }

    public static int returnType(){ // method using int return type
        System.out.println("It return something");
        return 5; // returnType method value is 5
    }
    public static void main(String[] args) {

        System.out.println(Math.sqrt(6)); // square of the number

        System.out.println(Math.cbrt(5)); // square of the number

        

        System.out.println(Math.ceil(4.254)); // give the number is in b/w 4 and 5 so it return 5

        System.out.println(Math.min(23,43)); // give the minimum from both the value same we can use max

        System.out.println(Math.pow(2, 6)); // power of the number like 2 to the power 6

        hey(); // calling method inside main method

        sum(34, 78);  // calling sum method and passing argument in sum method 

        max(34, 87, 23); // calling max method

        System.out.println(returnType()); // printing returnType method with return value of 5
    }
}