# DupCheck – Duplicate Internship Application Detection

A Java-based duplicate detection system using a **Bloom Filter** to identify potentially duplicate internship applications efficiently.

## Project Overview

DupCheck is designed to identify duplicate internship applications based on an applicant's email address and internship ID.

For example:
- `divya@gmail.com + AMAZON101` – First application.
- `divya@gmail.com + AMAZON101` – Duplicate application.
- `divya@gmail.com + GOOGLE101` – Different application.

The project compares two approaches: Bloom Filter and HashSet.

## Algorithms Used

### 1. Bloom Filter – Optimized Approach

A Bloom Filter is a probabilistic data structure used to check whether an element might exist in a set.

- Uses a bit array and multiple hash calculations.
- Requires less memory than storing all application strings in a conventional set.
- Can produce false positives.
- Does not produce false negatives when insertion and lookup use consistent hashing and the filter is not cleared or modified incorrectly.

### 2. HashSet – Baseline Approach

HashSet is used as the baseline for comparison.

- Stores application keys.
- Provides exact membership checking.
- Does not produce false positives.
- Requires memory to store the elements and associated data structures.

## How It Works

1. Combine the applicant's email and internship ID to create a unique application key.
2. Insert the key into the Bloom Filter and HashSet.
3. Check whether an application has already been submitted.
4. Compare the results from both algorithms.
5. Measure performance and false positive rate.

A positive Bloom Filter result means an application is *possibly present*. It should be verified using the actual application database before confirming a duplicate.

## Technology Stack

- **Programming Language:** Java
- **Data Structures:** BitSet, HashSet
- **Development Environment:** Visual Studio Code
- **Version Control:** Git and GitHub

## Benchmark Results

The algorithms were tested using 10,000 inserted applications and 10,000 absent application keys per trial, with 5 trials.

### Average Performance

| Metric | HashSet | Bloom Filter |
|---|---:|---:|
| Average insertion time | 14.05442 ms | 11.04234 ms |
| Average search time | 7.29538 ms | 9.448 ms |

### False Positive Analysis

| Metric | Result |
|---|---:|
| Bloom Filter size | 95,860 bits |
| Number of hash iterations | 7 |
| Total absent application tests | 50,000 |
| False positives | 1,200 |
| Observed false positive rate | 2.4% |

**Note:** The same 10,000 absent keys were tested in each of the five trials. The reported timings are initial experimental measurements and may vary across executions and machines.

The Bloom Filter's bit array requires approximately 11.7 KiB. HashSet memory has not yet been measured, so a complete memory comparison is pending.

## Time and Space Complexity

| Operation | Bloom Filter | HashSet |
|---|---|---|
| Insertion | O(k) | O(1) average |
| Search | O(k) | O(1) average |
| Space | O(m) bits | O(n) elements |

Where:
- `k` = Number of hash iterations.
- `m` = Number of bits in the Bloom Filter.
- `n` = Number of stored applications.

## Limitations

- Bloom Filter may report false positives.
- A positive Bloom Filter result requires verification against the actual data store.
- Standard Bloom Filters do not support safe deletion of individual elements.
- Performance depends on bit-array size, hash distribution, and number of inserted elements.

## How to Run

### Prerequisites
- Java Development Kit (JDK)
- Visual Studio Code or another Java-compatible editor

### Execution

Open the terminal in the project directory and run:

```bash
cd src
javac *.java
java Main
```

## Team

**ByteForce**

## Future Improvements

- Improve and validate hash distribution.
- Complete memory and throughput benchmarking.
- Develop API endpoints for duplicate application detection.
- Build a user interface for testing applications.
- Integrate persistent application storage.