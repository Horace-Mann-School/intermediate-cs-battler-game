# Intermediate CS Battler Game

Pocket monster turn-based combat game! 

> The assignments from earlier in the year (Character, Enemy, Battle loop) are in [archived/README.md](archived/README.md).

## Running the game

<<<<<<< HEAD
Check Google Classroom for how those portions will be submitted.


Part 2: Enemy.java
Objective
Students will create an Enemy class and revise the Character class to improve encapsulation You will turn in:

A revised Character and Enemy class in the shared repository
A photo of your updated UML diagrams
A pull request of your code that has a commit history on Github
Reflection question answers submitted in a Google Document to Classroom
A successful submission of these assignments is necessary for a full grade; failure to submit all requirements on time will result in a late-grade penalty.

Specifications:
Player.java should be revised to support encapsulation. Your Player class should include:

Accessor and mutator methods for values that should be changed
Validation included in each mutator method to constrain values to be non-negative
A revised constructor that calls the mutator methods to validate the data
Enemy.java should largely mirror Player.java. Students will largely copy and paste this logic
A Runner.java file where students will call the attack accessor method for the Character and use that returned value to lower the HP of the Enemy. Then, the Enemy should do the same to the Character.
Both should only allow the attack to occur if the HP is zero
Reflection Questions:
Answer these in a separate Google Doc attached to the assignment.

Why is it useful to encapsulate classes by setting their fields to private?
Why do you think we have the battle occurring in Runner, and not in Character or Enemy?
For our game, right now we have a Character and Enemy just hitting each other with their attack, and lowering their HP. Give me at least 2 ways we could add in functionality to make this more dynamic and interesting.
=======
From the project folder:

```sh
javac -d bin src/*.java
java -cp bin Runner
```

To run your team's tests, compile `src/` and your test file together, then run the test class, like so:

```sh
javac -d bin src/*.java tests/TestMove.java
java -cp bin TestMove
```

Each test file prints `PASS` or `FAIL` for each test. Test 0 already passes and shows the pattern. The others are comments that describe the test: you write the code for them.

## How a turn works

`Battle.start()` runs rounds until a Character faints. Each round, the faster Character goes first (a tie is a coin flip). Each fighter's turn is `Battle.takeTurn()`, which has one step for each team:

1. **StatusEffect team:** call `user.canAct()`. If it returns false, skip the turn.
2. **StatusEffect team:** if the user fainted from status damage, end the turn.
3. **UsableItem team:** the human chooses 1) Attack or 2) Item. The enemy always attacks.
4. **Move team:** show the three moves. The human picks one, the enemy picks one at random, then call `move.execute(user, target)`.
5. **UsableItem team:** show the remaining items. The human picks one and uses it on their own Character.

Until step 4 is written, Battle calls a temporary `basicAttack()` so the game still runs. The Move team deletes it.

Use `Utility.readChoice(input, min, max)` whenever the human picks something. It keeps asking until they type a valid number.

---

# Data Model

Part 1 shows each class on its own, with its rules and example objects. Part 2 shows how the classes connect.

Getters, setters, constructors, and `toString()` are left out of the diagrams unless they matter to another class. Every class should still have them, and every constructor and setter should validate its input with the `Utility` methods.

## Part 1: Individual Classes

### Battle

```mermaid
classDiagram
    class Battle {
        -player: Player
        -enemy: Player
        -input: Scanner
        -roundNumber: int
        -screen: Screen
        +Battle(player: Player, enemy: Player)
        +start() void
        -takeTurn(attacker: Player, defender: Player, isHuman: boolean) void
        -playerGoesFirst() boolean
        +isOver() boolean
        +getWinner() Player
    }
```

- `player` is the human, who types choices. `enemy` is the computer, which picks at random.
- `playerGoesFirst()` is `true` if the player's Character has the higher speed. A tie is a coin flip.
- `getWinner()` returns the Player whose Character is still standing, or null if the battle isn't over.

### Player

```mermaid
classDiagram
    class Player {
        -name: String
        -character: Character
        -item1: UsableItem
        -item2: UsableItem
        -item3: UsableItem
        +getName() String
        +getCharacter() Character
        +useItem(slot: int, target: Character) void
        +hasItems() boolean
    }
```

