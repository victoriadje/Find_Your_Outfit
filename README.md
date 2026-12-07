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

# COMPLETE BASED ON USER STORIES

## User Stories

1. As a user, I want to receive various outfit recomendations for a specific occasion, tailored to the current temperature. (Victoria)
2. As a user, I want to browse the inventory, select specific items to handpick my own outfit and save the combination. (Browse and save: Disha & Hand-pick: Sufia) 
3. As a user, I want to save my recommended and handpicked outfits under named folders (Sufia)
4. As a user, I want to be able to log out with my changes saved, so that an outfit I was in the middle of picking is still saved when I log back in. (Disha) 

## Installation and Usage 
### Prerequisites
# IS IT NECESSARY?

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
|--|--|

## Architecture

Clean Architecture, with dependencies pointing inward:
- Make different purposes of our code in different classes to keep code organized
- Test cases will be made first to ensure code works as expected
- Code will be reusable, this project can be adapted to code a similar idea without having to change much content

## Resource Credits 

## Design process 

## General explanation of classes 

## Contribution 


## Code quality: Checkstyle
Run `mvn checkstyle:check` from the project root to audit production and test Java sources.
The same audit runs during `mvn verify` and in GitHub Actions on pushes and pull requests targeting main.
Rules are defined in `config/checkstyle/checkstyle.xml`. Findings are printed to the console and saved to `target/checkstyle-result.xml`.
The audit is initially non-blocking so existing style findings do not prevent builds. To enforce the rules locally, run `mvn checkstyle:check -Dcheckstyle.failOnViolation=true`.
Review findings before merging and download the `checkstyle-report` artifact from a completed GitHub Actions run for presentation evidence. Configuration alone is not evidence of execution.
