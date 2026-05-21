# 🐒🚀 Space Monkey

**Space Monkey** is a retro-style Java arcade game where you pilot a banana-fueled spaceship as a daring monkey astronaut! Dodge asteroids, collect fruits, and try to survive in deep space.

![Screenshot 2025-04-07 123113](https://github.com/user-attachments/assets/ebc9e98b-3716-46ef-86a6-a3afb0c1c680)
![Screenshot 2025-04-07 123200](https://github.com/user-attachments/assets/a4a75d76-46c0-4d21-92b4-5a9ab2927b58)

---

## 🎮 Gameplay

You play as a monkey in a rocket-powered space pod, maneuvering through a field of asteroids and collecting fruits scattered across the cosmos. The goal? Collect **30 fruits** to win. But beware—colliding with asteroids will reduce your health!

**Dash** to escape danger, **drift** through tight spaces, and master the controls to claim the title of Space Monkey!

---

## 🕹️ Controls

| Key     | Action       |
|---------|--------------|
| `W`     | Move Up      |
| `A`     | Move Left    |
| `S`     | Move Down    |
| `D`     | Move Right   |
| `SPACE` | Dash Boost   |
| `M`     | Return to Menu |

---

## 🍌 Features

- Pixel art graphics with retro charm  
- Smooth WASD-based movement  
- Dashing mechanic for quick escapes  
- Fruit collection system (grapes & bananas!)  
- Health bar & dynamic UI  
- Intuitive main menu with "Start" and "Exit" options  

---

## 🚀 Getting Started

### ✅ Requirements

- Java 8 or higher
- A Java IDE (like IntelliJ IDEA, Eclipse) or CLI to run `.java` files

### 💻 Installing Java

#### Windows

1. Download the **JDK 8+ (LTS recommended: JDK 17, 21, or 22)** from [Adoptium](https://adoptium.net/) or [Oracle](https://www.oracle.com/java/technologies/downloads/).
2. Run the installer and follow the prompts.
3. Verify the installation:
   ```cmd
   java -version
   ```
   If `java` is not recognized, add Java to your `PATH`:
   - Search for "Environment Variables" in Windows Start.
   - Under **System Variables**, find `Path`, click **Edit**, then **New**, and add the `bin` folder path (e.g. `C:\Program Files\Eclipse Adoptium\jdk-17.0.xx-hotspot\bin`).
   - Click **OK** and restart your terminal.

#### Linux (Debian/Ubuntu)

```bash
sudo apt update
sudo apt install openjdk-17-jdk  # or openjdk-21-jdk, openjdk-8-jdk, etc.
java -version
```

#### Linux (Fedora/RHEL)

```bash
sudo dnf install java-17-openjdk-devel  # or java-21-openjdk-devel
java -version
```

#### Linux (Arch)

```bash
sudo pacman -S jdk17-openjdk  # or jdk21-openjdk
java -version
```

---

### 🔧 How to Run

#### From the Command Line (no IDE needed)

1. Clone the repository:
   ```bash
   git clone https://github.com/ImBlixPR/SpaceMonkey-java.git
   cd SpaceMonkey-java
   ```

2. Run the game with Gradle wrapper:

   **Linux / macOS:**
   ```bash
   ./gradlew lwjgl3:run
   ```

   **Windows (Command Prompt):**
   ```cmd
   gradlew.bat lwjgl3:run
   ```

   **Windows (PowerShell):**
   ```powershell
   .\gradlew.bat lwjgl3:run
   ```

   The first run will download dependencies automatically — this may take a minute.

#### From an IDE

- **IntelliJ IDEA:** Open the project folder, wait for Gradle sync, then run the `lwjgl3:run` Gradle task or the `Lwjgl3Launcher` class (`com.spacemonkey.game.lwjgl3.Lwjgl3Launcher`).
- **Eclipse:** Install the Buildship plugin, import the Gradle project, then run `lwjgl3:run` from the Gradle Tasks view.
