# Tetris Java Game

A Java Swing Tetris project with customizable controls, multiple game modes, and a simple local leaderboard.

## Features

- **Single-player Endless mode** with adjustable speed
- **Single-player Time mode** with increasing difficulty and score multiplier
- **Hold** and **next piece preview**
- **Ghost piece** toggle
- **Custom keybind settings** with duplicate-key warning
- **Game mode settings** for speed and gameplay options
- **Local leaderboard** for Endless and Time modes
- **Rules screen** and styled UI

## Default Controls

- `A` / `D` — Move left / right
- `S` — Soft drop
- `W` — Rotate right
- `Space` — Hard drop
- `C` — Hold / swap piece
- `P` — Pause

## Tech Stack

- Java
- Java Swing (`JFrame`, `JPanel`, `Timer`)
- Object-oriented design with separate UI, logic, model, and utility classes

## Run the Project

1. Open the project in your Java IDE or VS Code.
2. Make sure the `resources` folder is included in the classpath.
3. Add the background music file to:
   - `resources/sfx/bgm.mp3` or `resources/sfx/bgm.wav`
4. Run `tetris.Main`.

## Project Goal

This project was built as a GUI-based OOP game project, focusing on clean structure, extendability, and user-configurable gameplay.
