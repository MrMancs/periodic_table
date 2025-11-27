package com.example.periodic_table;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Scanner;

public class PeriodicTableController implements Initializable {
    public List<Element> elements;
    public GridPane periodicGrid;


    public void readCsv(String filename) throws FileNotFoundException {
        elements = new ArrayList<>();
        File fin = new File(filename);
        Scanner sfin = new Scanner(fin);
        String firstline = sfin.nextLine();
        while (sfin.hasNextLine()) {
            String fileline = sfin.nextLine();
            elements.add(new Element(fileline));
        }
        sfin.close();
        System.out.println("Elements: " + elements.size());
    }

    public void addElement(
            GridPane grid,
            int atomicNum,
            int col, int row,
            Color color,
            String symbol,
            String name
    ) {
        Rectangle rect = new Rectangle(60, 50);
        rect.setStroke(Color.BLACK);
        rect.setFill(color);
        rect.setArcHeight(8);
        rect.setArcWidth(8);

        grid.add(rect, col, row);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        try {
            readCsv("periodic-table-data.csv");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        //place and show elements on view

        // TODO - place an element dynamically

        // TODO - clear static content from here and from template!
        // place and show an element:
        addElement(periodicGrid, 5, 13, 2, Color.web("#FFB5B5"), "B", "Boron");
    }
}