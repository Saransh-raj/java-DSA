import java.util.ArrayList;
import java.util.Collections;
public class list {
    public static void main(String[] args) {
        ArrayList<Integer> arrList = new ArrayList<>();

        arrList.add(20);
        arrList.add(30);
        arrList.add(40);
   
        System.out.println(arrList.get(2)); // arrList[2] = 40

        arrList.set(1,35); // set at index 1 arrList[1] = 35
        System.out.println(arrList.get(1)); //arrList[1] = 35

        arrList.remove(0);  // remove the element at present at index 0

        System.out.println(arrList.size()); // print the size of the list is 2 b'coz index 0 is removed

        // printing the element of the arrayList
        for(int ele : arrList){
            System.out.print(ele+" ");
        }

        System.out.println();

        // one more method is used print the element of the list (using for loop)
        int n = arrList.size();
        for(int i=0;i<n;i++){
            System.out.print(arrList.get(i)+" ");
        }

        System.out.println();

        arrList.add(1,50); // used to shift the element in the list O/P :- [35, 50, 40]
        System.out.println(arrList); // it also print the arrlist without using any loop

        Collections.reverse(arrList); // reverse the list using framework
        System.out.print(arrList);

        System.out.println();
        
        // one more way to reverse using swap code
        int i = 0, j = arrList.size()-1;
        while(i<j){
            int temp = arrList.get(i);
            arrList.set(i,arrList.get(j));
            arrList.set(j,temp);
            i++;
            j--;
        }
        System.out.println(arrList);
    }
}