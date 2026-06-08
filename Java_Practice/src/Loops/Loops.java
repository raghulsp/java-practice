package Loops;

import java.util.*;

public class Loops {

    public static void main(String[] args) {

        /* int[] arr = {10,20, 30};
        int index = 0;
        for(int n : arr){
            System.out.println(index + " :"+ n);
            index++;
        } */

        List<Integer> list = new ArrayList<>(List.of(1,2,3));

        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {

            System.out.println(it.next());
                    
            
        }
        
    }

}
