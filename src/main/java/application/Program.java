package application;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Program {
    public static void main(String[] args) {
        List<Integer> MyInts = Arrays.asList(7, 14, 21);
        List<Double> MyDoubles = Arrays.asList(7.5, 30.0, 72.0);
        List<Object> MyObjts = new ArrayList<>();

        copy(MyInts, MyObjts);
        printList(MyObjts);
        copy(MyDoubles, MyObjts);
        printList(MyObjts);
    }

    public static void copy(List<? extends Number> source, List<? super Number> destiny) {
        for (Number listNumber : source)
            destiny.add(listNumber);

    }

    public static void printList(List<?> list) {
        for (Object listQualquer : list) {
            System.out.print(listQualquer + " ");

        }
        System.out.println();
    }
}
