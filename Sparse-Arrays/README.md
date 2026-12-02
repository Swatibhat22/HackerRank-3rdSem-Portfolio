# Sparse Arrays

## Problem Description

Given a collection of strings and a set of queries, determine how many times each query string occurs in the original collection.

## Topic

Hash Maps and Strings

## Programming Language

Java

## Approach

1. Read the original collection of strings.
2. Create a HashMap to store the frequency of each string.
3. Traverse the original strings and update their frequencies.
4. Read the query strings.
5. Search each query in the HashMap.
6. Return the frequency if the string exists; otherwise, return zero.
7. Display the results.

## Key Concepts

- HashMap
- Frequency mapping
- String matching
- Efficient searching
- getOrDefault()

## Time Complexity

O(N + Q) average

## Space Complexity

O(N + Q)

## HackerRank Link

https://www.hackerrank.com/challenges/sparse-arrays/problem

## Submission Status

Accepted