- A Player has up to 3 UsableItems. An empty slot is null.
- `useItem(slot, target)` uses the item in slot 1, 2, or 3 on target, then empties that slot.

### Character

```mermaid
classDiagram
    class Character {
        -name: String
        -health: int
        -maxHp: int
        -height: double
        -level: int
        -type: Type
        -attack: int
        -speed: int
        -move1: Move
        -move2: Move
        -move3: Move
        -status: StatusEffect
        -heldItem: HeldItem
        -sprite: Sprite
        +getMove(number: int) Move
        +takeDamage(amount: int) void
        +heal(amount: int) void
        +increaseStat(stat: StatType, amount: int) void
        +applyStatus(effect: StatusEffect) boolean
        +clearStatus() void
        +canAct() boolean
        +isFainted() boolean
    }
```

- A Character has up to 3 moves. `getMove(number)` returns move 1, 2, or 3, and throws an `IllegalArgumentException` for any other number.

### Type

```mermaid
classDiagram
    class ElementTypes {
        <<enumeration>>
        FIRE
        WATER
        GRASS
    }

    class Type {
        -element: ElementTypes
        +Type(element: ElementTypes)
        +getElement() ElementTypes
        +calculateMultiplier(attacking: ElementTypes, defending: ElementTypes)$ double
        +printTypeInteraction(attacking: ElementTypes, defending: ElementTypes)$ void
    }

    Type --> ElementTypes
```

| Attacking ↓ / Defending → | FIRE | WATER | GRASS |
| --- | --- | --- | --- |
| **FIRE** | 1.0 | 0.5 | 2.0 |
| **WATER** | 2.0 | 1.0 | 0.5 |
| **GRASS** | 0.5 | 2.0 | 1.0 |

- 2.0 means the defender is weak to the attack. 
- 0.5 means the defender is strong against it. 
- 1.0 is neutral

### Move

```mermaid
classDiagram
    direction TB
    class Move {
        -name: String
        -type: Type
        -category: AttackCategories
        -power: int
        -stat: StatType
        -amount: int
        -effect: StatusEffect
        -accuracy: double
        +execute(user: Character, target: Character) void
        -calculateDamage(user: Character, target: Character) int
    }

    class AttackCategories {
        <<enumeration>>
        ATTACK
        BUFF
        INFLICT
    }

    class StatType {
        <<enumeration>>
        ATTACK
        SPEED
    }

    class tackle["tackle : Move"]
    <<example>> tackle
    tackle : name = "Tackle"
    tackle : type = GRASS
    tackle : category = ATTACK
    tackle : power = 40
    tackle : accuracy = 1.0

    class growth["growth : Move"]
    <<example>> growth
    growth : name = "Growth"
    growth : type = GRASS
    growth : category = BUFF
    growth : stat = ATTACK
    growth : amount = 10
    growth : accuracy = 1.0

    class sleepPowder["sleepPowder : Move"]
    <<example>> sleepPowder
    sleepPowder : name = "Sleep Powder"
    sleepPowder : type = GRASS
    sleepPowder : category = INFLICT
    sleepPowder : effect = sleep
    sleepPowder : accuracy = 0.75

    Move --> AttackCategories
    Move --> StatType
    Move <.. tackle : example of
    Move <.. growth : example of
    Move <.. sleepPowder : example of
```

### StatusEffect

```mermaid
classDiagram
    direction TB
    class StatusEffect {
        -name: String
        -turnsRemaining: int
        -damagePerTurn: int
        -selfHitChance: double
        +StatusEffect(other: StatusEffect)
        +onTurnStart(c: Character) boolean
        +isExpired() boolean
    }

    class poison["poison : StatusEffect"]
    <<example>> poison
    poison : name = "Poison"
    poison : turnsRemaining = 5
    poison : damagePerTurn = 8

    class sleep["sleep : StatusEffect"]
    <<example>> sleep
    sleep : name = "Sleep"
    sleep : turnsRemaining = 2

    class confused["confused : StatusEffect"]
    <<example>> confused
    confused : name = "Confused"
    confused : turnsRemaining = 3
    confused : selfHitChance = 0.5

    StatusEffect <.. poison : example of
    StatusEffect <.. sleep : example of
    StatusEffect <.. confused : example of
```

