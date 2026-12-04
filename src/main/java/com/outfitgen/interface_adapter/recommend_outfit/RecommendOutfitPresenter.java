package com.outfitgen.interface_adapter.recommend_outfit;

import com.outfitgen.use_case.recommend_outfit.ClothingItemDataTransferObject;
import com.outfitgen.use_case.recommend_outfit.RecommendOutfitOutputBoundary;
import com.outfitgen.use_case.recommend_outfit.RecommendOutfitOutputData;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class RecommendOutfitPresenter implements RecommendOutfitOutputBoundary {

    private final RecommendOutfitViewModel viewModel;
    public RecommendOutfitPresenter(RecommendOutfitViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(RecommendOutfitOutputData outputData) {

        RecommendOutfitState state = viewModel.getState();

        List<ItemDisplayData> displayItems = new ArrayList<>();

        for(ClothingItemDataTransferObject item: outputData.getClothingItems()) {
            displayItems.add(new ItemDisplayData(item.getId(),
                    item.getName(),
                    item.getType(),
                    item.getColor(),
                    //Have to include this, else I would have decimals separated by commas as thats the convention in south america
                    String.format(Locale.CANADA, "$%.2f", item.getPrice()),
                    item.getStoreName(),
                    item.getItemLink(),
                    item.getImageLink()));
        }
        state.setItems(displayItems);

        state.setLocation(outputData.getLocation());

        state.setTemperature(outputData.getTemperature());

        state.setApparentTemperature(outputData.getApparentTemperature());

        state.setWeatherCondition(outputData.getWeatherCondition());

        state.setTotalCost(outputData.getTotalCost());

        state.setError(null);

        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String message) {

        RecommendOutfitState state = new RecommendOutfitState();

        state.setError(message);

        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }

}
