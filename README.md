# Rowdy-Budgeteers
Project Repo for Rowdy Budgeteers
## Description
Our project, Rowdy Budgeteers, is a JavaFX financial management application designed to help users organize their personal finances. Users can create accounts, log in, record transactions, create budgets, and generate reports to monitor their spending.
We organized our application using the Model-View-Controller architecture.
The model classes represent the information stored in our application. For example, the Person class stores user information, the Transaction class represents individual purchases, and the Budget class represents spending limits.
Our controller classes connect the JavaFX interface to the backend logic. We have separate controllers for logging in, displaying the dashboard, managing transactions, creating budgets, and generating reports.
One of our most important classes is DataManager. It manages our users, budgets, and transactions. We use Lists to store these objects while the application is running, and CSV files to preserve the information between sessions.
For our transaction functionality, users can add, update, and delete purchases. Each transaction includes an ID, purchase name, category, date, and cost. We also implemented input validation and exception handling to prevent invalid information from being entered.
Our budgeting functionality allows users to create spending limits for different categories. The application compares their actual spending against their budget limits and identifies whether they are on track, approaching their limit, or over budget.
Finally, our reporting functionality allows users to view their spending across different time periods and see how their expenses are distributed among categories.
Overall, our goal was to create an application that combines transaction management, budgeting, and financial reporting into one centralized system.

## Contributors
Jesse Briones,
Hayden Oesterle,
Jordan Long,
Riddah Junaid

## How to Run
For the assignment use the Login info provided from the example or Jesses mock profile. After you login, you will be able to see his dashboard and all of the pre stored information we have present. From there you can add, remove, or update purchases. Additionally, you can create new budgets that will then be tracked for a course of time. You can then view spending reports from the budgets created and the spending that goes into those budgets. Once you are done updating any spending information, you can log out and the info will be saved within the data file.
For example, imagine Jesse gets paid 1,200.00 from his job. He can login to the dashboard and record a 1,200.00 paycheck as income and then create a 300.00 food budget. From that budget, if he goes and gets groceries for 45.00 he can then log them within that budget for the given time period. He can then go to reports for the month and sees 1,200.00 for income, 45.00 for expenses, and 1,155.00 for savings

## Known Issues
Must be run in JDK25

Net savings cannot be calculated, and income is tracked with a constant bi-weekly input since the creation of the account so it is not accurate. 

CSV parsing may fail with commas in user input

Under Reports, the sort by amount spent does not work because it sorts as if it were a string.

- (All errors within the project have been from team lack of communication over the course of the semester and personal matters which resulted in a rushed assignment, professor was aware over the course of the semester) - 
