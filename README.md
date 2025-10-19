# Overview

As a software engineer, I'm focused on building practical applications that solve real-world problems while mastering fundamental programming concepts. Personal finance management is a universal challenge, and I wanted to create a tool that helps individuals gain control over their spending habits through data-driven insights.

This Expense Tracker is a console-based Java application that allows users to record daily expenses, categorize them, and analyze spending patterns over time. The application provides monthly reports, identifies top spending categories, and offers personalized recommendations based on user behavior. All data is persisted to a CSV file, ensuring information is retained between sessions.

I wrote this software to deepen my understanding of object-oriented programming in Java, particularly focusing on class design, interfaces, file I/O operations, and the Java Collections Framework. Building a complete application from scratch helped me understand how different components work together to create a functional system that provides real value to users.


# Development Environment

I developed this application using Visual Studio Code with the Extension Pack for Java, which provided intelligent code completion, debugging tools, and integrated terminal access. The JDK 17 (Java Development Kit) was used for compilation and execution.

The programming language used is Java 17. The application leverages several components of the Java Standard Library:
- **java.util** package for ArrayList, HashMap, and Scanner classes
- **java.io** package for file operations (FileReader, FileWriter, BufferedReader, PrintWriter)
- **java.time** package for date handling with LocalDate

No external libraries or frameworks were used, keeping the application lightweight and demonstrating core Java capabilities.

# Useful Websites

- [Oracle Java Documentation](https://docs.oracle.com/en/java/javase/17/docs/api/) - Comprehensive API reference for Java classes and methods
- [W3Schools Java Tutorial](https://www.w3schools.com/java/) - Clear examples and explanations of Java syntax and concepts
- [GeeksforGeeks Java Programming](https://www.geeksforgeeks.org/java/) - Detailed articles on Java Collections Framework and OOP concepts
- [Stack Overflow](https://stackoverflow.com/questions/tagged/java) - Community solutions for specific Java programming challenges
- [Java Point](https://www.javatpoint.com/java-tutorial) - Tutorials on file handling and exception management in Java

# Future Work

- Add data visualization with charts showing spending trends over time using JavaFX or Swing
- Implement budget setting features where users can set monthly limits per category and receive alerts
- Add expense editing capability to modify existing entries instead of only delete and re-add
- Create export functionality to generate PDF reports of monthly spending
- Implement recurring expense tracking for subscriptions and regular bills
- Add multi-user support with login authentication and separate data files
- Integrate currency conversion for international expense tracking
- Add search and filter functionality to find specific expenses by keywords or date ranges
- Implement data backup and restore features for data security
- Create a mobile companion app or web interface for easier expense entry on the go