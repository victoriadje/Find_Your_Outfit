package com.outfitgen.use_case.recommend_fit;
/**
 * Input Boundary for actions which are related to recommending and outfit.
 */
public interface RecommendFitInputBoundary {
    /**
     * Executes the recommend outfit use case.
     * @param recommendOutfitInputData the input data
     */
    void execute(RecommendFitInputData recommendOutfitInputData);
}


