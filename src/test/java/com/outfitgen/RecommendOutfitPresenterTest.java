package com.outfitgen.interface_adapter.recommend_outfit;

import com.outfitgen.entity.Outfit;
import com.outfitgen.entity.WeatherData;
import com.outfitgen.use_case.recommend_outfit.RecommendOutfitOutputData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RecommendOutfitPresenterTest {
    private RecommendOutfitPresenter presenter;
    private RecommendOutfitViewModel viewModel;
    private WeatherData weatherData;
    @BeforeEach
    public void setUp() {
        viewModel = new RecommendOutfitViewModel();
        presenter = new RecommendOutfitPresenter(viewModel);
        weatherData = new WeatherData("Sao Paulo", 30.0, 35.0, "Cloudy",  5, 0, 0);
    }

    @Test
    void testPrepareSuccessView() {
        List<Outfit> outfits = new ArrayList<>();
        RecommendOutfitOutputData outputData = new RecommendOutfitOutputData(outfits, weatherData);

        presenter.prepareSuccessView(outputData);

        RecommendOutfitState state = viewModel.getState();
        assertNotNull(state.getRecommendedOutfits());
        assertEquals(outfits, state.getRecommendedOutfits());
        assertEquals(weatherData, state.getWeatherData());
        assertNull(state.getError());
    }
    @Test
    void testPrepareFailView() {
        presenter.prepareFailView("No outfits match your preferences");
        RecommendOutfitState state = viewModel.getState();
        assertEquals("No outfits match your preferences", state.getError());
        assertTrue(state.getRecommendedOutfits().isEmpty());
    }
}
