# Sorting and Searching Algorithm Analysis

## Project Overview

In this project, I implemented three algorithms:

- Bubble Sort
- Quick Sort
- Binary Search

The goal of this project was to compare their performance and analyze how fast they work on different input sizes.

I tested the algorithms using:

- Small array (10 elements)
- Medium array (100 elements)
- Large array (1000 elements)

I also used:

- Random arrays
- Sorted arrays

Execution time was measured using System.nanoTime().

---

## Algorithm Description

### Bubble Sort

Bubble Sort compares adjacent elements and swaps them if they are in the wrong order.  
It repeats until the entire array is sorted.

Time Complexity: O(n²)

This algorithm is simple but inefficient for large arrays.

---

### Quick Sort

Quick Sort selects a pivot element and divides the array into smaller and larger parts.  
Then it recursively sorts those parts.

Time Complexity: O(n log n)**

Quick Sort is significantly faster than Bubble Sort.

---

### Binary Search

Binary Search works only with sorted arrays.  
It checks the middle element and reduces the search range step by step.

Time Complexity: O(log n)**

Binary Search is very efficient and fast.

---

## Experimental Results

### Random Array

| Size | Bubble Sort | Quick Sort | Binary Search |
|------|------------|-----------|--------------|
| 10   | 9600 ns    | 7900 ns   | 2400 ns      |
| 100  | 229500 ns  | 33900 ns  | 1500 ns      |
| 1000 | 4789400 ns | 114300 ns | 3500 ns      |

---

### Sorted Array

| Size | Bubble Sort | Quick Sort | Binary Search |
|------|------------|-----------|--------------|
| 10   | 5300 ns    | 7500 ns   | 1800 ns      |
| 100  | 133200 ns  | 233300 ns | 1100 ns      |
| 1000 | 1032000 ns | 1566500 ns| 2200 ns      |

---

## Analysis

### Which sorting algorithm was faster?

Quick Sort was faster than Bubble Sort in all cases.  
Bubble Sort performs many comparisons, so it becomes slow for large arrays.  
Quick Sort handles large data much better.

---

### How does size affect performance?

As the array size increases, Bubble Sort becomes much slower.  
Quick Sort also becomes slower, but not as much.  
Binary Search remains very fast.

---

### How does sorted data affect performance?

Bubble Sort works faster on sorted arrays because fewer swaps are needed.  
Binary Search requires a sorted array to work correctly.

---

### Does it match Big-O?

Yes, the results match theoretical expectations.  
Bubble Sort is slower because it is O(n²).  
Quick Sort is faster because it is O(n log n).  
Binary Search is the fastest with O(log n).

---

### Why is Binary Search efficient?

Binary Search is efficient because it always checks the middle element and reduces the search range by half.

---

### Why does Binary Search need sorted array?

Binary Search needs a sorted array to determine whether to move left or right.  
Without sorting, it cannot work correctly.

---
## Screenshots

### Small Array Output
![Small](docs/screenshots/small.png)

### Medium Array Output
![Medium](docs/screenshots/medium.png)

### Large Array Output
![Large](docs/screenshots/large.png)