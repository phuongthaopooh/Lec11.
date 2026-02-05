package Lec11_RestrictionsForStaticMethod;

public class Processor {
    int number = 40;

    public static void main(String[] args) {
        Processor p = new Processor(); 
        System.out.println(p.number);
    }
}
