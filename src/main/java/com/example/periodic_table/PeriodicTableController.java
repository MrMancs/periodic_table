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
import java.util.*;

public class PeriodicTableController implements Initializable {
    public boolean isRunningTest = false;

    public List<Element> elements;

    public int[][] posMatrix = {
            {1,1},
    };

    public Map<Integer, Integer[]> posMap = Map.of(1, new Integer[] {1,1});

    public Map<String, Integer[]> symbolPosMap = Map.of(
            "H", new Integer[]{1, 1},
            "He", new Integer[]{1, 18},
            "Li", new Integer[]{2, 1},
            "Be", new Integer[]{2, 2}
    );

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

        Label symbolLabel = null;
        if (!isRunningTest) symbolLabel = new Label(symbol);
        if (!isRunningTest) symbolLabel.setTranslateX(25);
        if (!isRunningTest) symbolLabel.setTranslateY(-10);
        if (!isRunningTest) symbolLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: black; -fx-font-size: 16px;");

        Label nameLabel = null;
        if (!isRunningTest) nameLabel = new Label(name);
        if (!isRunningTest) nameLabel.setTranslateX(3);
        if (!isRunningTest) nameLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: black;");

        if (!isRunningTest) grid.add(rect, col, row);
        if (!isRunningTest) grid.add(symbolLabel, col, row);
        if (!isRunningTest) grid.add(nameLabel, col, row);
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
        //addElement(periodicGrid, 5, 13, 2, Color.web("#FFB5B5"), "B", "Boron");

        for(int i = 0; i < 4; i++){
            Element element = elements.get(i);
            addElement(periodicGrid, element.atomicNumber, symbolPosMap.get(element.symbol)[1], symbolPosMap.get(element.symbol)[0], element.cpkColor, element.symbol, element.name);
        }
    }
}