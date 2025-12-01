package com.example.periodic_table;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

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

    );

    public void populateSymbolPosMap(){
        symbolPosMap = new HashMap<>();

// 1. periódus
        symbolPosMap.put("H",  new Integer[]{1, 1});
        symbolPosMap.put("He", new Integer[]{1, 18});

// 2. periódus
        symbolPosMap.put("Li", new Integer[]{2, 1});
        symbolPosMap.put("Be", new Integer[]{2, 2});
        symbolPosMap.put("B",  new Integer[]{2, 13});
        symbolPosMap.put("C",  new Integer[]{2, 14});
        symbolPosMap.put("N",  new Integer[]{2, 15});
        symbolPosMap.put("O",  new Integer[]{2, 16});
        symbolPosMap.put("F",  new Integer[]{2, 17});
        symbolPosMap.put("Ne", new Integer[]{2, 18});

// 3. periódus
        symbolPosMap.put("Na", new Integer[]{3, 1});
        symbolPosMap.put("Mg", new Integer[]{3, 2});
        symbolPosMap.put("Al", new Integer[]{3, 13});
        symbolPosMap.put("Si", new Integer[]{3, 14});
        symbolPosMap.put("P",  new Integer[]{3, 15});
        symbolPosMap.put("S",  new Integer[]{3, 16});
        symbolPosMap.put("Cl", new Integer[]{3, 17});
        symbolPosMap.put("Ar", new Integer[]{3, 18});

// 4. periódus
        symbolPosMap.put("K",  new Integer[]{4, 1});
        symbolPosMap.put("Ca", new Integer[]{4, 2});
        symbolPosMap.put("Sc", new Integer[]{4, 3});
        symbolPosMap.put("Ti", new Integer[]{4, 4});
        symbolPosMap.put("V",  new Integer[]{4, 5});
        symbolPosMap.put("Cr", new Integer[]{4, 6});
        symbolPosMap.put("Mn", new Integer[]{4, 7});
        symbolPosMap.put("Fe", new Integer[]{4, 8});
        symbolPosMap.put("Co", new Integer[]{4, 9});
        symbolPosMap.put("Ni", new Integer[]{4, 10});
        symbolPosMap.put("Cu", new Integer[]{4, 11});
        symbolPosMap.put("Zn", new Integer[]{4, 12});
        symbolPosMap.put("Ga", new Integer[]{4, 13});
        symbolPosMap.put("Ge", new Integer[]{4, 14});
        symbolPosMap.put("As", new Integer[]{4, 15});
        symbolPosMap.put("Se", new Integer[]{4, 16});
        symbolPosMap.put("Br", new Integer[]{4, 17});
        symbolPosMap.put("Kr", new Integer[]{4, 18});

// 5. periódus
        symbolPosMap.put("Rb", new Integer[]{5, 1});
        symbolPosMap.put("Sr", new Integer[]{5, 2});
        symbolPosMap.put("Y",  new Integer[]{5, 3});
        symbolPosMap.put("Zr", new Integer[]{5, 4});
        symbolPosMap.put("Nb", new Integer[]{5, 5});
        symbolPosMap.put("Mo", new Integer[]{5, 6});
        symbolPosMap.put("Tc", new Integer[]{5, 7});
        symbolPosMap.put("Ru", new Integer[]{5, 8});
        symbolPosMap.put("Rh", new Integer[]{5, 9});
        symbolPosMap.put("Pd", new Integer[]{5, 10});
        symbolPosMap.put("Ag", new Integer[]{5, 11});
        symbolPosMap.put("Cd", new Integer[]{5, 12});
        symbolPosMap.put("In", new Integer[]{5, 13});
        symbolPosMap.put("Sn", new Integer[]{5, 14});
        symbolPosMap.put("Sb", new Integer[]{5, 15});
        symbolPosMap.put("Te", new Integer[]{5, 16});
        symbolPosMap.put("I",  new Integer[]{5, 17});
        symbolPosMap.put("Xe", new Integer[]{5, 18});

// 6. periódus
        symbolPosMap.put("Cs", new Integer[]{6, 1});
        symbolPosMap.put("Ba", new Integer[]{6, 2});

// Lantanoidák → periódus 6, oszlop 3 (külön blokknak számítanak)
        symbolPosMap.put("La", new Integer[]{8, 4});
        symbolPosMap.put("Ce", new Integer[]{8, 5});
        symbolPosMap.put("Pr", new Integer[]{8, 6});
        symbolPosMap.put("Nd", new Integer[]{8, 7});
        symbolPosMap.put("Pm", new Integer[]{8, 8});
        symbolPosMap.put("Sm", new Integer[]{8, 9});
        symbolPosMap.put("Eu", new Integer[]{8, 10});
        symbolPosMap.put("Gd", new Integer[]{8, 11});
        symbolPosMap.put("Tb", new Integer[]{8, 12});
        symbolPosMap.put("Dy", new Integer[]{8, 13});
        symbolPosMap.put("Ho", new Integer[]{8, 14});
        symbolPosMap.put("Er", new Integer[]{8, 15});
        symbolPosMap.put("Tm", new Integer[]{8, 16});
        symbolPosMap.put("Yb", new Integer[]{8, 17});
        symbolPosMap.put("Lu", new Integer[]{8, 18});

        symbolPosMap.put("Hf", new Integer[]{6, 4});
        symbolPosMap.put("Ta", new Integer[]{6, 5});
        symbolPosMap.put("W",  new Integer[]{6, 6});
        symbolPosMap.put("Re", new Integer[]{6, 7});
        symbolPosMap.put("Os", new Integer[]{6, 8});
        symbolPosMap.put("Ir", new Integer[]{6, 9});
        symbolPosMap.put("Pt", new Integer[]{6, 10});
        symbolPosMap.put("Au", new Integer[]{6, 11});
        symbolPosMap.put("Hg", new Integer[]{6, 12});
        symbolPosMap.put("Tl", new Integer[]{6, 13});
        symbolPosMap.put("Pb", new Integer[]{6, 14});
        symbolPosMap.put("Bi", new Integer[]{6, 15});
        symbolPosMap.put("Po", new Integer[]{6, 16});
        symbolPosMap.put("At", new Integer[]{6, 17});
        symbolPosMap.put("Rn", new Integer[]{6, 18});

// 7. periódus
        symbolPosMap.put("Fr", new Integer[]{7, 1});
        symbolPosMap.put("Ra", new Integer[]{7, 2});

// Aktinoidák → periódus 7, külön blokk
        symbolPosMap.put("Ac", new Integer[]{9, 4});
        symbolPosMap.put("Th", new Integer[]{9, 5});
        symbolPosMap.put("Pa", new Integer[]{9, 6});
        symbolPosMap.put("U",  new Integer[]{9, 7});
        symbolPosMap.put("Np", new Integer[]{9, 8});
        symbolPosMap.put("Pu", new Integer[]{9, 9});
        symbolPosMap.put("Am", new Integer[]{9, 10});
        symbolPosMap.put("Cm", new Integer[]{9, 11});
        symbolPosMap.put("Bk", new Integer[]{9, 12});
        symbolPosMap.put("Cf", new Integer[]{9, 13});
        symbolPosMap.put("Es", new Integer[]{9, 14});
        symbolPosMap.put("Fm", new Integer[]{9, 15});
        symbolPosMap.put("Md", new Integer[]{9, 16});
        symbolPosMap.put("No", new Integer[]{9, 17});
        symbolPosMap.put("Lr", new Integer[]{9, 18});

        symbolPosMap.put("Rf", new Integer[]{7, 4});
        symbolPosMap.put("Db", new Integer[]{7, 5});
        symbolPosMap.put("Sg", new Integer[]{7, 6});
        symbolPosMap.put("Bh", new Integer[]{7, 7});
        symbolPosMap.put("Hs", new Integer[]{7, 8});
        symbolPosMap.put("Mt", new Integer[]{7, 9});
        symbolPosMap.put("Ds", new Integer[]{7, 10});
        symbolPosMap.put("Rg", new Integer[]{7, 11});
        symbolPosMap.put("Cn", new Integer[]{7, 12});
        symbolPosMap.put("Nh", new Integer[]{7, 13});
        symbolPosMap.put("Fl", new Integer[]{7, 14});
        symbolPosMap.put("Mc", new Integer[]{7, 15});
        symbolPosMap.put("Lv", new Integer[]{7, 16});
        symbolPosMap.put("Ts", new Integer[]{7, 17});
        symbolPosMap.put("Og", new Integer[]{7, 18});
    }

    @FXML public GridPane periodicGrid;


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

        populateSymbolPosMap();

        //place and show elements on view

        // TODO - place an element dynamically

        // TODO - clear static content from here and from template!
        // place and show an element:
        //addElement(periodicGrid, 5, 13, 2, Color.web("#FFB5B5"), "B", "Boron");
        System.out.println(elements.size());

        for(int i = 0; i < symbolPosMap.size(); i++){
            Element element = elements.get(i);
            addElement(periodicGrid, element.atomicNumber, symbolPosMap.get(element.symbol)[1] , symbolPosMap.get(element.symbol)[0], element.cpkColor, element.symbol, element.name);
        }
    }
}