`onTurnStart(c)` returns whether the Character can act this turn, and lowers `turnsRemaining` by 1.

- **Poison** deals `damagePerTurn` damage, then returns true.
- **Sleep** does no damage and returns false.
- **Confused** checks `Math.random() < selfHitChance`. If it's true, the Character damages itself and the method returns false. Otherwise it returns true.

`isExpired()` is true once `turnsRemaining` reaches 0. The constructor throws an `IllegalArgumentException` if `turnsRemaining` is 0 or less.

The copy constructor matters because a Move holds one StatusEffect object and can use it on many Characters. `applyStatus()` gives each Character its own copy, so each one counts down separately.

### HeldItem

```mermaid
classDiagram
    direction TB
    class HeldItem {
        -name: String
        -attackMultiplier: double
        -damageReduction: double
        -protectsAgainst: String
        +modifyAttack(damage: int) int
        +modifyDefense(damage: int) int
        +blocksStatus(effect: StatusEffect) boolean
    }

    class powerBand["powerBand : HeldItem"]
    <<example>> powerBand
    powerBand : name = "Power Band"
    powerBand : attackMultiplier = 1.2

    class ironShield["ironShield : HeldItem"]
    <<example>> ironShield
    ironShield : name = "Iron Shield"
    ironShield : damageReduction = 0.2

    class antidoteCharm["antidoteCharm : HeldItem"]
    <<example>> antidoteCharm
    antidoteCharm : name = "Antidote Charm"
    antidoteCharm : protectsAgainst = "Poison"

    HeldItem <.. powerBand : example of
    HeldItem <.. ironShield : example of
    HeldItem <.. antidoteCharm : example of
```

- Unused fields default to neutral values: `attackMultiplier = 1.0`, `damageReduction = 0.0`, and `protectsAgainst = null`.
- `modifyAttack(30)` with a Power Band returns 36. `modifyDefense(30)` with an Iron Shield returns 24.
- `blocksStatus(effect)` is true when the effect's name matches `protectsAgainst`. It returns false when `effect` is null.
- The constructor throws an `IllegalArgumentException` if `attackMultiplier` is 0 or less, or if `damageReduction` is less than 0.0 or 1.0 or more.

### UsableItem

```mermaid
classDiagram
    direction TB
    class UsableItem {
        -name: String
        -category: ItemCategory
        -amount: int
        -stat: StatType
        +use(target: Character) void
    }

    class ItemCategory {
        <<enumeration>>
        HEAL
        BUFF
    }

    class potion["potion : UsableItem"]
    <<example>> potion
    potion : name = "Potion"
    potion : category = HEAL
    potion : amount = 20

    class xAttack["xAttack : UsableItem"]
    <<example>> xAttack
    xAttack : name = "X-Attack"
    xAttack : category = BUFF
    xAttack : amount = 10
    xAttack : stat = ATTACK

    class celsius["celsius : UsableItem"]
    <<example>> celsius
    celsius : name = "Celsius"
    celsius : category = BUFF
    celsius : amount = 10
    celsius : stat = SPEED

    UsableItem --> ItemCategory
    UsableItem <.. potion : example of
    UsableItem <.. xAttack : example of
    UsableItem <.. celsius : example of
```

- `use(target)` calls `target.heal(amount)` for a HEAL item, or `target.increaseStat(stat, amount)` for a BUFF item.
- `stat` is null for HEAL items.
- The constructor throws an `IllegalArgumentException` if `amount` is 0 or less, or if a BUFF item has a null `stat`.
- `toString()` reads like `Potion (heals 20 HP)`.

### Sprite and Screen

