public class Main {
    public static void main(String[] args) {

        //Task 1
        System.out.println("Задача 1");
        for (int i = 1; i <= 10; i++ ) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println();

        //Task 2
        System.out.println("Задача 2");
        for (byte b = 10; b >= 1; b-- ) {
            System.out.print( b + " ");
        }
        System.out.println();
        System.out.println();

        //Task 3
        System.out.println("Задача 3");
        for (short s = 0; s <= 17; s+=2 ) {
            System.out.print( s + " ");
        }
        System.out.println();
        System.out.println();

        //Task 4
        System.out.println("Задача 4");
        for (int c = 10; c >= -10; c--) {
            System.out.print(c + " ");
        }
        System.out.println();
        System.out.println();

        //Task 5
        System.out.println("Задача 5");
        for (int year = 1904; year <= 2096; year += 4) {
            System.out.println(year + " год является високосным");
        }
        System.out.println();

        //Task 6
        System.out.println("Задача 6");
        for (int seven = 7; seven <= 98; seven += 7) {
            System.out.print(seven + " ");
        }
        System.out.println();
        System.out.println();

        //Task 7
        System.out.println("Задача 7");
        for (int a = 1; a <= 512; a *= 2) {
            System.out.print(a + " ");
        }
        System.out.println();
        System.out.println();

        //Task 8
        System.out.println("Задача 8");
        int total = 0;
        int money = 29000;
        for (int m = 1; m <= 12; m ++) {
            total = total + money;
            System.out.println("Месяц " + m + ", сумма накоплений равна " + total + " рублей");
        }
        System.out.println();

        //Task 9
        System.out.println("Задача 9");
        float sum = 0.0f;
        float cash = 29000f;
        for (int m = 1; m <= 12; m ++) {
            sum = sum + (sum/100);
            sum = sum + cash;
            System.out.println("Месяц " + m + ", сумма накоплений равна " + sum + " рублей");
        }
        System.out.println();

        //Task 10
        System.out.println("Задача 10");
        int figure = 2;
        int result;
        for (int count = 1; count <= 10; count ++ ) {
            result = figure * count;
            System.out.println(figure + "*" + count + "=" + result);
        }



    }
}