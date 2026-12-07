# Find_Your_Outfit
## A personalized, weather-aware outfit recommendation application.
Find Your Outfit is a Java desktop application developed for CSC207: Software Design at the University of Toronto. It helps users find, customize, organize, and save outfits based on their personal preferences, budget, and local weather conditions.

## Team Members
- Victoria Djedjeian
- Sufia Naser
- Disha Joshi

## Table of Contents
- [Project Description](Project Description)
- 
--
## Project Description
Have you ever been overwhelmed in deciding which outfit to wear when you're on a time crunch?
Well fear not for we have created an application that will help generate good outfits for your catered style, input the temperature, budget, and reason for needing a marvelous outfit! 
Personalized outfit generator: you specify the vibe, the temperature, and your budget for the day, and the app assembles outfits using real items, complete with store information and pricing for each piece.
- Project for the CSC207 (Software Design) course, University of Toronto.

## Features
- User registration and login 
- Preferences: vibe, price range, measurements (private), and location 
- Outfit generation based on weather, vibe, and budget
- Inventory browsing (shirts, pants, shoes, jewelry, hair do and make-up suggestions)
- Saving and viewing favorite outfits
- Plan your own outfit on a model before trying it on   

## User Stories/ Features

1. As a user, I want to receive various outfit recomendations for a specific occasion, tailored to the current temperature. (Victoria)
2. As a user, I want to browse the inventory, select specific items to handpick my own outfit and save the combination. (Browse and save: Disha & Hand-pick: Sufia) 
3. As a user, I want to save my recommended and handpicked outfits under named folders (Sufia)
4. As a user, I want to be able to log out with my changes saved, so that an outfit I was in the middle of picking is still saved when I log back in. (Disha) 

## Architecture

Clean Architecture, with dependencies pointing inward:
- Make different purposes of our code in different classes to keep code organized
- Test cases will be made first to ensure code works as expected
- Code will be reusable, this project can be adapted to code a similar idea without having to change much content

## Resource Credits 

## App launching instruction 

## Design process 

## General explanation of classes 

## Contribution 


## Code quality: Checkstyle
Run `mvn checkstyle:check` from the project root to audit production and test Java sources.
The same audit runs during `mvn verify` and in GitHub Actions on pushes and pull requests targeting main.
Rules are defined in `config/checkstyle/checkstyle.xml`. Findings are printed to the console and saved to `target/checkstyle-result.xml`.
The audit is initially non-blocking so existing style findings do not prevent builds. To enforce the rules locally, run `mvn checkstyle:check -Dcheckstyle.failOnViolation=true`.
Review findings before merging and download the `checkstyle-report` artifact from a completed GitHub Actions run for presentation evidence. Configuration alone is not evidence of execution.
