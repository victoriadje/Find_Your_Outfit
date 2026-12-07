# Find_Your_Outfit
## A personalized, weather-aware outfit recommendation application.
Find Your Outfit is a Java desktop application developed for CSC207: Software Design at the University of Toronto. It helps users find, customize, organize, and save outfits based on their personal preferences, budget, and local weather conditions.

## Team Members
- Victoria Djedjeian
- Sufia Naser
- Disha Joshi

## Table of Contents
- Project Description
- Features
- User Stories
- Installation and Usage
- Technologies Used
- Clean Architecture
- Design Patterns
- SOLID Principles
- Data Persistence
- External API
- Testing and Code Quality
- Team Contributions
- Limitations and Future Improvements
- Resource Credits
  
--
## Project Description
Choosing an outfit can be time-consuming, especially when considering changing weather conditions, personal style, and budget constraints.

Find Your Outfit simplifies this process by generating personalized outfit recommendations using a clothing inventory and real-time weather data retrieved through the Open-Meteo API.

Users can generate outfits automatically, browse individual clothing items, handpick their own combinations, and organize their favorite outfits into personalized folders.

## Features
### Personalized Outfit Recommendations
Generate outfits based on preferred clothing style, budget, geographic location, gender preference, color palette, and current weather conditions.

The application considers apparent temperature, precipitation, wind, and snow when selecting suitable clothing items.

Users can choose between two recommendation strategies:

- Random: Generates a randomly selected outfit satisfying the specified preferences.
- Cheapest: Generates the lowest-cost outfit satisfying the specified preferences.

### Inventory Browsing
- Browse available clothing items.
- Filter items according to personal preferences.
- View clothing information, prices, images, and store details.
- Select individual items to create personalized outfits.

### Saving Outfits to Folders
- Save handpicked outfits or generated outfits to folders
- Name folders and add descriptions
- Remove outfits from folders

# COMPLETE BASED ON USER STORIES

## User Stories

1. As a user, I want to receive various outfit recomendations for a specific occasion, tailored to the current temperature. (Victoria)
2. As a user, I want to browse the inventory, select specific items to handpick my own outfit and save the combination. (Browse and save: Disha & Hand-pick: Sufia) 
3. As a user, I want to save my recommended and handpicked outfits under named folders (Sufia)
4. As a user, I want to be able to log out with my changes saved, so that an outfit I was in the middle of picking is still saved when I log back in. (Disha) 

## Installation and Usage 

## Running the Application
Navigate to:

src/main/java/com/outfitgen/app/Main.java

Run the main() method in the Main class.

Ensure that the working directory is set to the project root so that the application can access its local clothing repository and persistence files.
## Using the Application
1. Register as a user or log in
2. Choose whether to generate an outfit or browse the clothing inventory.
3. If decided to generate an outfit, enter your preferences. That is, your desired budget, location, style, etc.
4. Click the button Generate Outfit and see the recommended clothing combination.
5. Regenerate an outfit recommendation or manually select clothing items.
6. Save your preferred outfits into personalized folders.

## Technologies used
|Technology | Purpose |
|--|--|
|Java | Application development |
|Java Swing | Graphical user interface |
| Maven | Dependency management and build automation|
| Open-Meteo API | Weather and geographic data retrieval |
|Apache Commons CSV| CSV parsing and clothing inventory retrieval |
| JUnit 5 | Automated testing |
| Checkstyle | Static code quality analysis |
| ChatGPT | CSV file for Clothing items repository generator |


## Clean Architecture

The application follows Clean Architecture to separate business logic from user interface and infrastructure concerns.
The project is organized into six main packages under src/main/java/com/outfitgen/:
# SHOULD WE LIST THEM AND THEIR FUNCTION?

### Entities
- ClothingItems
- FolderFactory
- Outfit
- OutfitFolder
- User
- UserChoices
- UserFactory
- WeatherData 

- Make different purposes of our code in different classes to keep code organized
- Test cases will be made first to ensure code works as expected
- Code will be reusable, this project can be adapted to code a similar idea without having to change much content

## External API
The application integrates the Open-Meteo API to retrieve weather information based on a user's geographic location.
The API integration is implemented in WeatherDataAccessObject.
The application uses:
- Geographic coordinates
- Current temperature
- Apparent temperature
- Precipitation
- Wind conditions
- Humidity
- Weather conditions
Weather information is used to select clothing items suitable for the user's environment.
For example:
- Rainy conditions require appropriate waterproof clothing.
- Snowy conditions require snow-suitable clothing.
- Windy conditions require suitable wind-resistant outerwear.
- Hot conditions prioritize breathable tops.
The API is accessed through a data access interface, keeping external communication separate from recommendation logic.

## Testing and Code Quality
### Automated testing
The project uses JUnit 5 to test application behavior.
Tests cover areas including:
- Outfit recommendation
- Weather-based clothing filtering
- Budget validation
- Clothing repository retrieval
- Folder operations
- Presenter behavior
- User account operations
In-memory data access objects and test doubles allow business logic to be tested independently of external services and persistent files.
Tests can run using: `mvn clean test`

### Checkstyle
Checkstyle is configured to analyze production and test Java source files for coding convention violations.
Checkstyle configuration can be found at: config/checkstyle/checkstyle.xml
Checkstyle can be run using: `mvn checkstyle:check`
The current configuration reports violations without failing the build.


## Development Process
The project was developed collaboratively using Git and GitHub.

The development process emphasizes modular implementation, testing, architectural consistency, and maintainability.

### Team contributions
Victoria Djedjeian: 
- Personalized outfit recommendation feature.
- Weather API integration.
- Weather-based clothing filtering.
- Recommendation strategy implementation.
  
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

- The implementation gives every user several ways to build an outfit: automatic recommendations based on personal preferences, browsing + handpicking from the inventory, and saving outfits into folders.
- The interface has clearly labelled buttons, dropdown filters and plain-language messages such as "That item is already in your outfit."
- Tolerates errors by validating input, blocking impossible outfits (like two pairs of shoes), letting users remove items, and autosaving an in-progress outfit when they log out. Effort stays low: weather is fetched automatically, an outfit can be generated in one click.
- Application is aimed at busy people who want weather-appropriate outfit ideas on a budget. It is less likely to be used by people who only use phones, or have little interest in fashion.

## Resource Credits
