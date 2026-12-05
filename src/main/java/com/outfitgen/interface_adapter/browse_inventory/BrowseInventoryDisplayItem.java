package com.outfitgen.interface_adapter.browse_inventory;

/**
 * Hold one item's information to show it on screen.
 */
public class BrowseInventoryDisplayItem {
    private final String id;
    private final String name;
    private final String type;
    private final String style;
    private final String price;
    private final String storeName;
    private final String imageLink;

    /**
     * Stores the information of the item for the screen.
     *
     * @param id id of the item
     * @param name name of the item
     * @param type type of the item
     * @param style style of the item
     * @param price cost of the item
     * @param storeName store name or where to buy the item
     * @param imageLink image link of the item
     */
    public BrowseInventoryDisplayItem(String id, String name, String type,
                                      String style, String price, String storeName,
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

    public String getPrice() {
        return price;
    }

    public String getStoreName() {
        return storeName;
    }

    public String getImageLink() {
        return imageLink;
    }
}
