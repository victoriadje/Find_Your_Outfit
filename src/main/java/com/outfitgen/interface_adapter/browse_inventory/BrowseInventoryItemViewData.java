package com.outfitgen.interface_adapter.browse_inventory;

public class BrowseInventoryItemViewData {
    private final String id;
    private final String name;
    private final String type;
    private final String style;
    private final String price;
    private final String storeName;
    private final String imageLink;

    public BrowseInventoryItemViewData(String id, String name, String type, String style, String price, String storeName, String imageLink) {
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
