public class Main {
    public static void main(String[] args) {

        Product p1 = new Product(1, "Молоко", 60, "Продукты");
        Product p2 = new Product(2, "Хлеб", 30, "Продукты");
        Product p3 = new Product(1, "Молоко", 60, "Продукты");
        Product p4 = new Product(3, "Сыр", 150, "Продукты");


        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);


        System.out.println("p1 equals p3? " + p1.equals(p3));
        System.out.println("p1 equals p2? " + p1.equals(p2));
        System.out.println("p2 equals p4? " + p2.equals(p4));


        Order order1 = new Order("Иван Иванов", new Product[]{p1, p2});
        Order order2 = new Order("Иван Иванов", new Product[]{p1, p2});
        Order order3 = new Order("Петр Петров", new Product[]{p4, p2});
        Order order4 = new Order("Иван Иванов", new Product[]{p2, p1});


        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println(order4);

        System.out.println("order1 equals order2? " + order1.equals(order2));
        System.out.println("order1 equals order3? " + order1.equals(order3));
        System.out.println("order1 equals order4? " + order1.equals(order4));
        System.out.println("end");
    }
}