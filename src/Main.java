import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        // Generics = A concept where you can write a class, interface, or method
        //            that is compatible with different data types
        //            <T> <U> type parameter (placeholder that gets replaced with a real type)
        //            <String>, <Boolean>, <Integer> type argument (specifies the type)

        Box<Integer> box = new Box<>();
        box.setItem(2);
        System.out.println(box.getItem() + " box of ");

        Product<String, Double> product = new Product<>("Apple", 50.9);
        System.out.println(product.item + " " +product.price);
    }
}
