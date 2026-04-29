
# How to Run 
## Prerequisites

Make sure the following are installed on your system:

Java 11 or above
Maven
IntelliJ IDEA / Eclipse / VS Code
LambdaTest Account
## Setup
1. Clone the Repository
git clone <repository-url>
2. Open the Project

Open the project in your preferred IDE.

3. Update LambdaTest Credentials

Open:

src/test/java/com/devansh/BaseTest.java

Replace:

https://YOUR_USERNAME:YOUR_ACCESS_KEY@hub.lambdatest.com/wd/hub

with your LambdaTest credentials:

https://username:accesskey@hub.lambdatest.com/wd/hub
Install Dependencies

Run:

mvn clean install
Run the Tests

Execute the following command from the project root directory:

mvn test

This will:

Run Task1 and Task2
Execute both tests in parallel
Start two LambdaTest sessions simultaneously
Parallel Execution Configuration

Parallel execution is configured in:

testng.xml

Current configuration:
       parallel="classes"
       thread-count="2"
