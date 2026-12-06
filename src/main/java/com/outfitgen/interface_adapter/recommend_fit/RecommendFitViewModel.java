package com.outfitgen.interface_adapter.recommend_fit;

import com.outfitgen.interface_adapter.ViewModel;

/**
 * The View Model for the Recommend Fit View.
 */
public class RecommendFitViewModel extends ViewModel<RecommendFitState> {
    public static final String VIEW_NAME = "Recommend Fit";
    public RecommendFitViewModel() {
        super(VIEW_NAME);
        setState(new RecommendFitState());
    }
}
