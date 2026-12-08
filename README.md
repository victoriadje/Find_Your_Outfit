# Find_Your_Outfit
## A personalized, weather-aware outfit recommendation application.
Find Your Outfit is a Java desktop application developed for CSC207: Software Design at the University of Toronto. It helps users find, customize, organize, and save outfits based on their personal preferences, budget, and local weather conditions.

## Team Members
- Victoria Djedjeian
- Sufia Naser
- Disha Joshi

## Table of Contents
- [Project Description](#project-description)
- [Minimum Viable Product](#minimum-viable-product)
- [Features](#features)
- [User Stories](#user-stories)
- [Installation and Usage](#installation-and-usage)
- [Technologies Used](#technologies-used)
- [Clean Architecture](#clean-architecture)
- [Design Patterns](#design-patterns)
- [SOLID Principles](#solid-principles)
- [Data Persistence](#data-persistence)
- [External API](#external-api)
- [Testing and Code Quality](#testing-and-code-quality)
- [Development Process](#development-process)
- [Team Contributions](#team-contributions)
- [Accessibility](#accessibility)
- [Limitations and Future Improvements](#limitations-and-future-improvements)
- [Resource Credits](#resource-credits)
  
--
## Project Description
Choosing an outfit can be time-consuming, especially when considering changing weather conditions, personal style, and budget constraints. Additionally, users may have difficulty finding clothing combinations that satisfy their preferences while remaining appropriate for their environment.

Find Your Outfit simplifies this process by generating personalized outfit recommendations using a clothing inventory and real-time weather data retrieved through the Open-Meteo API.

The application accommodates different user needs by allowing users to generate outfits automatically, browse individual clothing items, handpick their own combinations, and organize their favorite outfits into personalized folders.

Our target audience includes individuals who want to reduce the time spent planning outfits, discover new clothing combinations, and make informed clothing decisions within their budget.

## Minimum Viable Product
The Minimum Viable Product (MVP) provides users with the ability to:
- Create an account and log in to access their personalized experience.
- Receive outfit recommendations based on their preferences, budget, and local weather conditions.
- Choose between different outfit recommendation options.
- Browse and filter a clothing inventory.
- Handpick individual clothing items to create personalized outfits.
- Save and organize recommended and handpicked outfits into named folders.
- Log out and retrieve an unfinished handpicked outfit when logging back in.
The MVP's main goal is to provide a complete outfit discovery and organization experience while accommodating different user preferences and needs.

## Features
### Personalized Outfit Recommendations
Generate outfits based on preferred clothing style, budget, geographic location, gender preference, color palette, and current weather conditions.

The application considers apparent temperature, precipitation, wind, and snow when selecting suitable clothing items.

Users can choose between two recommendation strategies:

- Random: Generates a randomly selected outfit satisfying the specified preferences.
- Cheapest: Generates the lowest-cost outfit satisfying the specified preferences.

Users can regenerate outfits to explore different clothing combinations.

### Inventory Browsing
- Browse available clothing items.
- Filter items according to personal preferences.
- View clothing information, prices, images, and store details.
- Select individual items to create personalized outfits.

### Handpicking Outfits 
- Create customized outfits by selecting individual clothing items.
- Add or remove items from an outfit.
- Prevent invalid clothing combinations, such as selecting multiple pairs of shoes.
- Save personalized clothing combinations.

### Outfits Organization
- Save handpicked outfits or recommended outfits into folders
- Create personalized folders with names and descriptions.
- Browse previously saved folders.
- Remove outfits from folders

### User Account and Autosave
- Register and log in to a personalized account.
- Automatically save unfinished hand picked outfits when logging out.
- Restore unfinished hand picked outfits when logging back in

## User Stories

### User story 1: Personalized Recommendations
As a user, I want to receive personalized outfit recommendations based on my preferences, budget, and current weather conditions so that I can find suitable outfits without spending excessive time planning them.
   Responsible team member: Victoria Djedjeian
### User story 2: Inventory Browsing and Handpicking
As a user, I want to browse and filter the clothing inventory, select individual clothing items, and save my customized outfit so that I have greater control over my clothing choices.
   Responsible team member: Disha Joshi and Sufia Naser
### User story 3: Outfit Organization
As a user,I want to organize my recommended and handpicked outfits into named folders so that I can easily access my favorite clothing combinations in the future.
  Responsible team member: Sufia Naser
### User story 4: Session Persistance
As a user, I want to be able to log out with my changes saved, so that an outfit I was in the middle of picking is still saved when I log back in. 
  Responsible team member: Disha Joshi

## Installation and Usage 
## Prerequisites
- Java Development Kit (JDK 17 recommended)
- Apache Maven
- Git
- An IDE supporting Java (for this project Intellij IDEA was used)
- An internet connection for weather retrieval and external clothing images
## Installation
  
## Running the Application
Open the project in your preferred Java IDE and navigate to:
`src/main/java/com/outfitgen/app/Main.java`

Run the main() method in the Main class.
Ensure that the working directory is set to the project root so that the application can access its local clothing repository and persistence files.

## Using the Application
1. Register a new account or log in to an existing account.
2. Choose whether to generate an outfit or browse the clothing inventory.
3. If decided to generate an outfit, enter your preferences, including location, budget, clothing style, and color palette.
4. Select your preferred recommendation strategy.
5. Generate an outfit recommendation, by selection the "Generate Outfit" button.
6. Regenerate an outfit recommendation or manually select clothing items.
7. Save your preferred outfits into personalized folders.
8. Log out when finished.

## Technologies used
|Technology | Purpose |
|--|--|
|Java | Application development |
|Java Swing | Graphical user interface |
| Maven | Dependency management and build automation|
| Open-Meteo API | Weather and geographic data retrieval |
|Apache Commons CSV| CSV parsing and clothing inventory retrieval |
|JSON | Processing external API responses |
| JUnit 5 | Automated testing |
| Checkstyle | Static code quality analysis |
| Git | Version control |
| GitHub | Collaborative development and repository management | 
| ChatGPT | CSV file for Clothing items repository generator |


## Clean Architecture

The application follows Clean Architecture to separate business logic from user interface and infrastructure concerns.
This architectural approach improves maintainability, testability, and extensibility by ensuring that the application's core business logic does not depend on specific external technologies.
### Project Structure
The project is organized into six main packages under src/main/java/com/outfitgen/
### Entity
The entity package contains the application's core business objects and domain-related behavior.
| Class | Responsibility |
|--|--|
| ClothingItems | Represents individual clothing items and their characteristics.|
| Outfit | Represents a combination of clothing items and calculates its total cost |
| Folder | Represents an user's personalized collection of saved outfits. |
| WeatherData | Represents weather information and weather-related conditions. |
| User | Represents a registered user. |
| UserChoices | Represents user selctions |
| FolderFactory | Encapsulates folder creation. |
| UserFactory | Encapsulates user creation. |

Entities are independent of the graphical interface, external APIs, and persistence mechanisms.
### Use Cases 
The use_case package contains application-specific business logic.
Each use case is responsible for fulfilling a particular user requirement and typically contains the following files: Input boundary, input data, interactor, output boundary, output data, data access interface (when required)
The application's main use cases include:
- recommed_fit: Generates personalized outfit recommendations.
- browse_inventory: Retrives and filters clothing inventory
- handpick_outfit: Manages manually selected clothing combinations.
- save_outfit: Save customized outfits
- save_to_folder: Creates folders and saves outfits into folders
- browse_folders: Retrieves and manages saved folders and outfits.
- signup: Registers new users.
- login: Authenticates users and retrieves saved session information.
- logout: Handles logout and saves unfinished outfits.
Interactors depend on interfaces rather than concrete data access implementations, allowing business logic to remain independent of external technologies.

### Interface Adapters
The interface_adapter package converts information between the use case layer and the graphical user interface. For each use case it contains controllers, presenters, ViewModels, States and display data.

This separation prevents the graphical interface from directly controlling application-specific business logic.

### Data Access
The data_access package contains concrete implementations of the data access interfaces defined by the use cases.
The package also contains in-memory implementations used to support isolated testing.
External API communication and file operations are handled within this layer rather than within interactors.

### Views
The view package contains the Java Swing graphical user interface. Views are responsible for displaying information, collecting user input, and forwarding user interactions to controllers.

### Application COnfiguration
The app package contains the application's entry point and dependency configuration.
- Main: the `Main` file is responsible for starting the application
- AppBuilder: the `AppBuilder` is responsible for constructing and connecting the application's views, controllers, presenters, interactors, data access objects, and recommendation strategies.

The dependency injection through AppBuilder allows concrete implementations to be supplied without requiring interactors to construct their own dependencies.

- Make different purposes of our code in different classes to keep code organized
- Test cases will be made first to ensure code works as expected
- Code will be reusable, this project can be adapted to code a similar idea without having to change much content

### Dependency Rule
The project is designed so that source-code dependencies point toward the inner architectural layers.
For example, RecommendFitInteractor depends on: RecommendFitDataAccessInterface, WeatherDataAccessInterface, RecommendFitOutputBoundary, and FitGenerationStrategy

The interactor does not directly depend on CSVClothingRepository, WeatherDataAccessObject, or RecommendFitPresenter.

Consequently, the recommendation use case can operate with different data access implementations and recommendation algorithms without changing its core business logic.

## Design Patterns
### Strategy Pattern 
User's have different priorities when getting outfit recommendations! Some user's want the cheapest possible outfit while others want some whimsy. Instead of putting every way of recommending an outfit instead the interactor, each way has its own class. 

- FitGenerationStrategy: The interface every strategy implements, using the method generate(items, weather, budget)
- RandomFitStrategy: Picks a random outfit within the user's budget
- CheapestFitStrategy: Pickes the cheapest outfit that suits the weather
- RecommendFitInteractor: only knows the FitGenerationStrategy interface

The AppBuilder makes a map of each recommendation type to its strategy and gives it to the RecommendFitInteractor. When the user picks Random or Cheapest the interactor gets the matching strategy and calls generate() on it. 

### Observer Pattern
Since the presenter is in the interface adapter layer it can't depend on the View which lives in the Framework layer. The presents updates the ViewModel and the ViewModel then notifies the screen of changes to that the View stays up to date. 

- Every ViewModel extends the generic ViewModel<T> class
- Each View registers itself as a listener
- After a use case runs, the presenter updates the ViewModel's data then calls the method firePropertyChanged()
- The View classes that are listening are notified through propertyChange() so that the View updates itself with the new data
- The presenter changes the screen name in ViewManagerModel while the ViewManager is listening this notifies the ViewManager to show a different screen.

This preserves the Dependency Rule, since the presenter only updates ViewModel and the interface adapter later never depends on the Swing (Framework layer). 

### Factory Pattern
The creation of entities is handled by small factory classes instead of being spread across the program. 

- UserFactory creates a user entity, it's then used in SignupInteractor and FileUserDataAccessObject
- FolderFactory creates folders entities, and it used in FileFolderDataAccessObject. 

## SOLID Principles
### Single Responsibility Principle (SRP) 
Each class have one reason to change. 

For example in the Save Outfit use case
- SaveOutfitController: Takes the user's input data and makes it an Input Data objet (SaveOutfitInputData)
- SaveOutfitInteractor: Checks the business rules (user is logged in, combination is right to make an outfit, etc)
- FileSavedOutfitDataAccessObject: Reads the data and writes it into the saved_outfits.csv file
- SaveOutfitPresenter: Puts a message in the ViewModel, then the ViewModel notifies the View

Every use case follows this pattern 

### Open/Closed Principle (OCP) 
A new recommendation type implements FitGenerationStrategy and is registered in the AppBuilder so the recommendation feature is open for extension but closed for modification. The RecommendFitInteractor does not have to be edited since it only calls the generate() method on the strategy it was given. 

### Liskov Substitution Principle (LSP) 
If 2 classes implement the same interface, one can be swapped for the other while the code should still work 

Autosave: both classes implement LogoutAutosaveDataAccessInterface 
- FileAutosaveDataAccessObject uses saveDraft() to write the data into the autosave.csv file when the app is running
- InMemoryAutosaveDataAccessObject uses saveDraft() to save the information in a Hashmap not the csv file when testing
- LogoutInteractor works the same way regardless of which class it is given

Weather: both classes implement WeatherDataAccessInterface 
- WeatherDataAccessObject gets real weather from the API in the app
- InMemoryWeatherDataAccessObject returns fake weather in the tests
- RecommendFitInteractor works the same way with either class.

### Interface Segregation Principle (ISP)

Programmers are not forced to write or rely on interface methods they do not use. All classes depend only on the methods they need. The project shows this through  interfaces specific use cases:

- LoginInteractor uses separate LoginUserDataAccessInterface and LoginAutosaveDataAccessInterface interfaces for account lookup and autosave retrieval.
- LogoutInteractor similarly separates user updates from autosave operations with LogoutUserDataAccessInterface and LogoutAutosaveDataAccessInterface.
- RecommendFitInteractor separates clothing access from weather access using RecommendFitDataAccessInterface and WeatherDataAccessInterface.
- BrowseFoldersInteractor only needs BrowseFoldersDataAccessInterface.getAllFolders(), rather than the folder-saving operations.

### Dependency Inversion Principle (DIP)

High-level use-case logic depends on interfaces, not concrete UI or storage classes. For example:

- Controllers depend on input-boundary interfaces and not concrete interactors. For example, HandpickOutfitController holds a HandpickOutfitInputBoundary while HandpickOutfitInteractor implements it.
- HandpickOutfitInteractor calls HandpickOutfitOutputBoundary, implemented by HandpickOutfitPresenter.
- Interfaces allow different implementations. User, autosave, saved-outfit, folder, and weather access have file-backed and/or in-memory implementations, so the use cases can work with production storage.
- Recommendation logic depends on FitGenerationStrategy, so RecommendFitInteractor can use strategies such as RandomFitStrategy or CheapestFitStrategy without depending on their concrete classes.
- FileFolderDataAccessObject depends on ClothingLookupInterface for item lookups rather than on a recommendation-specific interface, keeping that dependency focused.

### Data Persistence
Data is saved in 4 CSV files, each file has its own DAO, and the interactors only reach the files through interfaces to maintain the dependency rule. 

- users.csv, stores user accounts (username,password)
- saved_outfits.csv, stores each user's saved outfits (username, outfitName, itemIds)
- autosave.csv, stores the items in My Outfit cart when the user logs out (username, itemIds)
- folders.csv, stores the folders of outfits (folderName, description, outfits)

We have a CSVClothingRepository that reads the clothing from the SavedRepository file.  

When program saves: 
- When user clicks save on an outfit, if the outfit passes the interactor's rules then the interactor calls the save() method through the interface, since the DAO implements the interface it writes the data into the saved_outfits.csv
- When the user logs out, the LogoutInteractor calls saveDraft() through the interface and the DAO writes the item IDs to autosave.csv
- When a folder is made or an outfit is added to a folder the DAO writes it to folders.csv

When the program loads the information: 
- Saved outfits and folders are loaded when the app starts
- Autosaved items are loaded when the user logs in since the LoginInteractor calls getAutosaveItems() through the interface the DAo reads autosave.csv, and the items get displayed in My Outfit cart. 

## External API
The application integrates the Open-Meteo API to retrieve weather information based on a user's geographic location.
### Why Open-Meteo?
Weather conditions are an important factor when determining whether an outfit is appropriate for a user's environment. Open-Meteo provides geographic and weather information that allows the application to generate recommendations based on actual environmental conditions rather than relying exclusively on manually entered temperature values.

The API integration is implemented in WeatherDataAccessObject.
The application uses two Open-Meteo services:
1. Geocoding API:  Converts the user's geographic input location into latitude and longitude coordinates.
2. Weather Forecast API: Retrieves current weather information using the geographic coordinates.
The retrieved information is converted into a WeatherData entity before being used by the recommendation logic.

### Weather Information
The application retrieves information including:
- Current temperature
- Apparent temperature
- Precipitation
- Wind conditions
- Humidity
- Weather conditions
Weather information is used to select clothing items suitable for the user's environment.

|Weather Condition | Recommendation Behavior |
| Temperature | Selects clothing appropriate for the apparent temperature. |
| Rain | Requires waterproof outerwear and shoes when applicable. |
| Snow | Requires snow suitable outerwear and shoes when applicable. |
| Wind | Requires windproof outerwear when applicable. |
| Hot Weather | Requires breathable tops. |
| Cold Weather | Includes outwear when required. |
Weather information therefore directly influences the application's business logic and the clothing combinations presented to users.


## Testing and Code Quality
### Automated testing
The project uses JUnit 5 to test application behavior.
Tests cover areas including:
- Personalized outfit recommendations.
- Weather-based clothing filtering
- Budget validation
- Invalid user input.
- Clothing repository retrieval
- Folder operations
- Outfit saving.
- Presenter behavior
- User account operations
- External weather data retrieval.
  
In-memory data access objects and test doubles allow business logic to be tested independently of external services and persistent files.
For example, InMemoryWeatherDataAccessObject allows recommendation tests to use predetermined weather conditions instead of relying on changing real-world weather.
This improves the reliability and reproducibility of automated tests.

### Running Tests
Run the standard automated test suite using: 
 `mvn clean test`

### Checkstyle
Checkstyle is configured to analyze production and test Java source files for coding convention violations.
Checkstyle configuration can be found at: config/checkstyle/checkstyle.xml
Checkstyle can be executed using: `mvn checkstyle:check`
To compile the application, execute the standard tests, and run the configured verification checks, use: `mvn clean verify`

The current Checkstyle configuration reports violations without failing the build, allowing the team to identify areas requiring improvement.

### Continuous Integration
The project uses GitHub Actions to automate the Maven build and standard test execution when changes are pushed or pull requests are submitted to the main branch.
The workflow configuration is located at: `.github/workflows/maven.yml`
The current workflow executes: `mvn -B clean verify --file pom.xml`

## Development Process
The project was developed collaboratively using Git and GitHub.

The development process emphasizes: 
- Modular implementation of individual use cases.
- Separation of business logic from external technologies.
- Automated testing.
- Maintainability and extensibility.
- Architectural consistency.
- Collaborative integration of individual features.
  
The team refined the application's design throughout development as new requirements and architectural challenges emerged.
One significant example was the introduction of the Strategy pattern into the recommendation system. Initially, outfit generation was handled within the recommendation use case. As the team identified different user priorities, the generation algorithms were separated into interchangeable strategies.
This refactoring improved the organization of the recommendation system while allowing it to accommodate different user needs.

### Team contributions
Victoria Djedjeian: 
- Personalized outfit recommendation use case.
- Weather API integration.
- Weather-based clothing suitability rules.
- User preference and budget filtering.
- Random and cheapest outfit recommendation strategies.
- Recommendation system architecture and extensibility.
  
## Limitations and future improvements
The current implementation has several opportunities for future development:
- Expand the clothing inventory and supported clothing categories.
- Improve the efficiency of random outfit generation for larger inventories.
- Introduce additional recommendation strategies.
- Improve account security through password hashing.
- Replace local file-based persistence with a database.
- Improve handling of unavailable external services and clothing images.
- Add more advanced personalization and outfit visualization features.

## Accessibility
The application was designed to accommodate users with different preferences and levels of experience.
### Flexibility 
Users can create outfits through multiple approaches:
- Automatic personalized recommendations
- Manual inventory browsing and handpicking
- Retrieval of previously saved outfits
This allows users to choose the approach that best suits their needs.

### Ease of Use
The graphical interface provides clearly labeled buttons, dropdown menus, and input fields.Weather information is retrieved automatically, reducing the amount of information users must provide manually.

### Error Tolerance
The application supports error tolerance through:
- Input validation.
- Plain language error messages.
- Prevention of invalid clothing combinations.
- The ability to remove selected items.
- Autosaving unfinished outfits when users log out.

## Target Audience and Limitations
The application is primarily intended for individuals seeking convenient, weather-appropriate outfit recommendations within a budget. As a desktop application, it is currently less accessible to users who primarily rely on mobile devices.

## Limitations and Future Improvements
Although the application provides its core functionality, several opportunities for future development remain.
### Recommendation System
- Introduce additional recommendation strategies.
- Improve the efficiency of random outfit generation for larger inventories.
- Introduce more advanced color compatibility and personalization rules.
- Expand the number of supported clothing categories.
- Improve outfit visualization to actually model the body type of users/ organize outfits like a manequin.

### Data Management
- Expand and regularly update the clothing inventory.
- Allow user to input their own wardrobe.
- Replace local file-based persistence with a database.
- Improve account security through password hashing.
- Improve validation and handling of persistent data.

### External Services
- Improve handling of unavailable weather services.
- Improve handling of unavailable clothing images and product links.
- Introduce additional external clothing data sources.

### User Experience
- Improve graphical interface responsiveness and visual consistency.
- Expand accessible features.
- Introduce support for mobile or web-based platforms.

The application's architectural structure and use of abstractions provide a foundation for implementing these improvements without requiring a complete redesign.

## Resource Credits
- [Open Meteo](https://open-meteo.com/)
- [Open-Meteo Geocoding API Documentation](https://open-meteo.com/en/docs/geocoding-api)
- [Open-Meteo Weather Forecast API Documentation](https://open-meteo.com/en/docs/geocoding-api)
- Java DOcumentation
- [Apache Maven](https://maven.apache.org/)
- [JSON-java](https://github.com/stleary/JSON-java)
- CSC207: Software Design course materials, University of Toronto.
- CSC207 starter code and Clean Architecture examples.
- Course materials covering SOLID principles, software design patterns, testing, and collaborative software development.

### Clothing Inventory
The clothing inventory dataset was generated with assistance from ChatGPT and is used for educational and demonstration purposes.

External clothing images, product links, and associated brand information belong to their respective owners. Product information may not reflect current prices or availability.
