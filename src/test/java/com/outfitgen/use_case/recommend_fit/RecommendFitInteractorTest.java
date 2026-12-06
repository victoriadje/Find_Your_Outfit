package com.outfitgen.use_case.recommend_fit;

import com.outfitgen.data_access.InMemoryWeatherDataAccessObject;
import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.WeatherData;
//import com.outfitgen.use_case.recommend_fit.strategy.BestMatchFitStrategy;
import com.outfitgen.use_case.recommend_fit.strategy.CheapestFitStrategy;
import com.outfitgen.use_case.recommend_fit.strategy.FitGenerationStrategy;
import com.outfitgen.use_case.recommend_fit.strategy.RandomFitStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class RecommendFitInteractorTest {

    private RecommendFitInteractor interactor;
    private InMemoryClothingRepo clothingRepo;
    private InMemoryWeatherDataAccessObject weatherDAO;
    private OutputRecorder recorder;

    // It records the data passed by the interactor.
    private static class OutputRecorder implements RecommendFitOutputBoundary {

        RecommendFitOutputData success;
        String failure;

        @Override
        public void prepareSuccessView(RecommendFitOutputData outputData) {
            success = outputData;
        }

        @Override
        public void prepareFailView(String errorMessage) {
            failure = errorMessage;
        }
    }

    private static class InMemoryClothingRepo implements RecommendFitDataAccessInterface {

        private final List<ClothingItems> items = new ArrayList<>();

        public void addClothingItem(ClothingItems item) {
            items.add(item);
        }

        public void clear() {
            items.clear();
        }

        @Override
        public List<ClothingItems> getAllItems() {
            return new ArrayList<>(items);
        }
        @Override
        public ClothingItems getItemById(String id) {
            for (ClothingItems item : items) {
                if (item.getId().equals(id)) {
                    return item;
                }
            }
            return null;
        }
    }

    @BeforeEach
    public void setup() {

        clothingRepo = new InMemoryClothingRepo();
        weatherDAO = new InMemoryWeatherDataAccessObject();
        recorder = new OutputRecorder();

        clothingRepo.addClothingItem(new ClothingItems(
                "1", "Going out Top", "Top", "Casual", "Black", 15.66,
                17,
                35,
                "Zara",
                "",
                "",
                "Women",
                List.of("Neutral", "Monochrome"),
                false,
                false,
                false,
                true,
                "Base"
        ));

        clothingRepo.addClothingItem(new ClothingItems(
                "2",
                "Black Baggy Jeans",
                "bottom",
                "casual",
                "Black",
                30.09,
                10.0, 30.0,
                "H&M", "",
                "",
                "Women",
                List.of("Neutral", "Monochrome"),
                false,
                false,
                false,
                true,
                "Base"
        ));

        clothingRepo.addClothingItem(new ClothingItems(
                "3", "Winter Boots", "shoes", "casual", "black",
                60.0, -30.0, 10.0, "H&M", "", "",
                "Unisex", List.of("Neutral", "Monochrome"), true, true, true, false,
                "None"
        ));

        clothingRepo.addClothingItem(new ClothingItems(
                "4", "T-Shirt", "top", "casual", "pink",
                15.0, 20.0, 40.0, "H&M", "", "", "Women",
                List.of("Pastel"), false, false, false, true, "base"
        ));

        clothingRepo.addClothingItem(new ClothingItems(
                "5", "Shorts", "bottom", "casual", "white",
                25.0, 20.0, 40.0, "Zara", "", "", "Unisex",
                List.of("Neutral", "Pastel", "Monochrome"), false, false, false, true, "base"
        ));

        clothingRepo.addClothingItem(new ClothingItems(
                "6", "Sandals", "shoes", "casual", "black",
                20.0, 20.0, 40.0, "H&M", "", "", "Unisex",
                List.of("Neutral", "Monochrome"), false, false, false, true, "None"
        ));
        clothingRepo.addClothingItem(new ClothingItems("7", "Winter Sweater", "Top", "Casual",
                "Black", 35.0, -30.0, 15.0, "H&M", "", "",
                "Unisex", List.of("Neutral", "Monochrome"), false, false, true,
                false, "Mid"
        ));

        clothingRepo.addClothingItem(new ClothingItems("8", "Winter Pants", "Bottom", "Casual",
                "Black", 40.0, -30.0, 15.0, "Zara", "", "",
                "Unisex", List.of("Neutral", "Monochrome"), false, true, true,
                false, "Base"
        ));

        clothingRepo.addClothingItem(new ClothingItems("9", "Waterproof Winter Jacket", "Outerwear", "Casual",
                "Black", 50.0, -30.0, 15.0, "H&M", "", "", "Unisex",
                List.of("Neutral", "Monochrome"), true, true, true,
                false, "Outer"
        ));

        // Non-waterproof shoes for testing rain filtering.

        clothingRepo.addClothingItem(new ClothingItems(
                "10",
                "Sneakers",
                "Shoes",
                "Casual",
                "White",
                30.0,
                0.0,
                25.0,
                "Nike",
                "",
                "",
                "Unisex",
                List.of("Neutral", "Monochrome"),
                false,
                false,
                false,
                true,
                "None"
        ));

        // Non-waterproof outerwear.

        clothingRepo.addClothingItem(new ClothingItems(
                "11",
                "Denim Jacket",
                "Outerwear",
                "Casual",
                "Blue",
                25.0,
                0.0,
                20.0,
                "Zara",
                "",
                "",
                "Unisex",
                List.of("Cool"),
                false,
                false,
                false,
                false,
                "Outer"
        ));

        // Men's clothing.

        clothingRepo.addClothingItem(new ClothingItems(
                "12",
                "Men's Cotton T-Shirt",
                "Top",
                "Casual",
                "White",
                18.0,
                15.0,
                40.0,
                "H&M",
                "",
                "",
                "Men",
                List.of("Neutral", "Monochrome"),
                false,
                false,
                false,
                true,
                "Base"
        ));

        // Pastel shoes.

        clothingRepo.addClothingItem(new ClothingItems(
                "13",
                "Pastel Sneakers",
                "Shoes",
                "Casual",
                "Pink",
                35.0,
                15.0,
                40.0,
                "Nike",
                "",
                "",
                "Unisex",
                List.of("Pastel"),
                false,
                false,
                false,
                true,
                "None"
        ));


        weatherDAO.addWeather(new WeatherData(
                "Toronto",
                5.0,
                5.0,
                2.5,
                0.0,
                20.5,
                "Moderate rain"));
        weatherDAO.addWeather(new WeatherData("Sao Paulo", 30.0, 35.0, 0, 5, 0, "Cloudy"));
        weatherDAO.addWeather(new WeatherData("Buenos Aires", 20.0, 19.0, 0, 10, 0.0, "Sunny"));
        Map<RecommendationType, FitGenerationStrategy> strategies =
                Map.of(
                        RecommendationType.RANDOM,
                        new RandomFitStrategy(new Random(42)),

                        RecommendationType.CHEAPEST,
                        new CheapestFitStrategy()

                        //RecommendationType.BEST_MATCH,
                       // new BestMatchFitStrategy()
                );
        interactor = new RecommendFitInteractor(clothingRepo, weatherDAO, recorder, strategies);
    }


    @Test
    void successTest() {

        RecommendFitInputData inputData = new RecommendFitInputData("Casual", 200.0, "Toronto", "Women", "Neutral", RecommendationType.RANDOM);

        interactor.execute(inputData);

        assertNotNull(recorder.success, recorder.failure);
        assertNull(recorder.failure);

        assertFalse(recorder.success.getClothingItems().isEmpty());

        assertEquals(4, recorder.success.getClothingItems().size());

        assertEquals(185.0, recorder.success.getTotalCost(), 0.001);
        assertEquals("Toronto", recorder.success.getLocation());
        assertTemperatureSuitable(5.0);
    }

    @Test
    void styleMismatchTest() {

        RecommendFitInputData inputData = new RecommendFitInputData("Formal", 200.0, "Toronto", "Women", "Neutral", RecommendationType.RANDOM);

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("No outfits match your preferences", recorder.failure);
    }

    @Test
    void failureBudgetTest() {

        RecommendFitInputData inputData = new RecommendFitInputData("Casual", 100.0, "Toronto", "Women", "Neutral", RecommendationType.RANDOM);

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("No outfits match your preferences", recorder.failure);
    }

    @Test
    void successNoStyleTest() {

        RecommendFitInputData inputData = new RecommendFitInputData(null, 200.0, "Toronto", "Women", "Neutral",  RecommendationType.RANDOM);

        interactor.execute(inputData);

        assertNotNull(recorder.success, recorder.failure);
        assertNull(recorder.failure);
        assertEquals(4, recorder.success.getClothingItems().size());
    }

    @Test
    void successNoBudgetTest() {

        RecommendFitInputData inputData = new RecommendFitInputData("Casual", null, "Toronto", "Women", "Neutral", RecommendationType.RANDOM);

        interactor.execute(inputData);

        assertNotNull(recorder.success, recorder.failure);
        assertNull(recorder.failure);
        assertEquals(4, recorder.success.getClothingItems().size());
    }

    @Test
    void emptyRepositoryTest() {

        clothingRepo.clear();
        RecommendFitInputData inputData = new RecommendFitInputData("Casual", null, "Toronto", null, null, RecommendationType.RANDOM);

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("No outfits match your preferences", recorder.failure);
    }

    @Test
    void negativeBudgetTest() {

        RecommendFitInputData inputData = new RecommendFitInputData("Casual", -10.0, "Toronto", null, null,  RecommendationType.RANDOM);

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("Budget cannot be negative", recorder.failure);
    }

    @Test
    void testTemperatureBoundary() {

        ClothingItems top = findOriginalItem("4");
        ClothingItems bottom = findOriginalItem("5");
        ClothingItems shoes = findOriginalItem("6");

        clothingRepo.clear();

        clothingRepo.addClothingItem(top);
        clothingRepo.addClothingItem(bottom);
        clothingRepo.addClothingItem(shoes);

        weatherDAO.addWeather(new WeatherData(
                "Buenos Aires",
                20.0,
                20.0,
                0.0,
                0.0,
                10.0,
                "Sunny"
        ));

        RecommendFitInputData inputData =
                new RecommendFitInputData(
                        "Casual",
                        100.0,
                        "Buenos Aires",
                        "Women",
                        null,
                        RecommendationType.RANDOM
                );

        interactor.execute(inputData);

        assertNotNull(recorder.success, recorder.failure);
        assertNull(recorder.failure);

        assertEquals(3, recorder.success.getClothingItems().size());

        assertTemperatureSuitable(20.0);

        assertEquals(60.0, recorder.success.getTotalCost(), 0.001);

    }

    @Test
    void invalidLocation() {

        RecommendFitInputData inputData =
                new RecommendFitInputData("Casual", 100.0, "Invalid Location", null, null, RecommendationType.RANDOM);

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);

        assertEquals("Unable to fetch weather data", recorder.failure);
    }


    //HELPER METHODS

    private ClothingItems findOriginalItem(String id) {

        return clothingRepo.getAllItems()
                .stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new AssertionError(
                        "Clothing item not found: " + id
                ));
    }

    private void assertTemperatureSuitable(double temperature) {

        assertFalse(recorder.success.getClothingItems().isEmpty());

        for (RecommendFitItemOutputData outputItem
                : recorder.success.getClothingItems()) {

            ClothingItems item =
                    findOriginalItem(outputItem.getId());

            assertTrue(
                    temperature >= item.getMinTempCelcius(),
                    item.getName()
                            + " is not warm enough for the weather"
            );

            assertTrue(temperature <= item.getMaxTempCelcius(),
                    item.getName() + " is overly warm for the weather"
            );
        }
    }
}