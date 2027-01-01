# AI Chatbot (CollegeBot) - Java

An AI chatbot with a Swing GUI that answers frequently asked questions using basic NLP and rule-based logic. The demo bot answers college FAQs.
Built as  (Artificial Intelligence Chatbot) of my CodeAlpha Java Programming Internship.

## Features

- Answers FAQs on courses, fees, admission, exams, results, library, timings, hostel, scholarships, placement, contact details, syllabus, holidays and canteen
- Understands several keywords for each topic (for example "fee", "cost" and "price")
- Answers several questions in one message
- Handles greetings, small talk and goodbye
- Replies politely when a question is outside college topics
- Colour-coded chat window with a Clear Chat button

## NLP Techniques Used

1. **Normalization:** converts text to lowercase and removes punctuation
2. **Tokenization:** splits the message into separate words
3. **Stemming:** reduces plural words to their base form (for example "fees" becomes "fee")
4. **Keyword matching:** matches the words against each FAQ topic and collects the answers

## How the Bot Is Trained

The bot uses rule-based logic. Each FAQ topic has a list of keywords and an answer, so adding new knowledge only needs one new line in the FAQ list.

## Concepts Used

- Java Swing (`JFrame`, `JTextPane`, `JTextField`, `JButton`)
- Event handling with `ActionListener`
- Arrays, `ArrayList` and `StringBuilder`
- String processing with regular expressions

## How to Run

1. Install the JDK.
2. Download `Chatbot.java`.
3. Open a terminal in that folder and run:

```
javac Chatbot.java
java Chatbot
```

## Example Questions

- What are the fees?
- Tell me about the library
- How can I apply for admission?
- Is there a hostel?


## Author

Adeela Bandey
BCA Student
