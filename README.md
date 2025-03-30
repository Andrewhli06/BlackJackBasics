# Black Jack Basics

## About

As an avid BlackJack and card counting enjoyer, I wanted to make a BlackJack application to emulate that experience in the comfort of my home. Not only that, but I want this application to be a place for me and other amateur BlackJack players to test out potential strategies, learn to count cards/practice counting cards, and play without stakes. Additionally, as an amateur, I want this application to show career earnings and other associated insights, as well as help keep track of the count to help me improve my game.

## User Stories

User Stories Phase 0:
- As a user, I want to be able to see my bankroll (what chips the user has)
- As a user, I want to be able to add chips to my bankroll (deposit)
- As a user, I want to be able to remove chips from my bankroll (withdraw)
- As a user, I want to be able to add or remove decks from the dealer's shoe
- As a user, I want to be able to increase and decrease my bet size
- As a user, I want to be able to reset my statistics

User Stories Phase 2:
- As a user, I want to be able to save my game statistics (if I so choose)
- As a user, I want to be able to load my game statistics (if I so choose)
- As a user, I want to be able to save and load the state of my game (if I so choose)
- As a user, I want to be able to save and load my bankroll (if I so choose)

## Instructions for End User
- You can add an arbitrary amount of chips to your bankroll by clicking the deposit button, and entering any non-negative integer
- You can view all your bankroll chips by clicking the check bankroll button
- You can remove chips from your bankroll (an arbitrary amount, considering you have an arbitrary amount of chips), by clicking the withdraw button, and entering a non-negative integer that does not exceed your total bankroll amount
- You can sort your chips in ascending order by clicking the sort chips (from biggest to smallest) button. Then, you can verify its effect by checking your bankroll.
- You can locate my visual component by clicking the check bankroll button, or by playing the game (final play button)
- You can save the state of my application by clicking the save button on the first screen, after having completed some action (Warning: do not click save before performing any actions, it will reset all your data).
- You can reload the state of my application by clicking the load button on the first screen of the application.

## Phase 4: Task 2 - Sample event logging console print out
Fri Mar 28 13:29:41 PDT 2025
Deposited 0 in chips: []
Fri Mar 28 13:29:44 PDT 2025
Deposited 123 in chips: [100, 5, 5, 5, 5, 1, 1, 1]
Fri Mar 28 13:29:46 PDT 2025
Withdrew 12 in chips: [5, 5, 1, 1]
Fri Mar 28 13:29:49 PDT 2025
Deposited 123 in chips: [100, 5, 5, 5, 5, 1, 1, 1]
Fri Mar 28 13:29:50 PDT 2025
Sorted chips in descending order

## Phase 4: Task 3 - Reflection
- If I had more time to work on this project, I would likely introduce an abstract class for the player and dealer called "PlaysGame". Seeing as they both "play" the game, they do have similar methods related to their hands. I would then refactor those methods so that the player and dealer classes can just call upon their superclass (PlaysGame).
- I would likely break up my ui classes into even more classes so that I can enforce the single responsibility principle (to increase cohesion). Most notably, I would refactor BlackJackPanel, and separate it into the game components, menu components, save/load components, etc. This would clean up the UML diagram, seeing as BlackJackPanel has a lot of associations.


