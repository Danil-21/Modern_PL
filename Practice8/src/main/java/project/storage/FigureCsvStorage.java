package project.storage;

import project.model.Figure;
import project.model.Triangle;
import project.model.Rectangle;
import project.exception.InvalidFigureException;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import java.awt.*;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class FigureCsvStorage {

    private static final Path FILE = Path.of("data", "figures.csv");

    public static void save(Figure[] figures) throws IOException {

        Files.createDirectories(FILE.getParent());

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader("type", "param1", "param2", "param3")
                .get();

        try (BufferedWriter writer =
                    Files.newBufferedWriter(FILE,StandardCharsets.UTF_8);
            CSVPrinter printer = new CSVPrinter(writer, format)) {

            for (Figure figure : figures) {

                if (figure instanceof Triangle triangle) {
                    printer.printRecord(
                            "TRIANGLE",
                            triangle.getA(),
                            triangle.getB(),
                            triangle.getC()
                    );

                } else if (figure instanceof Rectangle rectangle) {
                    printer.printRecord(
                            "RECTANGLE",
                            rectangle.getHeight(),
                            rectangle.getWidth(),
                            ""
                    );
                }
            }
        }
    }

    public static Figure[] load() throws IOException {

        if (!Files.exists(FILE)) {
            return new Figure[0];
        }

        ArrayList<Figure> figures = new ArrayList<>();

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        try (Reader reader =
                     Files.newBufferedReader(FILE, StandardCharsets.UTF_8);
             CSVParser parser = format.parse(reader)) {

            for (CSVRecord record : parser) {

                String type = record.get("type");
                double first = Double.parseDouble(record.get("param1"));
                double second = Double.parseDouble(record.get("param2"));

                switch (type) {

                    case "TRIANGLE":
                        double third =
                                Double.parseDouble(record.get("param3"));

                        figures.add(new Triangle(first, second, third));
                        break;

                    case "RECTANGLE":
                        figures.add(new Rectangle(first, second));
                        break;

                    default:
                        throw new IOException(
                                "Неизвестный тип фигуры в CSV: " + type);
                }
            }

        } catch (IllegalArgumentException | InvalidFigureException e) {
            throw new IOException(
                    "Некорректные данные в файле figures.csv: "
                            + e.getMessage(), e);
        }

        return figures.toArray(new Figure[0]);
    }
}
