package com.outfitgen.use_case.handpick_outfit;

import com.outfitgen.entity.ClothingItems;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Adds and removes items from the outfit the user is building.
 */
public class HandpickOutfitInteractor implements HandpickOutfitInputBoundary {
    // A person can only wear one of each of these. Tops, outerwear and accessories can be layered.
    private static final List<String> ONE_PER_OUTFIT = List.of("bottom", "dress", "shoes");

    private final HandpickOutfitDataAccessInterface inventory;
    private final HandpickOutfitOutputBoundary presenter;

    public HandpickOutfitInteractor(HandpickOutfitDataAccessInterface inventory, HandpickOutfitOutputBoundary presenter) {
        this.inventory = inventory;
        this.presenter = presenter;
    }

    // Helper function: takes each id and returns the real clothing item
    private List<ClothingItems> findItems(List<String> ids) {
        List<ClothingItems> items = new ArrayList<>();
        if (ids == null) {
            return items;
        }
        for (String id : ids) {
            ClothingItems item = inventory.getItemById(id);
            if (item == null) {
                return null;
            }
            items.add(item);
        }
        return items;
    }

    // Helper function: turns the clothing items into output data for the presenter
    private HandpickOutfitOutputData createOutput(List<ClothingItems> items, String changedItemName, boolean added) {
        List<HandpickOutfitItemOutputData> result = new ArrayList<>();
        for (ClothingItems item : items) {
            result.add(new HandpickOutfitItemOutputData(item.getId(), item.getName(), item.getType(),
                    item.getStyle(), item.getPrice(), item.getStoreName(), item.getImageLink()));
        }
        return new HandpickOutfitOutputData(result, changedItemName, added);
    }

    @Override
    public void addItem(HandpickOutfitInputData inputData) {
        // Nothing was chosen to add
        if (inputData.getItemId() == null || inputData.getItemId().isBlank()) {
            presenter.prepareFailView("Please choose an item to add.");
            return;
        }
        List<ClothingItems> picked = findItems(inputData.getCurrentItemIds());
        ClothingItems newItem = inventory.getItemById(inputData.getItemId());
        if (picked == null || newItem == null) {
            presenter.prepareFailView("Sorry! One of the items could not be found.");
            return;
        }

        for (ClothingItems item : picked) {
            // Same item can't be picked twice
            if (item.getId().equals(newItem.getId())) {
                presenter.prepareFailView("That item is already in your outfit.");
                return;
            }
            // Can't wear 2 pairs of shoes, 2 bottoms or 2 dresses
            boolean sameType = item.getType().equalsIgnoreCase(newItem.getType());
            if (sameType && ONE_PER_OUTFIT.contains(newItem.getType().toLowerCase())) {
                presenter.prepareFailView("Your outfit already has a " + newItem.getType().toLowerCase()
                        + " item. Remove it before adding another.");
                return;
            }
        }

        picked.add(newItem);
        presenter.prepareSuccessView(createOutput(picked, newItem.getName(), true));
    }

    @Override
    public void removeItem(HandpickOutfitInputData inputData) {
        List<ClothingItems> picked = findItems(inputData.getCurrentItemIds());
        if (picked == null) {
            presenter.prepareFailView("Sorry! One of the items could not be found.");
            return;
        }

        ClothingItems removed = null;
        Iterator<ClothingItems> iterator = picked.iterator();
        while (iterator.hasNext()) {
            ClothingItems item = iterator.next();
            if (item.getId().equals(inputData.getItemId())) {
                removed = item;
                iterator.remove();
            }
        }
        // Item to remove was never in the outfit
        if (removed == null) {
            presenter.prepareFailView("That item is not in your outfit.");
            return;
        }

        presenter.prepareSuccessView(createOutput(picked, removed.getName(), false));
    }
}