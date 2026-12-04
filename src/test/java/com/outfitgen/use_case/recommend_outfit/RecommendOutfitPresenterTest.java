package com.outfitgen.use_case.recommend_outfit;

import com.outfitgen.interface_adapter.recommend_outfit.ItemDisplayData;
import com.outfitgen.interface_adapter.recommend_outfit.RecommendOutfitPresenter;
import com.outfitgen.interface_adapter.recommend_outfit.RecommendOutfitState;
import com.outfitgen.interface_adapter.recommend_outfit.RecommendOutfitViewModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RecommendOutfitPresenterTest {
    private RecommendOutfitPresenter presenter;
    private RecommendOutfitViewModel viewModel;

    @BeforeEach
    public void setUp() {
        viewModel = new RecommendOutfitViewModel();
        presenter = new RecommendOutfitPresenter(viewModel);
    }

    @Test
    void testPrepareSuccessView() {
        ClothingItemDataTransferObject item = new ClothingItemDataTransferObject(
                "1000",
                "White T-Shirt",
                "Top",
                "White",
                20.00,
                "Zara",
                "https://store.com",
                "https://store.com/image.jpg"
        );
        RecommendOutfitOutputData outputData =
                new RecommendOutfitOutputData(
                        List.of(item),
                        20.00,
                        "Sao Paulo",
                        30.0,
                        35.0,
                        "Hot"
                );
        presenter.prepareSuccessView(outputData);
        RecommendOutfitState state = viewModel.getState();

        assertNotNull(state.getItems());
        assertEquals(1, state.getItems().size());

        assertEquals("Sao Paulo", state.getLocation());
        assertEquals(30.0, state.getTemperature());
        assertEquals(35.0, state.getApparentTemperature());
        assertEquals("Hot", state.getWeatherCondition());
        assertEquals(20.00, state.getTotalCost());

        ItemDisplayData displayedItem =state.getItems().get(0);
        assertEquals("1000", displayedItem.getId());
        assertEquals("White T-Shirt", displayedItem.getName());
        assertEquals("White", displayedItem.getColor());
        assertEquals("Top", displayedItem.getType());
        assertEquals("$20.00", displayedItem.getPrice());
        assertEquals("Zara", displayedItem.getStoreName());

        assertNull(state.getError());
    }

    @Test
    void testPrepareFailView() {
        presenter.prepareFailView("No outfits match your preferences");

        RecommendOutfitState state = viewModel.getState();

        assertEquals("No outfits match your preferences", state.getError());

        assertNotNull(state.getItems());
        assertTrue(state.getItems().isEmpty());

        assertEquals("",state.getLocation());
        assertNull(state.getWeatherCondition());
    }
}
