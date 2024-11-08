# A3

**Group Assignment 3 (Grade 3)**  
Course: 1DV607 - Object-Oriented Analysis and Design  
Submitted by: Mattias Ubbesen (mu222cu), Alex Söderberg (as228gc), and Alex Lindström (al223gv)  
Date: 2024-11-08  

---

## Reflections on Assignment 3: Blackjack Game

In this assignment, we extended and improved a text-based Blackjack game with advanced design patterns to enhance flexibility and scalability. The primary focus was implementing the Abstract Factory and Visitor patterns, alongside minimizing code duplication in the views. Throughout this work, we adhered to object-oriented principles and patterns from *Applying UML and Patterns* by Craig Larman, especially SOLID and GRASP principles, ensuring a robust and maintainable code structure.

### Object-Oriented Principles: SOLID and GRASP

Our implementation strategy focused on the following SOLID principles:

1. **Single Responsibility Principle (SRP)**: Each class and method remains focused on a single responsibility. The Abstract Factory pattern helped us separate rule selection from game logic, allowing for dedicated classes to manage rule configurations.
   
2. **Open/Closed Principle (OCP)**: With the Abstract Factory and Visitor patterns, we extended the game's functionality without modifying core classes, enabling easy expansion for future rule sets or view options.

3. **Liskov Substitution Principle (LSP)**: We ensured that different factories could be swapped without altering the game’s structure, relying on abstract interfaces to handle rule variations transparently.

4. **Interface Segregation Principle (ISP)**: Specific interfaces, such as `RuleFactory` and `Visitor`, focus on individual tasks, reducing dependencies and maintaining a clear separation of roles.

5. **Dependency Inversion Principle (DIP)**: The Game class now depends on abstract factories rather than concrete rule implementations, further decoupling the game logic from specific rule setups.

Using GRASP principles supported modularity and cohesion:

- **Information Expert**: The factory classes are information experts for rule configurations, reducing dependency on the Game class for rule-specific details.
- **Controller**: The `Player` class in the controller layer directs game actions, cleanly separating input handling from game logic.
- **Low Coupling**: Observer and factory patterns help minimize dependencies across components, particularly between the Game and rule configurations.
- **High Cohesion**: With dedicated classes for rules and factories, each component remains highly cohesive, focused on specific responsibilities.

The book *Applying UML and Patterns* was particularly helpful as we implemented the Abstract Factory and Visitor patterns, providing clear examples for structuring our classes and interfaces. This guidance helped us maintain consistent design patterns that support the game’s expandability.

### Requirements and Implementation

Below is an overview of each Grade 3 requirement and how we implemented it:

#### Requirement 1: Abstract Factory for Rule Combinations
We introduced the Abstract Factory pattern to create various rule combinations, such as American and International rules, as well as a custom rule factory. Each factory implements the `RulesFactory` interface, defining its specific combination of `HitStrategy`, `NewGameStrategy`, and `EndGameStrategy`. The Game class is now parameterized by the factory, allowing for flexible rule selection. This pattern enabled us to cleanly decouple game logic from rule configurations.

#### Requirement 2: Visitor Pattern to Display Active Rules
To display the active rules without directly referencing class types, we implemented the Visitor pattern. A `RulesVisitor` was added, which each rule class accepts. This visitor then communicates the active rules to the view, allowing it to print details without the model containing type-specific information or relying on reflection. This approach maintains separation of concerns and flexibility, as we can introduce new rule types without modifying the view.

#### Requirement 3: Minimizing Duplication in Views
The `EnglishView` and `SwedishView` classes initially had duplicated functionality, prompting the creation of an abstract base class, `AbstractView`. This abstract class houses all shared logic and generic display methods. Each specific view then overrides only the language-dependent methods. This change eliminated code redundancy, improved maintainability, and kept each view class focused on its unique responsibilities.

#### Requirement 4: Updating the Class Diagram
The updated class diagram reflects our new design, including the `RulesFactory` interface and concrete factories (`AmericanRulesFactory`, `InternationalRulesFactory`, `CustomFavorPlayerRulesFactory`). It also shows the Visitor pattern, with a `RulesVisitor` interacting with the rule classes. The diagram highlights `PauseType` as an enum that manages various pause times, eliminating magic numbers and centralizing timing control. Overall, the diagram shows a cleanly modular and extensible architecture with separated responsibilities.

### Usage and Additional Information
To run the application, adjust the view and rule settings in the `App` class by swapping the hardcoded `RulesFactory` and `View` instances. By replacing the factory and view classes (e.g., using `AmericanRulesFactory` with `EnglishView`), the game can be quickly customized for different rule sets and languages. Currently, all requirements are fully implemented, though additional rule sets or views can be introduced seamlessly using the Abstract Factory and Visitor patterns. This setup ensures a highly flexible and maintainable design.