# CS 300: Data Structures and Algorithms: Analysis and Design

This directory contains coursework and project artifacts from CS 300: Data Structures and Algorithms: Analysis and Design at Southern New Hampshire University. The course focused on data structures, searching and sorting algorithms, and runtime and memory analysis.

Throughout the course, I worked with vectors, linked lists, hash tables, and binary search trees to store and manage bid records loaded from CSV files. For the two projects, I applied several of these same concepts to an academic advising program for **ABCU**.

## Portfolio Artifacts

- [Project One: Runtime and Memory Analysis](Module%2006/CS_300_11754_6-2_Blake_Merry.docx)
- [Project Two: ABCU Advising Program](Module%2007/ProjectTwo.cpp)

For Project One, I developed pseudocode for the advising program using a vector, a hash table, and a binary search tree. I also compared the runtime and memory requirements of each data structure to determine which one I would use for Project Two.

For Project Two, I implemented the advising program in C++ using a vector to store the courses loaded from the [CSV file provided by ABCU](Module%2007/CS%20300%20ABCU_Advising_Program_Input.csv). I used merge sort to arrange the courses alphanumerically by course number and a linear search to locate individual courses.

## Reflection

### The ABCU Advising Requirements

The purpose of both projects was to develop a program that would allow academic advisors at ABCU to print a list of the courses offered in the Computer Science program or look up an individual course and its prerequisites. Each record in the CSV file contains a course number and title, followed by the course numbers of any prerequisites. Since the file only identifies prerequisites by course number, I also needed to locate each of those courses to display their titles.

### Choosing a Data Structure

I approached Project One by working through the steps required to load the course data, create and store each course object, and validate its prerequisites. Assuming a bounded number of prerequisites per course, all three implementations had a worst-case runtime of O(n²) for these operations. However, the advantages of each data structure were a little more apparent when considering how the advisors would use the program.

A hash table would generally allow for faster individual course lookups, while an inorder traversal of a binary search tree would allow me to print the courses in alphanumeric order without having to sort them separately. Given the relatively small number of courses provided by ABCU, I felt that a vector was sufficient for both operations and required less memory overhead.

### Working With the Input File

One of the issues I ran into with Project Two involved the way the CSV file was formatted. In my pseudocode, I treated an empty prerequisite field as an error. However, the CSV file provided by ABCU contained trailing commas for courses with fewer than two prerequisites. I addressed this by allowing empty fields at the end of each record while still checking for gaps between prerequisites.

I also had to account for the order in which the courses were listed. For example, CSCI300 requires CSCI200, but CSCI200 is the last course in the file. Checking for CSCI200 as I read the record for CSCI300 would have produced an error. I handled this by loading all of the courses into a temporary vector before validating their prerequisites. This also allowed me to retain the previously loaded courses if there was an issue with the new file.

### My Approach to Software Design

One thing I found particularly useful about the runtime analysis was seeing how much searching was involved in loading the courses. Appending a course to the vector is relatively inexpensive, but validating each prerequisite can require searching the entire vector. Working through the pseudocode helped me better understand how often the program itself would need to perform that same operation and how that would affect my choice of a data structure as the number of courses increased.

### Writing Maintainable Programs

Working through the pseudocode for each data structure also helped me determine which parts of the program I could reuse. For example, I used the `FindCourse` function to check for duplicate course numbers, validate prerequisites, and look up courses requested by an advisor. Keeping the search logic in a separate function made it easier to follow what each of the calling functions was doing. If I wanted to change the way the program compares course numbers, I would only have to make that change in one place.
