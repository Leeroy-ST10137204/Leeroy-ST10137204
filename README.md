# Java Sentiment Analysis System

This is a simple Java-based sentiment analysis system that can analyze customer reviews from a text file and determine whether the sentiment is positive, negative, or neutral.

## Website

A simple website with documentation is available [here](./docs/index.html).

## Features

- Analyzes text to determine sentiment (Positive, Negative, Neutral).
- Provides a confidence score for each analysis.
- Reads reviews from a text file for batch processing.
- Built with Java and Maven for easy setup and execution.
- Uses the robust and well-established Stanford CoreNLP library.

## How to Use

To use the sentiment analysis system, you will need to have Java and Maven installed on your system.

### Prerequisites

- Java 8 or higher
- Apache Maven

### Running the Application

1. Clone the repository or download the source code.
2. Create a file named `reviews.txt` in the root of the project, with each line containing a review you want to analyze.
3. Open a terminal or command prompt in the root of the project and run the following command to build the project and run the tests:
   ```bash
   mvn clean install
   ```
4. To run the application, use the following command:
   ```bash
   mvn exec:java -Dexec.mainClass="com.example.sentiment.Main"
   ```
The application will then process the `reviews.txt` file and print the sentiment analysis for each review to the console.
