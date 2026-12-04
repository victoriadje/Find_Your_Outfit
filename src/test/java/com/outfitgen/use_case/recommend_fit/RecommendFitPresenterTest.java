package com.outfitgen.use_case.recommend_fit;

import com.outfitgen.interface_adapter.recommend_fit.ItemDisplayData;
import com.outfitgen.interface_adapter.recommend_fit.RecommendFitPresenter;
import com.outfitgen.interface_adapter.recommend_fit.RecommendFitState;
import com.outfitgen.interface_adapter.recommend_fit.RecommendFitViewModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RecommendFitPresenterTest {
    private RecommendFitPresenter presenter;
    private RecommendFitViewModel viewModel;

    @BeforeEach
    public void setUp() {
        viewModel = new RecommendFitViewModel();
        presenter = new RecommendFitPresenter(viewModel);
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
        RecommendFitOutputData outputData =
                new RecommendFitOutputData(
                        List.of(item),
                        20.00,
                        "Sao Paulo",
                        30.0,
                        35.0,
                        "Hot"
                );
        presenter.prepareSuccessView(outputData);
        RecommendFitState state = viewModel.getState();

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

        RecommendFitState state = viewModel.getState();

        assertEquals("No outfits match your preferences", state.getError());

        assertNotNull(state.getItems());
        assertTrue(state.getItems().isEmpty());

        assertEquals("",state.getLocation());
        assertNull(state.getWeatherCondition());
    }
}
