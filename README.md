📌 Selenium Keyboard & File Upload Automation (Java)
📖 Project Overview

This project showcases how to automate keyboard actions and file upload operations using Selenium WebDriver with Java. It includes examples of both browser-level interactions (like sending text) and OS-level interactions (like using the Robot class for file uploads).

🛠 Technologies Used

Java
Selenium WebDriver
ChromeDriver
Robot Class (Java AWT)
Eclipse IDE
Windows OS
✨ Features Implemented
Sending text to input fields
Performing keyboard actions (e.g., ENTER, TAB, CTRL+V)
Uploading files using:
sendKeys() method (best practice for file upload)

Robot class (for handling OS-level file explorer dialogs)

Handling keyboard events character by character

🌐 Test Websites

Key Presses Example

File Upload Example

🚀 How to Run the Project

Install Java (JDK 8 or higher)

Set up Eclipse IDE

Add Selenium WebDriver libraries to your project

Download the compatible ChromeDriver and set it in your system path

Clone this repository to your local machine

Run the Java classes from Eclipse to see the automation in action

📂 File Upload – Best Practice
WebDriver driver = new ChromeDriver();
driver.get("https://the-internet.herokuapp.com/upload");

// Upload file using sendKeys (recommended)
WebElement uploadElement = driver.findElement(By.id("file-upload"));
uploadElement.sendKeys("C:\\Users\\Sai Murali\\OneDrive\\Desktop\\resume.pdf");

WebElement submitButton = driver.findElement(By.id("file-submit"));
submitButton.click();

🖥 File Upload Using Robot Class

When the file upload dialog is not accessible via sendKeys(), use the Robot class:

Robot robot = new Robot();

// Copy the file path to clipboard
StringSelection filePath = new StringSelection("C:\\Users\\Sai Murali\\OneDrive\\Desktop\\resume.pdf");
Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath, null);

// Paste the file path and press ENTER
robot.keyPress(KeyEvent.VK_CONTROL);
robot.keyPress(KeyEvent.VK_V);
robot.keyRelease(KeyEvent.VK_V);
robot.keyRelease(KeyEvent.VK_CONTROL);
robot.keyPress(KeyEvent.VK_ENTER);
robot.keyRelease(KeyEvent.VK_ENTER);

🧠 Key Learnings

sendKeys() is preferred for file uploads because it’s faster and more reliable.

Robot class is useful when dealing with OS-level dialogs, but it’s system-dependent and less stable.

String.valueOf() is essential to convert char to String when using sendKeys().

❓ Interview Questions Covered

What’s the difference between Actions and Robot?

Why is the Robot class generally not recommended for Selenium automation?

How does Selenium handle file uploads?

How can you send characters one by one to a text field in Selenium?

👤 Author

Anantharapu Sai Murali
