# CS 320: Software Testing, Automation, and Quality Assurance

This directory contains coursework and project artifacts from CS 320: Software Testing, Automation, and Quality Assurance at Southern New Hampshire University. The course focused on developing automated unit tests, evaluating code coverage, and determining which testing techniques would be appropriate given a set of software requirements.

Throughout the course, I developed and tested three Java services for a mobile application that would allow users to manage contacts, tasks, and appointments. Since we weren't working with a database or user interface, I stored the information in memory and used JUnit to test each of the services independently.

## Portfolio Artifacts

- [Project One: Contact Service](Module%2006/ContactService/)
  - [Contact.java](Module%2006/ContactService/Contact.java)
  - [ContactService.java](Module%2006/ContactService/ContactService.java)
  - [ContactTest.java](Module%2006/ContactService/ContactTest.java)
  - [ContactServiceTest.java](Module%2006/ContactService/ContactServiceTest.java)
- [Project Two: Summary and Reflections Report](Module%2007/CS_320_11790_7-2_Blake_Merry.docx)

For Project One, I submitted all three services and their respective unit tests. The contact service included here allows a user to add and delete contacts and update a contact's first name, last name, phone number, and address.

For Project Two, I reviewed the tests I had written for each of the three milestones, discussed how my approach to testing had changed throughout the course, and considered what additional testing would be necessary for a completed application.

## Reflection

### Verifying Functionality and Security

I generally start by working through the software requirements and considering what I would expect the program to do when given both valid and invalid input. One thing I started paying more attention to as I worked through the milestones was what happened to the original data when an operation failed. For example, when I tried to update a task with an invalid name, I checked that the service threw an exception and that the task still had its original name.

All 36 of my JUnit tests passed, but when I reviewed my branch coverage for Project Two, I realized I hadn't tested what would happen if I tried to delete a contact that didn't exist. I had actually accounted for this situation in both of the subsequent milestones. I think this is one of the advantages of reviewing code coverage in addition to working directly from the requirements.

If I were to expand the application to support multiple users, I would also need to consider who should have access to each contact. For example, I would want to verify that one user couldn't view, update, or delete another user's contacts simply by providing a valid contact ID.

### Interpreting User Needs

I find it helpful to work through what a user would need to do to accomplish a particular task. For example, if a user wanted to change a contact's last name and address, how would the application determine which contact to update? Two contacts could have the same name, and the user could eventually change every piece of information originally provided for either contact.

This is where the requirement for a unique contact ID made the most sense to me. In one of my tests, I updated all four fields, retrieved the contact using the original ID, and verified that each of the changes had been made and that the ID itself hadn't changed.

### My Approach to Software Design

When designing software, I try to determine which parts of the program are responsible for satisfying each of the requirements. For example, a contact can be created with a phone number or have its phone number updated at a later date. In either case, the phone number has to contain exactly 10 digits. I used the same setter in the constructor and when updating the phone number so that I only had to account for that requirement in one place.

Determining whether a contact ID is unique requires knowing which IDs are already in use. Since the contact service maintains the collection of contacts, it made sense to check for duplicate IDs there. Separating these responsibilities also helped me decide which tests belonged in `ContactTest` and which belonged in `ContactServiceTest`.
