package com.outfitgen.use_case.login;

import com.outfitgen.data_access.InMemoryAutosaveDataAccessObject;
import com.outfitgen.data_access.InMemoryUserDataAccessObject;
import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.UserFactory;
import com.outfitgen.entity.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginInteractorTest {

    @Test
    void successTest() {
      LoginInputData inputData = new LoginInputData("Paul", "password");
      LoginUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

      // For the success test, we need to add Paul to the data access repository before we log in.
      UserFactory factory = new UserFactory();
      User user = factory.create("Paul", "password");
      userRepository.save(user);

        // This creates a successPresenter that tests whether the test case is as we expect.
        LoginOutputBoundary successPresenter = new LoginOutputBoundary() {
          @Override
          public void prepareSuccessView(LoginOutputData user) {
              assertEquals("Paul", user.getUsername());
              assertEquals("Paul", userRepository.getCurrentUsername());
          }

          @Override
          public void prepareFailView(String error) {
              fail("Use case failure is unexpected.");
          }

            @Override
            public void switchToSignupView() {
                // This is expected
            }
        };

        LoginInputBoundary interactor = new LoginInteractor(userRepository, new InMemoryAutosaveDataAccessObject(),
                successPresenter);
        interactor.execute(inputData);
    }

    @Test
    void failurePasswordMismatchTest() {
        LoginInputData inputData = new LoginInputData("Paul", "wrong");
        LoginUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        // For this failure test, we need to add Paul to the data access repository before we log in, and
        // the passwords should not match.
        UserFactory factory = new UserFactory();
        User user = factory.create("Paul","password");
        userRepository.save(user);

        // This creates a presenter that tests whether the test case is as we expect.
        LoginOutputBoundary failurePresenter = new LoginOutputBoundary() {
            @Override
            public void prepareSuccessView(LoginOutputData user) {
                // this should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("Incorrect password for \"Paul\".", error);
            }

            @Override
            public void switchToSignupView() {
            }
        };

        LoginInputBoundary interactor = new LoginInteractor(userRepository, new InMemoryAutosaveDataAccessObject(),
                failurePresenter);
        interactor.execute(inputData);
    }

    @Test
    void failureUserDoesNotExistTest() {
        LoginInputData inputData = new LoginInputData("Paul", "password");
        LoginUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        // This creates a presenter that tests whether the test case is as we expect.
        LoginOutputBoundary failurePresenter = new LoginOutputBoundary() {
            @Override
            public void prepareSuccessView(LoginOutputData user) {
                // this should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("Paul: Account does not exist.", error);
            }

            @Override
            public void switchToSignupView() {
                // This is expected
            }
        };

        LoginInputBoundary interactor = new LoginInteractor(userRepository, new InMemoryAutosaveDataAccessObject(),
                failurePresenter);
        interactor.execute(inputData);
    }

    @Test
    void restoresAutosaveTest() {
        LoginInputData inputData = new LoginInputData("Paul", "password");
        LoginUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();
        userRepository.save(new UserFactory().create("Paul", "password"));

        // Paul logged out earlier with a top in My Outfit
        InMemoryAutosaveDataAccessObject autosaveRepository = new InMemoryAutosaveDataAccessObject();
        autosaveRepository.addItem(new ClothingItems("T1", "T1 name", "Top", "Casual", "Black", 20, -10, 30,
                "Store", "link", "image", "Women", java.util.List.of("Neutral"),
                false, false, false, true, "Base"));
        autosaveRepository.saveDraft("Paul", java.util.List.of("T1"));

        LoginOutputBoundary successPresenter = new LoginOutputBoundary() {
            @Override
            public void prepareSuccessView(LoginOutputData user) {
                assertEquals(1, user.getAutosaveItems().size());
                assertEquals("T1", user.getAutosaveItems().get(0).getId());
            }

            @Override
            public void prepareFailView(String error) {
                fail("Use case failure is unexpected.");
            }

            @Override
            public void switchToSignupView() {
                // This is expected
            }
        };

        LoginInputBoundary interactor = new LoginInteractor(userRepository, autosaveRepository, successPresenter);
        interactor.execute(inputData);
    }
}