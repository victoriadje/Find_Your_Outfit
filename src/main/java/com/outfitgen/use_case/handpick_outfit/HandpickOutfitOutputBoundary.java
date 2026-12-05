package com.outfitgen.use_case.handpick_outfit;

public interface HandpickOutfitOutputBoundary {

    void prepareSuccessView(HandpickOutfitOutputData output);

    void prepareFailView(String errorMessage);
}