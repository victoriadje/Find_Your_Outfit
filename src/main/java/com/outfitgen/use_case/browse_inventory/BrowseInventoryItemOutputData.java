package com.outfitgen.use_case.browse_inventory;

/**
 * A clothing item is sent to the presenter.
 */
public class BrowseInventoryItemOutputData {
    private final String id;
    private final String name;
    private final String type;
    private final String style;
    private final String color;
    private final double price;
    private final String storeName;
    private final String itemLink;
    private final String imageLink;

    /**
     * Keeps the information of the item that matched the user's filter.
     *
     * @param id items id
     * @param name items name
     * @param type items type
     * @param style items style
     * @param color items color
     * @param price items cost
     * @param storeName items store
     * @param itemLink items item link
     * @param imageLink items image link
     */
    public BrowseInventoryItemOutputData(String id, String name,
                                         String type, String style, String color, double price,
                                         String storeName, String itemLink, String imageLink) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.style = style;
        this.color = color;
        this.price = price;
        this.storeName = storeName;
        this.itemLink = itemLink;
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

    public String getColor() {
        return color;
    }

    public double getPrice() {
        return price;
    }

    public String getStoreName() {
        return storeName;
    }

    public String getItemLink() {
        return itemLink;
    }

    public String getImageLink() {
        return imageLink;
    }

}
