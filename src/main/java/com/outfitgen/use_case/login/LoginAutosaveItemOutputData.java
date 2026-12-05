package com.outfitgen.use_case.login;

/**
 * Holds one autosaved item's info to send to the login presenter.
 */
public class LoginAutosaveItemOutputData {
    private final String id;
    private final String name;
    private final String type;
    private final String style;
    private final double price;
    private final String storeName;
    private final String imageLink;

    /**
     * Details of one of the autosaved items.
     *
     * @param id of the item
     * @param name of the item
     * @param type of the item
     * @param style of the item
     * @param price of the item
     * @param storeName of the item
     * @param imageLink of the item
     */
    public LoginAutosaveItemOutputData(String id, String name, String type,
                                       String style, double price, String storeName,
                                       String imageLink) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.style = style;
        this.price = price;
        this.storeName = storeName;
        this.imageLink = imageLink;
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

    public double getPrice() {
        return price;
    }

    public String getStoreName() {
        return storeName;
    }

    public String getImageLink() {
        return imageLink;
    }
}