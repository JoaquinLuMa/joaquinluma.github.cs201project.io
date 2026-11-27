# joaquinluma.github.cs201project.io
This Java project is made for submission for the CS 201 Spring Project. It is a Book application system that is made to resemble something similar to a library catalogue system. The system allow for the addition of printed and audio books, displaying all, the last 6, and last 3 of each type of book information, searching for books, soring the library, displaying library statistics and saving and loading book library files.

The design of the program and command-line interface was made with simplicity and clarity in mind to be as explicit and understandable as possible. Each java file has moments where inheritance, encapsulation, polymorphism and abstraction in mind. The code includes several different imported libraries that overlap and support one another that were written with the intent of still able to be understood at a beginner to intermediate level.

After running the bookTester.java file, the main menu will pop up with 12 options:
1. "Add a Printed Book", Input a title, author, genre and number of pages to create and add a printed book to the library.
2. "Add an Audio Book", Input a title, author, genre and duration time in minutes to create and add a audio book to the library.
3. "Display All Books", Will display all of the books in the library, and their information.
4. "Display Last 6 Books", Will display the last 6 books in the library, and their information.
5. "Display Last 3 Printed Books", Will display the last 3 printed books in the library, and their information.
6. "Display Last 3 Audio Books", Will display the last 3 audio books in the library, and their information.
7. "Search Books", Will search and display all of the possible books depending on the selected input of the sub-menu in inputted order.
8. "Display Statistics", Will display statistics such as average printed/audio book costs, average page numbers and audio duration, total number of books and the number of books per genre.
9. "Sort Books", Will sort and display all of the books depending on the selected input of the sub-menu in ascending order.
10. "Save Library", Will save the current library into a file called "books.txt".
11. "Load Library", Will load in books from a given file "books.txt" into the application to allow for modification and analyzation.
12. "Exit", Will exit the program.
Inputting any other value will not be valid.
