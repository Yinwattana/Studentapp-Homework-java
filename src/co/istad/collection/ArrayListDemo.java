//package co.istad.collection;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class ArrayListDemo {
//    public static void main(String[] args) {
//        List<Integer> numbers = new ArrayList<>();
//
//        numbers.add(100);
//        numbers.add(200);
//        numbers.add(300);
//
//        System.out.println(numbers.get(1));
//        //update array
//        numbers.set(1,2000);
//        numbers.add(2,250);
//        numbers.addFirst(300);
//
//        //delete array
//        //numbers.remove(Integer.valueOf(300));delete for one value
//        numbers.removeIf(integer -> integer.equals(300)); //delete for all values with 300
//        for (Integer number : numbers) {
//            System.out.println("for ArrayList: " + number);
//        }
//    }
//}
