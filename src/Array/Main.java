package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Arrayss arr= new Arrayss();
        int []num={3,7,8,4,9,2,12};
        Arrays.sort(num);
        arr.traversal(num);


        int result =arr.binarySearch(num,12,0,num.length-1);
        if(result !=-1)
            System.out.println("Value found at index:"+result);
        else
            System.out.println("value not found");


//     for(int e:num)
//         System.out.println(e);

    }
}