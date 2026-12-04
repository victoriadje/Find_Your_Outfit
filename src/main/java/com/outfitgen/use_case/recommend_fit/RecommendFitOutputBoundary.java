package com.outfitgen.use_case.recommend_fit;

/**
 * The output boundary for the Recommend Outfit Use Case.
 */

public interface RecommendFitOutputBoundary {
    /**
    * Prepares the success view for the Recommend Outfit Use Case.
    * @param outputData the output data
     */
    void prepareSuccessView(RecommendFitOutputData outputData);
    /**
     * Prepares the failure view for the Login Use Case.
     * @param errorMessage the explanation of the failure
     */
    void prepareFailView(String errorMessage);

}
