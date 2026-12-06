package com.outfitgen.entity;

import java.util.List;

/**
*  Entity representing clothing items. Items have an id, name, type, style, price, the temperature range it was made for
 *  a store the item is sold in and a link to the online item.
 */
//Stores a clothing item information
public class ClothingItems {
    private final String id;
    private final String name;
    private final String type;
    private final String style;
    private final String color;
    private final double price;
    private final double minTempCelcius;
    private final double maxTempCelcius;
    private final String storeName;
    private final String itemLink;
    private final String imageLink;
    private final String gender;
    private final List<String> colorPalettes;
    private final boolean waterproof;
    private final boolean windproof;
    private final boolean snowSuitable;
    private final boolean breathable;
    private final String layer;
    /**
     * Creates a new Clothing Item with the given non-empty name and non-empty password.
     * @param id the items id
     * @param name the items name
     * @param type the type
     * @param style the style of the item
     * @param color the color of the item
     * @param price the cost of the item
     * @param minTempCelcius the min temperature an item was made for
     * @param maxTempCelcius the max temperature an item was made for
     * @param storeName the name of the store
     * @param itemLink the link to the item
     * @param imageLink the link of the items image
     * @param gender the preferred gender
     * @param colorPalettes the color pallete of the item
     * @param waterproof if the item is waterproof
     * @param windproof if the item is windproof
     * @param snowSuitable if the item is snow suitable
     * @param breathable if the item is breathable
     * @param layer what is the layer of the outfit. Is it a base? a coat?
     */
    public ClothingItems(String id,
                         String name,
                         String type,
                         String style,
                         String color,
                         double price,
                         double minTempCelcius,
                         double maxTempCelcius,
                         String storeName,
                         String itemLink,
                         String imageLink,
                         String gender,
                         List<String> colorPalettes,
                         boolean waterproof,
                         boolean windproof,
                         boolean snowSuitable,
                         boolean breathable,
                         String layer) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.style = style;
        this.color = color;
        this.price = price;
        this.minTempCelcius = minTempCelcius;
        this.maxTempCelcius = maxTempCelcius;
        this.storeName = storeName;
        this.itemLink = itemLink;
        this.imageLink = imageLink;
        this.gender = gender;
        this.colorPalettes = List.copyOf(colorPalettes);
        this.waterproof = waterproof;
        this.windproof = windproof;
        this.snowSuitable = snowSuitable;
        this.breathable = breathable;
        this.layer = layer;

    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getStyle() {
        return style;
    }

    public String getColor() {return color;}

    public double getPrice() {
        return price;
    }

    public double getMinTempCelcius() {
        return minTempCelcius;
    }

    public double getMaxTempCelcius() {
        return maxTempCelcius;
    }

    public String getStoreName() {
        return storeName;
    }

    public String getItemLink() {
        return itemLink;
    }

    public String getImageLink() {return imageLink;}

    public String getGender() {
        return gender;
    }

    public List<String> getColorPalettes() {
        return colorPalettes;
    }

    public boolean isWaterproof() {
        return waterproof;
    }

    public boolean isWindproof() {
        return windproof;
    }

    public boolean isSnowSuitable() {
        return snowSuitable;
    }

    public boolean isBreathable() {
        return breathable;
    }

    public String getLayer() {
        return layer;
    }

    public boolean isAppropriateForTemp(double temperature) {
        return temperature >= this.minTempCelcius && temperature <= this.maxTempCelcius;
    }
}