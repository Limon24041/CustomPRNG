# Custom PRNG Algorithm

This project implements a Custom Pseudo-Random Number Generator (PRNG) using Java. 
It can generate random numbers of types: int, float, and double.

## Algorithm / Mathematical Details

- Uses a Linear Congruential Generator (LCG) approach.
- Seed update formula: seed = (seed * A + B) mod M
- Bitwise XOR shift is applied to improve randomness.
- The mathematical hint function f(|x|, |n|) is implemented to influence the generated numbers.

## Usage / Run Instructions

1. Compile the Java files:

2. Run the program:

3. The output will appear on the console.

## Sample Output

Random Int                : 784487680  
Random Int (0–50)         : 6  
Random Int (10–99)        : 85  
Random Double             : 0.706382  
Random Double (0.0–1.0)   : 0.5772435  
Random Float              : 0.62174
