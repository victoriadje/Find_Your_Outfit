package com.outfitgen.interface_adapter.recommend_fit;

import com.outfitgen.use_case.recommend_fit.ClothingItemDataTransferObject;
import com.outfitgen.use_case.recommend_fit.RecommendFitOutputBoundary;
import com.outfitgen.use_case.recommend_fit.RecommendFitOutputData;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
/**
 * The Presenter for the Recommend fit Use Case.
 */
public class RecommendFitPresenter implements RecommendFitOutputBoundary {

    private final RecommendFitViewModel viewModel;
    public RecommendFitPresenter(RecommendFitViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(RecommendFitOutputData outputData) {

        RecommendFitState state = viewModel.getState();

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

        RecommendFitState state = new RecommendFitState();

        state.setError(message);

        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }

}
