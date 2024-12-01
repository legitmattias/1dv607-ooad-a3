# A3

**Group Assignment 3 (Grade 2)**  
Course: 1DV607 - Object-Oriented Analysis and Design  
Submitted by: Mattias Ubbesen (mu222cu), Alex Söderberg (as228gc), and Alex Lindström (al223gv)  
Date: 2024-11-08  

## Reflections on Assignment 3: Blackjack Game

In this assignment, we worked on extending and improving an existing codebase for a text-based Blackjack game. This task allowed us to apply object-oriented design principles and design patterns, such as SOLID and GRASP, as well as use patterns and techniques from *Applying UML and Patterns, 3rd Edition* by Craig Larman. Additionally, we implemented specific requirements to ensure that the game is both playable and structurally robust.

### Object-Oriented Principles: SOLID and GRASP

Throughout the assignment, we focused heavily on following the SOLID principles:

1. **Single Responsibility Principle (SRP)**: We ensured that each class and method has a clear, focused responsibility. For instance, `FavorPlayerEndGameStrategy` is a standalone class solely responsible for determining if the dealer or player wins based on their scores. This reduces coupling and makes the class easy to modify if the logic for determining the winner needs to be updated.

2. **Open/Closed Principle (OCP)**: By adhering to the existing use of interfaces for strategies (like with`HitGameStrategy`), we implemented `EndGameStrategy` in a corresponding way, and this way we can add new rules without altering existing code. For example, the new `Soft17HitStrategy` class is an extension that implements the same interface as other strategies for deciding if the dealer should draw more cards.

3. **Liskov Substitution Principle (LSP)**: We adhered to LSP by ensuring that all implementations of our interfaces can substitute for each other without changing the program's functionality. For example, `FavorPlayerEndGameStrategy` can be replaced by `BasicEndGameStrategy` without affecting other parts of the code.

4. **Interface Segregation Principle (ISP)**: We created narrow, specific interfaces such as `GameActionListener` and `CardDealtObserver`. These interfaces focus on individual tasks (handling game actions and updating on card deals) and avoid unnecessary dependencies.

5. **Dependency Inversion Principle (DIP)**: We made sure that modules depend on abstractions rather than concrete implementations. This is visible in how we use `RulesFactory` to create and assign strategies, making it easy to swap out or add new rules without impacting the main code.

We also applied GRASP principles, especially:

- **Information Expert**: Responsibilities are assigned to classes that have the most knowledge of the necessary information. For instance, `Dealer` is responsible for dealing cards because this class has access to the deck.
- **Controller**: The `Player` class in the controller layer functions as the "controller" and manages calls between user input and game logic.
- **Low Coupling**: By using observer and strategy patterns, we reduced coupling between different parts of the system, especially between the view and the model. Input from user is provided through the `GameActionListener` that maps keys to corresponding game actions, thus separating the key-bindings to the actual method calls.
- **High Cohesion**: We organized classes and methods to have high cohesion, meaning they are responsible for specific tasks only.

The book *Applying UML and Patterns* was a helpful guide throughout our work, inspiring us with examples on how to create UML diagrams and maintain a consistent object-oriented design. This helped us make thoughtful decisions about design patterns and ensured a sustainable solution.

### Requirements and Implementation

Below is a discussion of each requirement and how we implemented it in our solution.

#### Requirement 1 and 2: Basic Playability and initial Class Diagram
We started by building and running the existing codebase to get a sense of its structure. The initial code was not fully playable, so we analyzed the provided class diagram and source code to understand the existing design. Our primary focus was on creating a more robust architecture that could support various game rules and functionalities while maintaining flexibility and adhering to object-oriented principles.

By thoroughly studying the class structure, we pinpointed components that required enhancement, allowing us to set a solid foundation for implementing additional features and rules. 

#### Requirement 3: Implementing the `stand` Operation
For the `stand` operation, we followed the provided sequence diagram to ensure the operation was executed correctly. When the player chooses to stand, the `stand` operation initiates the dealer's turn and uses the active `HitStrategy` to determine if the dealer should draw more cards. This solution minimizes dependencies between classes and allows the strategy to be easily swapped if game rules change.

#### Requirement 4: Removing Hidden Dependencies Between Controller and View
Initially, we struggled to pinpoint the hidden dependency between the controller and view. After further analysis, we realized it stemmed from the tight coupling between input handling in the view and the specific methods it invoked in the controller. To resolve this, we introduced the `GameActionListener` interface, which enables the view to communicate with the controller without directly relying on specific methods. This approach improves modularity and reduces coupling, creating a cleaner separation between the view and controller.

#### Requirement 5: Implementing a New Rule Variant for "Soft 17"
We implemented the "soft 17" rule by creating the `Soft17HitStrategy` class that implements the `HitStrategy` interface. Soft 17 means that the dealer should draw another card if they have a score of 17 with at least one ace valued at 11. We placed the logic for this rule in `Soft17HitStrategy` and used `RulesFactory` to configure which strategies are used in the game. This solution follows OCP (Open/Closed Principle), as we can add new strategies without altering existing code.

#### Requirement 6: Flexible Strategy for Determining the Winner
To determine the winner in case of a tie, we created the `FavorPlayerEndGameStrategy`, which favors the player over the dealer if they have the same score. This strategy implements the `EndGameStrategy` interface and follows the same pattern as other strategies, allowing additional variants to be added without changing the logic in `Dealer`.

#### Requirement 7: Refactoring Card Dealing Logic
We identified duplicated code for dealing cards in multiple classes. By creating an interface `DealsCards`, implemented by `Dealer`, we centralized this logic and reduced code duplication. The two methods `dealToDealer` and `dealToPlayer` handle the dealing without the classes using them needing to know specific implementation details, thus also removing the dependency to the `Deck` class in the strategies. This follows both the GRASP principles *High Cohesion* and *Low Coupling* as well as the SOLID principle *SRP* (Single Responsibility Principle).

#### Requirement 8: Observer Pattern for Notifying the View of Card Deals
To implement the requirement that views be notified of card deals, we used an `Observer` pattern where `Dealer` acts as the "publisher" and `Player` register itself as "observer". Every time a card is dealt, the `Player` receive a notification to update the screen through the `View` and implement a pause. The pauses are controlled by an enum `PauseType`, which specifies the pause duration based on the event. This ensures that the controller doesn't handle display-specific logic (like pause time), increasing the separation between controller and view.

#### Requirement 9: Updating the Class Diagram
We updated the class diagram to reflect the current structure and changes made. The diagram now shows the `DealsCards` interface and its implementation in `Dealer` to handle card dealing in a way that reduces code duplication. We also added new strategy classes like `Soft17HitStrategy` and `FavorPlayerEndGameStrategy`, which use the strategy pattern to control both the dealer's card drawing and the game's ending logic. These additions provide flexibility and allow for future additions of new rules.

The diagram also shows the observer pattern, where `Dealer` is the publisher and `Player` (in controller)  acts as observer, enabling dynamic updates to the user interface (the `View`) when cards are dealt. The `Player` class functions as the controller and uses `GameActionListener` to handle player actions based on input, clearly separating player actions from the game logic. These changes contribute to increased flexibility and a clearer distribution of responsibilities in the code, making the game easier to maintain and extend.

### Usage and Additional Information

To run the application, simply compile and execute the code. The default configuration uses `EnglishView` for the game display, though switching to `SwedishView` is straightforward. To change the language, uncomment the line initializing `SwedishView` and comment out `EnglishView` in the `App` class. Both views support the same gameplay functionality, allowing you to play the game in either language without altering any other part of the code.