
package Exercise;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static Figure[] savedFigures = new Figure[0];

    public static void main(String[] args) {

        int choice = -1;

        while (choice != 0) {
            showMenu();

            System.out.print("Выберите пункт: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    calculateTriangle();
                    break;
                case 2:
                    showProgramInfo();
                    break;
                case 3:
                    showDeveloperInfo();
                    break;
                case 4:
                    calculateRectangle();
                    break;
                case 5:
                    showOopDemo();
                    break;
                case 6:
                    sortFigures();
                    break;
                case 7:
                    showReports();
                    break;
                case 0:
                    System.out.println("Выход из программы");
                    break;
                default:
                    System.out.println("Неверный пункт меню!");
            }
        }

        scanner.close();
    }

    public static void showMenu() {
        System.out.println("\nГЛАВНОЕ МЕНЮ");
        System.out.println("1. Выполнить расчёт площади треугольника");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выполнить расчёт площади прямоугольника");
        System.out.println("5. Демонстрация ООП (ПР_4)");
        System.out.println("6. Сортировка сохранённых фигур (ПР_5)");
        System.out.println("7. Сформировать отчёт по фигурам (ПР_6)");
        System.out.println("0. Выход");
    }

    public static void calculateTriangle() {
        double[] sides = inputSides();

        if (sides != null) {
            Figure triangle = new Triangle(
                    sides[0], sides[1], sides[2]
            );

            printResult(triangle);
            saveFigure(triangle);
        }
    }

    public static double[] inputSides() {
        while (true) {
            double[] sides = new double[3];

            System.out.println("\nВведите стороны треугольника");
            System.out.println("Введите 0 вместо первой стороны для возврата");

            System.out.print("A: ");
            sides[0] = scanner.nextDouble();

            if (sides[0] == 0) {
                return null;
            }

            System.out.print("B: ");
            sides[1] = scanner.nextDouble();

            System.out.print("C: ");
            sides[2] = scanner.nextDouble();

            if (checkSides(sides)) {
                return sides;
            }

            System.out.println("Повторите ввод сторон");
        }
    }

    public static boolean checkSides(double[] sides) {
        double a = sides[0];
        double b = sides[1];
        double c = sides[2];

        if (!Double.isFinite(a) || !Double.isFinite(b)
                || !Double.isFinite(c)
                || a <= 0 || b <= 0 || c <= 0) {
            System.out.println("Ошибка: стороны должны быть положительными числами!");
            return false;
        }

        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Ошибка: такого треугольника не существует!");
            return false;
        }

        return true;
    }

    public static void calculateRectangle() {
        while (true) {
            System.out.println("\nВведите размеры прямоугольника");
            System.out.println("Введите 0 вместо высоты для возврата");

            System.out.print("Высота: ");
            double height = scanner.nextDouble();

            if (height == 0) {
                return;
            }

            System.out.print("Ширина: ");
            double width = scanner.nextDouble();

            if (!Double.isFinite(height) || !Double.isFinite(width)
                    || height <= 0 || width <= 0) {
                System.out.println("Ошибка: размеры должны быть положительными!");
                continue;
            }

            Figure rectangle = new Rectangle(height, width);

            printResult(rectangle);
            saveFigure(rectangle);
            return;
        }
    }

    public static void printResult(Figure figure) {
        System.out.println(figure.getDescription());
        System.out.printf("Площадь: %.2f%n", figure.calculateArea());
    }

    public static void saveFigure(Figure figure) {
        savedFigures = Arrays.copyOf(
                savedFigures, savedFigures.length + 1
        );

        savedFigures[savedFigures.length - 1] = figure;
    }

    public static void sortFigures() {
        if (savedFigures.length == 0) {
            System.out.println("Сохранённых фигур пока нет!");
            return;
        }

        System.out.println("\nИсходный массив");
        printFigures(savedFigures);

        Figure[] sortedFigures = Arrays.copyOf(
                savedFigures, savedFigures.length
        );

        Arrays.sort(sortedFigures);

        System.out.println("\nСортировка по площади");
        printFigures(sortedFigures);
    }

    public static void printFigures(Figure[] figures) {
        for (int i = 0; i < figures.length; i++) {
            System.out.println("\nФигура №" + (i + 1));
            printResult(figures[i]);
        }
    }

    public static void showOopDemo() {
        Figure figure = new Triangle(3, 4, 5);

        Figure[] figures = {
                figure,
                new Rectangle(4, 6),
                new Triangle(5, 5, 6),
                new Rectangle(2, 8)
        };

        System.out.println("\nДемонстрация ООП (ПР_4)");
        printFigures(figures);

        System.out.println("\nМетод toString()");
        System.out.println(figures[0].toString());
        System.out.println(figures[1].toString());

        System.out.println("\nМетод equals()");

        Figure triangle2 = new Triangle(3, 4, 5);

        System.out.println("Треугольники равны: "
                + figure.equals(triangle2));

        System.out.println("Треугольник и прямоугольник равны: "
                + figure.equals(figures[1]));

        System.out.println("\nМетод hashCode()");

        System.out.println("Хеш-код первого: " + figure.hashCode());
        System.out.println("Хеш-код второго: " + triangle2.hashCode());

        System.out.println("Хеш-коды равны: "
                + (figure.hashCode() == triangle2.hashCode()));
    }

    public static void showReports() {

        if (savedFigures.length == 0) {
            System.out.println("Сохранённых фигур пока нет!");
            return;
        }

        System.out.println("\nОтчет по фигурам:");

        FigureService.printReports(savedFigures);
    }

    public static void showProgramInfo() {
        System.out.println("\nПрограмма вычисляет площади геометрических фигур.");
        System.out.println("Треугольник: формула Герона.");
        System.out.println("Прямоугольник: высота * ширина.");
        System.out.println("Фигуры можно сохранять и сортировать по площади.");
        System.out.println("Сортировка реализована через Comparable.");
        System.out.println("Типы фигур представлены перечислением FigureType.");
        System.out.println("Отчёты представлены записями FigureReport.");
    }

    public static void showDeveloperInfo() {
        System.out.println("Разработчик: Щербаков Данил Сергеевич");
    }
}
