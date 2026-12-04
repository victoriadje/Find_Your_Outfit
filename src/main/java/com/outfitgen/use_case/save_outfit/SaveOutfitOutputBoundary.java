package com.outfitgen.use_case.save_outfit;

/**
 * Output boundary for the save outfit use case
 */
public interface SaveOutfitOutputBoundary {
    void prepareSuccessView(SaveOutfitOutputData output);
    void prepareFailView(String errorMessage);
}
