# TypingRaceSimulator

A Java-based typing race simulation game developed as part of the ECS414U Object-Oriented Programming module.

---

## Project Structure

```
TypingRaceSimulator/
├── Part1/        # Textual, terminal-based simulation (Part I)
└── Part2/        # Graphical user interface version (Part II)
```

---

## Dependencies

- **Java JDK 11 or later** - required for both parts  
  Download: https://adoptium.net/
- **No external libraries** - the GUI uses Java Swing, which is included in the standard JDK
- **BlueJ (optional)** - developed using BlueJ, but can be compiled and run from the command line

---

## Part I - Terminal Version

### What it does
A text-based simulation of a typing race. Typists advance through a passage character by character each turn, with accuracy ratings determining whether they type correctly or slide back. Features include burnout mechanics, mistype tracking, and a configurable race setup.

### How to run (command line)

```bash
cd Part1
javac *.java
java TypingRace
```

### How to run (BlueJ)
1. Open BlueJ
2. File → Open Project → select the `Part1/` folder
3. Right-click `startRace` → `void main(String[] args)` → OK

---

## Part II - GUI Version

### What it does
A fully interactive Swing GUI version of the simulation. Features include:

- **Race configuration** - short/medium/long passages or custom text, 2–6 typists, difficulty modifiers
- **Typist customisation** - typing style, keyboard type, symbol, colour, accessories, and sponsor
- **Live race screen** - passage text with character-by-character progress highlighting per typist
- **Statistics screen** - WPM, accuracy %, burnout count, accuracy delta, and side-by-side comparison view
- **WPM graph** - line graph of WPM history across races
- **Leaderboard** - cumulative points with badges (Option A)
- **Sponsor & prize system** - earnings, sponsor bonuses, and upgrade shop (Option B)

### How to run (command line)

```bash
cd Part2
javac *.java
java TypingRaceGUI
```

### How to run (BlueJ)
1. Open BlueJ
2. File → Open Project → select the `Part2/` folder
3. Right-click `TypingRaceGUI` → `void startRaceGUI()` → OK

---

## Difficulty Modifiers

| Modifier       | Effect                                                                      |
|----------------|-----------------------------------------------------------------------------|
| Autocorrect    | Halves the slide-back amount on a mistype                                   |
| Caffeine Mode  | +10% accuracy for first 10 turns, then -5% accuracy + higher burnout risk   |
| Night Shift    | All typists lose 5% accuracy                                                |

## Typing Styles

| Style          | Base Accuracy |
|----------------|---------------|
| Touch Typist   | 92%           |
| Hunt & Peck    | 65%           |
| Phone Thumbs   | 75%           |
| Voice-to-Text  | 55%           |

## Keyboard Types

| Keyboard       | Accuracy Modifier |
|----------------|-------------------|
| Mechanical     | +5%               |
| Membrane       | +0%               |
| Touchscreen    | -5%               |
| Stenography    | +10%              |

## Accessories

| Accessory                   | Effect                                          |
|-----------------------------|-------------------------------------------------|
| Wrist Support               | Reduces burnout duration by 1 turn              |
| Energy Drink                | +5% accuracy first half of race, -5% second half|
| Noise-Cancelling Headphones | +3% accuracy throughout the race                |

## Sponsors

| Sponsor    | Bonus Condition                              | Reward   |
|------------|----------------------------------------------|----------|
| KeyCorp    | Finish without a single burnout              | +50 coins|
| SpeedyKeys | Finish in 1st place                          | +30 coins|
| FocusFuel  | Finish with 1 or fewer burnouts              | +20 coins|

---

## Git Branching Strategy

- `main` - stable, production-ready code
- `gui-development` - all Part II GUI work developed here, merged into `main` on completion

---

## Author

Ana Razlog - ECS414U, Queen Mary University of London
