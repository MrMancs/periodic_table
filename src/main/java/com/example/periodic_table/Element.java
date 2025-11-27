package com.example.periodic_table;

import javafx.scene.paint.Color;

public class Element {
    public int atomicNumber;
    public String symbol;
    public String name;
    public String atomicMass;

    public String cpkHexColor;
    public Color cpkColor;
    /*
    electronicConfiguration;
    electronegativity;
    atomicRadius;
    ionRadius;
    vanDelWaalsRadius;
    ionizationEnergy;
    electronAffinity;
    oxidationStates;
    standardState;
    bondingType;
    meltingPoint;
    boilingPoint;
    density;
    groupBlock;
    yearDiscovered;
    */

    public Element(String csvLine) {
        String[] split = csvLine.split(",");
        atomicNumber = Integer.parseInt(split[0]);
        symbol = split[1].trim();
        name = split[2].trim();
        atomicMass = split[3].trim();

        cpkHexColor = split[4];

        //System.out.println(cpkHexColor + "cpkhexcolor");
        Color cpkColor = Color.TRANSPARENT;
        if(cpkHexColor.length() == 6) {
            cpkColor = Color.web("#" + cpkHexColor);
        }
    }
}