```mermaid
classDiagram
    class Sprite {
        -art: String[]
        -width: int
        -height: int
        -offsetX: int
        -offsetY: int
        +getArt() String[]
        +getWidth() int
        +getHeight() int
        +setOffset(dx: int, dy: int) void
        +animateHit() void
    }

    class Screen {
        -player: Player
        -enemy: Player
        -terminal: PrintStream
        -log: ArrayList~String~
        +render() void
        +pause(ms: int)$ void
        -draw(canvas: char[][], sprite: Sprite, x: int, y: int) void
    }

    Screen ..> Sprite : draws
    Sprite ..> Screen : animateHit() calls render() and pause()
```

- Screen places the enemy's sprite at the top right and the player's at the bottom left. `Screen.draw()` adds the sprite's `offsetX` and `offsetY` to that spot.
- When a Move hits a Character, `takeDamage()` calls `sprite.animateHit()`. It shakes the sprite by changing its offset a few times, calling `render()` and `Screen.pause()` between frames, then sets the offset back to 0.
- `render()` reads every Character's current values through its getters, so nothing else has to tell the Screen when something changes. `animateHit()` is the one exception.
- Once a Screen exists, everything printed with `System.out.println()` also goes into the Screen's log. The last 8 lines are shown above the battle picture.

## Part 2: Relationship Diagram

Each class shows only the fields and methods that refer to another class in the diagram. Example objects are left out so the diagram stays readable. They're shown in Part 1.

```mermaid
classDiagram
    direction LR

    class Battle {
        -player: Player
        -enemy: Player
        -screen: Screen
        +getWinner() Player
    }

    class Screen {
        -player: Player
        -enemy: Player
        +draw(canvas: char[][], sprite: Sprite, x: int, y: int) void
    }

    class Player {
        -character: Character
        -item1: UsableItem
        -item2: UsableItem
        -item3: UsableItem
        +getCharacter() Character
        +useItem(slot: int, target: Character) void
    }

    class Character {
        -type: Type
        -move1: Move
        -move2: Move
        -move3: Move
        -status: StatusEffect
        -heldItem: HeldItem
        -sprite: Sprite
        +getMove(number: int) Move
        +increaseStat(stat: StatType, amount: int) void
        +applyStatus(effect: StatusEffect) boolean
    }

    class Type {
        -element: ElementTypes
        +calculateMultiplier(attacking: ElementTypes, defending: ElementTypes)$ double
    }

    class ElementTypes {
        <<enumeration>>
    }

    class Move {
        -type: Type
        -category: AttackCategories
        -stat: StatType
        -effect: StatusEffect
        +execute(user: Character, target: Character) void
    }

    class AttackCategories {
        <<enumeration>>
    }

    class StatType {
        <<enumeration>>
    }

    class StatusEffect {
        +StatusEffect(other: StatusEffect)
        +onTurnStart(c: Character) boolean
    }

    class HeldItem {
        +blocksStatus(effect: StatusEffect) boolean
    }

    class UsableItem {
        -category: ItemCategory
        -stat: StatType
        +use(target: Character) void
    }

    class ItemCategory {
        <<enumeration>>
    }

    class Sprite {
        +animateHit() void
    }

    Battle "1" o-- "2" Player
    Battle "1" *-- "1" Screen
    Screen "1" --> "2" Player
    Screen ..> Sprite : draws
    Player "1" o-- "1" Character
    Player "1" o-- "0..3" UsableItem
    Character "1" *-- "3" Move
    Character "1" --> "1" Type
    Character "1" *-- "0..1" StatusEffect : own copy
    Character "1" o-- "0..1" HeldItem
    Character "1" *-- "1" Sprite
    Type --> ElementTypes
    Move --> Type
    Move --> AttackCategories
    Move --> StatType
    Move --> "0..1" StatusEffect
    Move ..> Character : executes on
    StatusEffect ..> Character : acts on
    HeldItem ..> StatusEffect : checks
    UsableItem --> ItemCategory
    UsableItem --> StatType
    UsableItem ..> Character : used on
    Sprite ..> Screen : animateHit
```

**Key:** `*--` composition (owned) · `o--` aggregation (held) · `-->` association · `..>` dependency · `<..` "example of" (the example points up to its class) · `$` static
>>>>>>> 50b526aad1e30a58e81391d9b92bc90970ce1eda
