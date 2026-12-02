# Dynamic Array

## Problem Description

Given N empty sequences, perform queries to add elements to sequences and retrieve elements based on calculated indexes.

## Topic

Data Structures and Dynamic Arrays

## Programming Language

Java

## Approach

1. Create N empty dynamic sequences.
2. Read the given queries.
3. Calculate the sequence index using bitwise XOR.
4. For Type 1 queries, insert the given value into the selected sequence.
5. For Type 2 queries, retrieve the required element.
6. Update lastAnswer and display the result.

## Key Concepts

- Dynamic arrays
- ArrayList
- Nested sequences
- Bitwise XOR
- Query processing

## Time Complexity

O(N + Q) expected/amortized

## Space Complexity

O(N + Q)

## HackerRank Link

https://www.hackerrank.com/challenges/dynamic-array/problem

## Submission Status

Accepted
