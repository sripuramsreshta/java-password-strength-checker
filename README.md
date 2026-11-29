# Java Password Strength Checker

A simple Java program that checks password strength based on a few basic security requirements.

## The Problem

Weak passwords can put personal accounts at risk. I wanted to make something that helps people understand whether their passwords meet basic security requirements.

## Project Goal

The goal of this project was to create a simple password strength checker using Java that runs locally in the terminal.

## How It Works

The user enters a password, and the program checks three requirements:

- Is the password at least 8 characters long?
- Does the password contain at least one number?
- Does the password contain at least one special character?

Each requirement that is met adds one point to the password strength score.

| Score | Strength |
| --- | --- |
| 0-1 | Weak |
| 2 | Medium |
| 3 | Strong |

The program also provides suggestions based on which requirements were not met.

These ratings are based on the program's basic rules and do not guarantee that a password is secure.

### System Diagram

The flowchart below shows how the original MVP checks each requirement and calculates password strength.

![System Diagram](System%20Diagram.drawio.png)

The original editable diagram is included as `System-Diagram.drawio`.

The final version also displays improvement suggestions after calculating the password strength rating.

## MVP Features

- [x] Allow users to enter a password.
- [x] Check password length.
- [x] Check for numbers.
- [x] Check for special characters.
- [x] Calculate and display a password strength rating.

## Eisenhower Matrix

I used an Eisenhower Matrix to decide which features should be included in the first version of the project and which ones could be added later.

- **Do:** Password length check, number and special character checks, and strength rating.
- **Schedule:** Detailed suggestions, graphical interface, and password generator.
- **Delegate:** Built-in Java String methods, Scanner, and character checks.
- **Delete:** User accounts, password history databases, and animated backgrounds.

The complete matrix is available in `Eisenhower-Matrix.pdf`.

## Tech Stack

- **Language:** Java
- **User Input:** Scanner
- **String Processing:** Built-in Java String methods
- **Character Checking:** Built-in Java character methods
- **Development Environment:** Visual Studio Code
- **Version Control:** Git and GitHub
- **Data Storage:** No database needed
- **External APIs:** None
- **External Libraries:** None

## Development Process

I built the project in smaller steps and used Git commits to track my progress.

1. Set up the GitHub repository and project files.
2. Create the Java program and set up user input.
3. Add a password length check.
4. Add a number check using a separate feature branch.
5. Merge the feature branch into the main branch.
6. Add a special character check.
7. Implement the password strength scoring system.
8. Test the completed program and update the documentation.
9. Implement password improvement suggestions on a separate feature branch.
10. Test the suggestions feature and merge it into the main branch.
11. Add code comments and improve readability.
12. Improve explanatory comments and add basic input error handling.

## Setup

### Requirements

- Java Development Kit (JDK 17 or newer)
- Git
- A terminal or command prompt

Java can be downloaded from https://adoptium.net/ and Git can be downloaded from https://git-scm.com/.

Check that Java and Git are installed:

```bash
java -version
javac -version
git --version
```

Clone the repository:

```bash
git clone https://github.com/sripuramsreshta/java-password-strength-checker.git
cd java-password-strength-checker
```

Compile the program:

```bash
javac PasswordStrengthChecker.java
```

Run the program:

```bash
java PasswordStrengthChecker
```

No external libraries or databases are required.

## Usage

1. Run the Java program.
2. Enter a sample password when prompted.
3. View which requirements were met.
4. View the final password strength rating.
5. Review the suggestions for improving the password.

### Example Input and Output

```text
Welcome to the Password Strength Checker!
Enter a password:
hello123
Length requirement met.
Number requirement met.
Special character requirement not met.
Password strength: Medium

Suggestions:
- Add at least one special character.
```

## Testing

I tested the program with different passwords to make sure the requirements and strength ratings worked correctly.

| Test Input | Expected Result | Actual Result | Status |
| --- | --- | --- | --- |
| hello | Weak | Weak | Pass |
| hello123 | Medium | Medium | Pass |
| hello123! | Strong | Strong | Pass |
| abcdefgh | Weak | Weak | Pass |
| abc1! | Medium | Medium | Pass |
| Empty input | Weak | Weak | Pass |

All six test cases produced the expected results during MVP testing.

The password improvement suggestions feature was also tested to make sure the program provides suggestions based on missing requirements.

The program includes basic error handling for situations where no input is available.

## Schedule Feature

After completing the MVP, I added detailed password improvement suggestions. Instead of only displaying a strength rating, the program now tells users which requirements their password is missing and how they can improve it.

This feature was developed on a separate feature branch, tested, and merged into the main branch through a pull request.

## Roadmap

### Completed MVP Tasks

- [x] Set up the GitHub repository.
- [x] Create project planning documents.
- [x] Implement password input.
- [x] Check password length.
- [x] Check for numbers.
- [x] Check for special characters.
- [x] Calculate and display password strength.
- [x] Test the MVP.
- [x] Write setup and usage instructions.
- [x] Add explanatory code comments.
- [x] Add basic input error handling.

### Schedule Features

- [x] Give detailed suggestions for improving passwords.
- [ ] Add a graphical user interface.
- [ ] Create a random password generator.

## Project Status

The initial MVP is complete, and all MVP features have been implemented. The program passed all six original manual test cases. The additional password improvement suggestions feature has also been implemented, tested, and merged into the main branch.

## Demo

[Watch the Project Demo](https://youtu.be/wd9HQSGAYFU)

## Author

Sreshta Sripuram

GitHub: https://github.com/sripuramsreshta