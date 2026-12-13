package project.model;

import project.exception.InvalidFigureException;

import java.util.Objects;

public class Triangle extends Figure{

    private double a;
    private double b;
    private double c;

    public Triangle(double a, double b, double c) {
        super("Треугольник");

        if (!Double.isFinite(a) || !Double.isFinite(b)
                || !Double.isFinite(c)
                || a <= 0 || b <= 0 || c <= 0) {
            throw new InvalidFigureException(
                    "Стороны должны быть положительными числами");
        }

        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new InvalidFigureException(
                    "Такого треугольника не существует");
        }

        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double calculateArea() {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    @Override
    public FigureType getType() {
        return FigureType.TRIANGLE;
    }

    @Override
    public String getDescription() {
        return "Треугольник со сторонами: " + a + ", " + b + ", " + c;
    }

    @Override
    public String toString() {
        return "Triangle{" +
                "a=" + a +
                ", b=" + b +
                ", c=" + c +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Triangle triangle = (Triangle) o;
        return Double.compare(a, triangle.a) == 0 && Double.compare(b, triangle.b) == 0 && Double.compare(c, triangle.c) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), a, b, c);
    }
}
