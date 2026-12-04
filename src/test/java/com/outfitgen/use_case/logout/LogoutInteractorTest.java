package com.outfitgen.use_case.logout;

import com.outfitgen.data_access.InMemoryAutosaveDataAccessObject;
import com.outfitgen.data_access.InMemoryUserDataAccessObject;
import com.outfitgen.entity.UserFactory;
import com.outfitgen.entity.User;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LogoutInteractorTest {

    @Test
    void successTest() {
        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();

        // We need to add Paul to the data access repository before we log in.
        UserFactory factory = new UserFactory();
        User user = factory.create("Paul", "password");
        userRepository.save(user);
        userRepository.setCurrentUsername("Paul");

        // This creates a successPresenter that tests whether the test case is as we expect.
        LogoutOutputBoundary successPresenter = new LogoutOutputBoundary() {
            @Override
            public void prepareSuccessView(LogoutOutputData user) {
                assertEquals("Paul", user.getUsername());
                assertNull(userRepository.getCurrentUsername());
            }
        };

        LogoutInputBoundary interactor = new LogoutInteractor(userRepository, new InMemoryAutosaveDataAccessObject(),
                successPresenter);
        interactor.execute(new LogoutInputData(new ArrayList<>()));
        assertNull(userRepository.getCurrentUsername());
    }

    // Logging out should save the user's changes.
    @Test
    void savesChangesTest() {
        final List<String> savedFor = new ArrayList<>();
        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject() {
            @Override
            public void saveChanges(String username) {
                savedFor.add(username);
            }
        };
        userRepository.setCurrentUsername("Paul");

        LogoutOutputBoundary successPresenter = new LogoutOutputBoundary() {
            @Override
            public void prepareSuccessView(LogoutOutputData user) {
                // By the time the user sees they are logged out, their changes are already saved.
                assertEquals(List.of("Paul"), savedFor);
            }
        };

        LogoutInputBoundary interactor = new LogoutInteractor(userRepository, new InMemoryAutosaveDataAccessObject(),
                successPresenter);
        interactor.execute(new LogoutInputData(new ArrayList<>()));
        assertEquals(List.of("Paul"), savedFor);
    }

    @Test
    void autosavesPicksTest() {
        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();
        userRepository.setCurrentUsername("Paul");
        InMemoryAutosaveDataAccessObject autosaveRepository = new InMemoryAutosaveDataAccessObject();

        LogoutOutputBoundary successPresenter = new LogoutOutputBoundary() {
            @Override
            public void prepareSuccessView(LogoutOutputData user) {
                // By the time the user is logged out, their picks are already autosaved
                assertEquals(List.of("T1", "B1"), autosaveRepository.getAutosaveIds("Paul"));
            }
        };

        LogoutInputBoundary interactor = new LogoutInteractor(userRepository, autosaveRepository, successPresenter);
        interactor.execute(new LogoutInputData(List.of("T1", "B1")));
        assertEquals(List.of("T1", "B1"), autosaveRepository.getAutosaveIds("Paul"));
    }
}