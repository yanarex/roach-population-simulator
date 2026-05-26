# Roach Population Simulator

Two Java programs that simulate the weekly population growth of cockroaches inside a house — one tracking roaches alone, and one pitting roaches against a predator frog population.

## Programs

| File | Description |
|------|-------------|
| `RoachFun.java` | Simulates roach population growth until roaches fill the house |
| `RoachAndFrogFun.java` | Adds a competing frog population that eats roaches each week |

## How It Works

**RoachFun** takes a house volume, initial roach count, individual roach volume, and weekly growth rate. It simulates week-by-week until the total roach volume fills the house.

**RoachAndFrogFun** extends this with frogs: each week, frogs eat a fixed number of roaches, then both populations breed. The simulation ends when either the combined animal volume fills the house, or the frogs eat all the roaches.

## Requirements

- Java 8 or higher

## Compile & Run

```bash
# Compile
javac RoachFun.java
javac RoachAndFrogFun.java

# Run roach-only simulator
java RoachFun

# Run roach vs. frog simulator
java RoachAndFrogFun
```

## Example Input (RoachFun)

```
Enter total house volume (cubic feet): 1000
Enter initial number of roaches: 10
Enter the volume of each roach: 0.001
Now enter the rate at which the roaches populate: 0.5
```

## Example Input (RoachAndFrogFun)

```
Enter total house volume (cubic feet): 1000
Enter initial number of roaches: 50
Enter the volume of each roach: 0.001
Now enter the rate at which the roaches populate: 0.5
Enter initial number of Frogs: 5
Enter the volume of each Frog: 0.01
Now enter the rate at which the Frogs populate: 0.2
How many roaches can a single frog eat per week?: 3
```

## Author

Tony Arrington — CSE 1001, Fall 2022
