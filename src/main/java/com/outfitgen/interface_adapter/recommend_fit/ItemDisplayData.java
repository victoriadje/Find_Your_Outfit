package com.outfitgen.interface_adapter.recommend_fit;

public class ItemDisplayData {

  private final String id;
  private final String name;
  private final String type;
  private final String color;
  private final String price;
  private final String storeName;
  private final String itemLink;
  private final String imageLink;

  public ItemDisplayData(String id,
                         String name,
                         String type,
                         String color,
                         String price,
                         String storeName,
                         String itemLink,
                         String imageLink) {
    this.id = id;
    this.name = name;
    this.type = type;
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

  public String getColor() {
    return color;
  }

  public String getPrice() {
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
