public class Main {
    public static void main(String[] args) {

        vectore v = new vectore();

        v.add("планктом");
        v.add("прикольчик");
        v.add("пайп");

        v.print();

        v.remove(1); // удалим "собака"

        v.print();

        System.out.println("розмір: " + v.size());
    }
}