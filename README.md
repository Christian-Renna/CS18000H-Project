# Ecosystem Grid
CS 18000H Honors Project

## Overview
This is a predator prey simulation on a 2D grid in Java. Grass grows back based on how much grass is around it, and the animals move, eat, breed, age and die based on rules you can change in the config.

- Grasshoppers eat grass
- Chickens eat grass and grasshoppers
- Cows eat grass
- Coyotes eat chickens and cows

It keeps track of the population counts the whole time and you can see them on a graph.

## How to run
Open src/App.java in VS Code and click Run.

Or run this in PowerShell from the project folder:
```
javac -d bin -cp "src;lib/*" src/App.java
java -cp "bin;lib/*" App
```
Then it asks you 2 things:
1. Type 1 for a new world or 2 to load a CSV file
2. Type 1 for the terminal or 2 for the GUI

## Symbols
- h = Grasshopper
- K = Chicken
- W = Cow
- Y = Coyote
- e = Empty
- { } = Grass
- [ ] = Dirt

So {K} is a chicken standing on grass.

## GUI controls
- Play: runs the simulation by itself
- Pause: pauses it
- Step: goes forward one tick
- Save CSV: saves the current grid to world.csv
- Graph: shows the population counts over time

To change the world, pick an animal and grass or dirt at the bottom of the window, then click a square.

## Project layers

### Core (done)
- Working simulation
- Animal inheritance, each species has its own behavior
- Prints the grid in the terminal
- Tracks populations
- Same seed gives the same run
- JUnit tests for the simulation logic

### Silver (partly done)
- Saves the grid to a CSV file
- Loads a world from a CSV file

Loading a CSV starts a new simulation at tick 0 with the saved grid. It doesn't save animal age, energy or anything like that, so you can't resume the exact same run.

### Gold (partly done)
- Java Swing GUI
- Play, pause and step
- Click squares to edit the grid
- Population graph with JFreeChart

I decided to leave multithreading out because it added a lot of complexity and wasn't worth it for a simulation this small.

## Config
All the numbers you can change are in Config.java, like population sizes, energy costs, lifespans, breeding chance and grass regrowth rate. Breeding costs both parents 10 energy.

## Tests and libraries
The JUnit tests are in tests/tests.java.

- Java Swing for the GUI
- JFreeChart for the graph
- JUnit for testing

The outside libraries are in the lib folder.
