# Personal Library Manager
## Information
Name: Julius Caesar B. Gonzales 
Section: G8
## Description
Java swing application, desktop app that lets a user add, view,
search, edit, borrow/return, and remove books from their collection.

## Features
- **Add/Edit Items:** Add Books with author name, genre and edit existing books.
- **Manage Items:** Delete books, borrow books with borrower's name, and return books feature.
- **Search & Sort:** Filters the library by title, author, year, or genre. Click on table headers to sort.
- **Save/Load:** Export and import the library into a CSV file.
- **Polymorphism:** Double-click any row to view detailed item information.

## UML Diagram
![UML Diagram](docs/uml.png)

## Screenshot
![Application Screenshot](docs/screenshot.png)

## Reflection
While building this project, I came across several challenges, but the most difficult one by far was the GUI. 
We weren't allowed to use .form files and instead had to write everything by hand. 
This took a while because I had to create a presentable layout. 
Implementing features such as the sortable JTable taught me how to properly separate data into different tabs. 
Another challenge i faced when building this was when I was implementing the CSV file save/load functions and edit function. 
I also learned the importance of error handling using try-catch blocks and JOptionPane to prevent the program from crashing because of invalid user input. 
And lastly, using Scanner to read lines and then convert them into string fragments where they were then sorted into either book or magazine objects.

What I have learned while building this project are the core principles of OOP. 
Firstly, Abstraction by using an abstract class for the LibraryItem class, which makes every class share the common properties of all library media while also allowing more detailed information to be defined with the use of the getDetails() method.  
Second was the Inheritance principle; this allowed the sub-classes of Book and Magazine to extend the base class of LibraryItem. 
Third was the principle of Encapsulation, wherein by making all fields private, I could make sure that all of them could have strict data validation inside the setters so that invalid inputs would not break the program. 
And lastly is Polymorphism, when a “double-click event” happens, it calls getDetails() allowing the program to display the correct information based on an object’s type.