package project.app;

import project.exception.FigureNotFoundException;
import project.exception.InvalidFigureException;
import project.model.Figure;
import project.model.FigureType;
import project.model.Rectangle;
import project.model.Triangle;
import project.service.FigureService;
import project.storage.FigureCsvStorage;

import java.util.Arrays;
import java.util.Scanner;
import java.io.IOException;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static Figure[] savedFigures = new Figure[0];

    public static void main(String[] args) {

        try {
            savedFigures = FigureCsvStorage.load();

            System.out.println("Загружено фигур: "
                    + savedFigures.length);
        } catch (IOException e) {
            System.out.println("Ошибка загрузки фигур: " + e.getMessage());
            System.out.println("Работа остановлена (без перезаписи)");
            return;
        }

        int choice = -1;

        while (choice != 0) {
            showMenu();

            choice = readInt("Выберите пункт: ");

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
                case 8:
                    showFigureByNumber();
                    break;
                case 9:
                    searchFigureByType();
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
        System.out.println("8. Найти фигуру по номеру (ПР_7)");
        System.out.println("9. Найти фигуру по типу (ПР_7)");
        System.out.println("0. Выход");
    }

    public static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число!");
            }
        }
    }

    public static double readDouble(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число, например 3.5!");
            }
        }
    }

    public static void calculateTriangle() {
        while (true) {
            double[] sides = inputSides();

            if (sides == null) {
                return;
            }

            if (!checkSides(sides)) {
                System.out.println("Повторите ввод сторон");
                continue;
            }

            try {
                Figure triangle = new Triangle(
                        sides[0], sides[1], sides[2]
                );

                printResult(triangle);
                saveFigure(triangle);
                return;
            } catch (InvalidFigureException e) {
                System.out.println("Ошибка фигуры: " + e.getMessage());
            }
        }
    }

    public static double[] inputSides() {
        double[] sides = new double[3];

        System.out.println("\nВведите стороны треугольника");
        System.out.println("Введите 0 вместо первой стороны для возврата");

        sides[0] = readDouble("A: ");

        if (sides[0] == 0) {
            return null;
        }

        sides[1] = readDouble("B: ");
        sides[2] = readDouble("C: ");

        return sides;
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

            double height = readDouble("Высота: ");

            if (height == 0) {
                return;
            }

            double width = readDouble("Ширина: ");

            try {
                Figure rectangle = new Rectangle(height, width);

                printResult(rectangle);
                saveFigure(rectangle);
                return;

            } catch (InvalidFigureException e) {
                System.out.println("Ошибка фигуры: " + e.getMessage());
                System.out.println("Повторите ввод размеров");
            }
        }
    }

    public static void printResult(Figure figure) {
        System.out.println(figure.getDescription());
        System.out.printf("Площадь: %.2f%n", figure.calculateArea());
    }

    public static void saveFigure(Figure figure) {
        Figure[] newFigures = Arrays.copyOf(
                savedFigures, savedFigures.length + 1
        );

        newFigures[newFigures.length - 1] = figure;

        try {
            FigureCsvStorage.save(newFigures);

            savedFigures = newFigures;

            System.out.println("Фигура сохранена в файл figures.csv");
        } catch (IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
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

    public static void showFigureByNumber() {
        if (savedFigures.length == 0) {
            System.out.println("Сохранённых фигур пока нет!");
            return;
        }

        int number = readInt("Введите номер фигуры: ");

        try {
            Figure figure = FigureService.getFigureByNumber(
                    savedFigures, number
            );

            System.out.println("Фигура найдена:");
            printResult(figure);

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Ошибка индекса: " + e.getMessage());
        }
    }

    public static void searchFigureByType() {
        if (savedFigures.length == 0) {
            System.out.println("Сохранённых фигур пока нет!");
            return;
        }

        System.out.println("\nВыберите тип фигуры:");
        System.out.println("1. Треугольник");
        System.out.println("2. Прямоугольник");

        int choice = readInt("Ваш выбор: ");

        FigureType type;

        switch (choice) {
            case 1:
                type = FigureType.TRIANGLE;
                break;

            case 2:
                type = FigureType.RECTANGLE;
                break;

            default:
                System.out.println("Неизвестный тип фигуры!");
                return;
        }

        try {
            Figure figure = FigureService.findFigureByType(
                    savedFigures, type
            );

            System.out.println("Фигура найдена:");
            printResult(figure);

        } catch (FigureNotFoundException e) {
            System.out.println("Ошибка поиска: " + e.getMessage());
        }
    }

    public static void showProgramInfo() {
        System.out.println("\nПрограмма вычисляет площади геометрических фигур.");
        System.out.println("Треугольник: формула Герона.");
        System.out.println("Прямоугольник: высота * ширина.");
        System.out.println("Фигуры можно сохранять и сортировать по площади.");
        System.out.println("Сортировка реализована через Comparable.");
        System.out.println("Типы фигур представлены перечислением FigureType.");
        System.out.println("Отчёты представлены записями FigureReport.");
        System.out.println("Добавлена обработка стандартных и собственных исключений.");
        System.out.println("Фигуры автоматически сохраняются в CSV-файл.");
        System.out.println("При запуске сохранённые фигуры восстанавливаются.");
    }

    public static void showDeveloperInfo() {
        System.out.println("Разработчик: Щербаков Данил Сергеевич");
    }
}
