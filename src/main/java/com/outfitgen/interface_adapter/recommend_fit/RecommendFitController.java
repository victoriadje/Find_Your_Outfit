package com.outfitgen.interface_adapter.recommend_fit;

import com.outfitgen.use_case.recommend_fit.RecommendFitInputBoundary;
import com.outfitgen.use_case.recommend_fit.RecommendFitInputData;
import com.outfitgen.use_case.recommend_fit.RecommendationType;

/**
 * Controller for the Recommend Fit Use Case.
 */
public class RecommendFitController {
  private final RecommendFitInputBoundary interactor;

  public RecommendFitController(RecommendFitInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Executes the Recommend Fit Use Case.
   *
   * @param preferredStyle     the preferred style choice
   * @param budget             the user's max budget
   * @param location           the user's location input
   * @param gender             the user's preferred gender in clothing
   * @param colorPalette       the user's preferred color palette
   * @param recommendationType the type of outfit recommendation the user wants
   */
  public void execute(String preferredStyle,
                      Double budget,
                      String location,
                      String gender,
                      String colorPalette,
                      String recommendationType) {
    RecommendationType type = RecommendationType
        .valueOf(recommendationType
            .toUpperCase(java.util.Locale.ROOT)
            .replace(" ", "_"));

    RecommendFitInputData inputData = new RecommendFitInputData(preferredStyle,
        budget,
        location,
        gender,
        colorPalette,
        type);

    interactor.execute(inputData);
  }
}

