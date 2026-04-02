SIT305 Task 3.1C Quiz App

Overview

This project is a simple quiz application made in Android Studio using Java. The app allows the user to enter their name, start the quiz, answer multiple choice questions, and view their final score at the end.

The app includes three screens:
1. Main screen
2. Quiz screen
3. Result screen

Features

The app includes the following features:

1. A start screen where the user enters their name
2. A quiz screen with multiple choice questions using RadioButtons
3. A submit button to check the selected answer
4. A next button to move to the next question
5. Correct answers are shown in green
6. Wrong selected answers are shown in red
7. A progress bar to show quiz progress
8. A result screen showing the user's name and final score
9. A new quiz button to restart the quiz
10. A finish button to close the app

Screens

MainActivity
This is the first screen of the app.  
The user enters their name and presses the start button to begin the quiz.

QuizActivity
This screen shows the quiz questions and answer options.  
The user selects one answer, submits it, and then moves to the next question.  
The app keeps track of the score and updates the progress bar.

ResultActivity
This screen displays the final score at the end of the quiz.  
The user can either start a new quiz or finish the app.

How the app works

1. The user enters their name on the main screen
2. The app moves to the quiz screen
3. Each question is displayed one at a time
4. The user selects an answer and presses submit
5. The answer is highlighted:
   Correct answer in green  
   Wrong selected answer in red
6. The user presses next to continue
7. After the last question, the app moves to the result screen
8. The final score is displayed with the user's name

Tools and technologies used

Java  
Android Studio  
XML  
Intent  
RadioGroup and RadioButton  
ProgressBar

Project structure

`MainActivity.java`  
Handles the first screen and sends the username to the quiz screen.

`QuizActivity.java`  
Handles quiz questions, answer checking, score counting, and progress bar updates.

`ResultActivity.java`  
Shows the user's final result and gives options to restart or finish.

`activity_main.xml`  
Layout for the main screen.

`activity_quiz.xml`  
Layout for the quiz screen.

`activity_result.xml`  
Layout for the result screen.

Learning outcomes

This project helped me practice:

1. Creating multiple activities in Android Studio
2. Using intents to move between activities
3. Passing data between activities
4. Using buttons, text views, edit texts, radio groups, and progress bars
5. Writing simple Java logic for quiz answers and score tracking
6. Designing app layouts with XML

Author

William Hamilton

Notes

This app was created as part of SIT305.  
It is a basic quiz app designed to demonstrate activity navigation, user input, and simple quiz logic in Android development.
