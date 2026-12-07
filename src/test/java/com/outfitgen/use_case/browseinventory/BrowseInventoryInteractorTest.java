package com.outfitgen.use_case.browseinventory;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryDataAccessInterface;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryInputData;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryInteractor;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryOutputBoundary;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryOutputData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class BrowseInventoryInteractorTest {

  private static class FakeInventory implements BrowseInventoryDataAccessInterface {
    List<ClothingItems> items = new ArrayList<>();

    @Override
    public List<ClothingItems> getAllItems() {
      return items;
    }
  }

  public static class FakePresenter implements BrowseInventoryOutputBoundary {
    BrowseInventoryOutputData success;
    String error;

    @Override
    public void prepareSuccessView(BrowseInventoryOutputData output) {
      success = output;
    }

    @Override
    public void prepareFailView(String error) {
      this.error = error;
    }
  }

  private static ClothingItems item(String id, String type, String style, double price) {
    return new ClothingItems(id, id + " name", type, style, "Black", price, -10,
        30, "Store", "link", "image", "Women",
        java.util.List.of("Neutral"), false, false, false, true,
        "Base");
  }

  private FakeInventory inventory;
  private FakePresenter presenter;
  private BrowseInventoryInteractor interactor;

  @BeforeEach
  void setUp() {
    inventory = new FakeInventory();
    inventory.items.add(item("T1", "top", "Casual", 20));
    inventory.items.add(item("T2", "top", "Formal", 90));
    inventory.items.add(item("B1", "bottom", "Casual", 60));
    inventory.items.add(item("S1", "shoes", "Sporty", 120));

    presenter = new FakePresenter();
    interactor = new BrowseInventoryInteractor(inventory, presenter);
  }

  @Test
  void noFiltersTest() {
    BrowseInventoryInputData inputData = new BrowseInventoryInputData(null, null, null);

    interactor.execute(inputData);

    assertNull(presenter.error);
    assertEquals(4, presenter.success.getItems().size());
  }

  @Test
  void negativeMaxPriceFailsTest() {
    BrowseInventoryInputData inputData = new BrowseInventoryInputData(null, null, -3.0);

    interactor.execute(inputData);

    assertNull(presenter.success);
    assertEquals("Max price cannot be negative!", presenter.error);
  }

  @Test
  void typePickedTest() {
    BrowseInventoryInputData inputData = new BrowseInventoryInputData("top", null, null);

    interactor.execute(inputData);

    assertNull(presenter.error);
    assertEquals(2, presenter.success.getItems().size());
  }

  @Test
  void stylePickedTest() {
    BrowseInventoryInputData inputData = new BrowseInventoryInputData(null, "Casual", null);

    interactor.execute(inputData);

    assertNull(presenter.error);
    assertEquals(2, presenter.success.getItems().size());
  }

  @Test
  void maxPriceAdjustTest() {
    BrowseInventoryInputData inputData = new BrowseInventoryInputData(null, null, 65.0);

    interactor.execute(inputData);

    assertNull(presenter.error);
    assertEquals(2, presenter.success.getItems().size());
  }

  @Test
  void failedMatchTest() {
    BrowseInventoryInputData inputData = new BrowseInventoryInputData("Jacket", null, 0.0);

    interactor.execute(inputData);

    assertNull(presenter.success);
    assertEquals("Sorry! No items match your filters.", presenter.error);
  }
}
