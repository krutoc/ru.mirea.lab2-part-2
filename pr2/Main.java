package pr2;

public class Main {
    public static void main(String[] args) {

        // Задания 1-3: движущийся прямоугольник
        System.out.println("=== MovableRectangle ===");

        MovablePoint point1 = new MovablePoint(0, 10, 2, 2);
        MovablePoint point2 = new MovablePoint(10, 0, 2, 2);

        MovableRectangle rectangle = new MovableRectangle(point1, point2);

        System.out.println("До движения:");
        System.out.println(rectangle);

        rectangle.moveRight();
        rectangle.moveUp();

        System.out.println("После движения:");
        System.out.println(rectangle);

        System.out.println("Одинаковая скорость: " + rectangle.SpeedTest());


        // Задание 4: математические функции
        System.out.println("\n=== MathFunc ===");

        MathFunc math = new MathFunc(3, 4);

        System.out.println("Модуль комплексного числа: " + math.abs());
        System.out.println("2 в степени 3: " + math.pow(2, 3));
        System.out.println("Длина окружности радиуса 5: "
                + math.circleLength(5));


        // Задания 5-6: обработка строк
        System.out.println("\n=== ProcessStrings ===");

        ProcessStrings processor = new ProcessStrings();

        String text = "Привет";

        System.out.println("Исходная строка: " + text);
        System.out.println("Количество символов: "
                + processor.countCharacters(text));
        System.out.println("Символы на нечётных позициях: "
                + processor.getOddCharacters(text));
        System.out.println("Перевёрнутая строка: "
                + processor.reverseString(text));


        // Задания 7-8: книги и журналы
        System.out.println("\n=== Printable ===");

        Printable[] printable = {
                new Book("Война и мир", "Лев Толстой"),
                new Magazine("Наука и жизнь"),
                new Book("Преступление и наказание", "Фёдор Достоевский"),
                new Magazine("Техника молодёжи"),
                new Book("Мастер и Маргарита", "Михаил Булгаков")
        };

        Book.printBooks(printable);
        Magazine.printMagazines(printable);

        System.out.println("\nВывод всех объектов:");

        for (Printable item : printable) {
            item.print();
        }
    }
}
