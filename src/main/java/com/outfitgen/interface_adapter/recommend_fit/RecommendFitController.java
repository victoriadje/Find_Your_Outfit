package com.outfitgen.interface_adapter.recommend_fit;

import com.outfitgen.use_case.recommend_fit.RecommendFitInputBoundary;
import com.outfitgen.use_case.recommend_fit.RecommendFitInputData;

public class RecommendFitController {
    private final RecommendFitInputBoundary interactor;

    public RecommendFitController(RecommendFitInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute(String preferredStyle, Double budget, String location, String gender, String colorPalette) {

        RecommendFitInputData inputData = new RecommendFitInputData(preferredStyle, budget, location, gender, colorPalette);
        interactor.execute(inputData);
    }
}

