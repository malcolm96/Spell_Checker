# Java Spell Checker

This is a simple command-line spell checker written in Java. It checks the spelling of input words against a dictionary and suggests corrections based on edit distance and word frequency.

## Features

- Checks if input words are spelled correctly using a frequency dictionary (`unigram_freq.csv`).
- Suggests the most probable correction for misspelled words using Levenshtein distance (edit distance 1 and 2).
- Reports processing speed (words per second).

## Requirements

- Java 8 or higher
- A CSV file named `unigram_freq.csv` in the project directory, with the following format:
