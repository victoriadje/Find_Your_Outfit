//package com.outfitgen.use_case.recommend_fit.strategy;

//import com.outfitgen.entity.ClothingItems;
//import com.outfitgen.entity.Outfit;
//import com.outfitgen.entity.WeatherData;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Set;
//
//public class BestMatchFitStrategy implements FitGenerationStrategy{
//    @Override
//    public Outfit generate(List<ClothingItems> items, WeatherData weather, Double budget) {
//        List<List<ClothingItems>> categories = new ArrayList<>();
//
//        for (String type : FitGenerationUtils.getRequiredTypes(weather)) {
//            List<ClothingItems> matchingItems = FitGenerationUtils.getItemsByType(items, type);
//
//            if (matchingItems.isEmpty()) {
//                return null;
//            }
//            categories.add(matchingItems);
//        }
//        return findBestOutfit(categories, 0, new ArrayList<>(), weather, budget);
//    }
//
//    private Outfit findBestOutfit(List<List<ClothingItems>> categoris, int categoryIndex,
//                                  List<ClothingItems> selectedItems,
//                                  WeatherData weather,
//                                  Double budget) {
// return null;
//    }
//
//}
