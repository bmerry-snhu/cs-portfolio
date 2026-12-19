// CS-300 #11754: Project Two
// Author: Blake Merry

#include <cctype>
#include <fstream>
#include <iostream>
#include <sstream>
#include <string>
#include <utility>
#include <vector>

using std::string;
using std::vector;

struct Course {
    string courseNumber;
    string name;
    vector<string> prerequisites;
};

/**
 * Remove any extra whitespace at either end of a field. We still want
 * to keep the spaces between words in a course title.
 *
 * @param value The field we're reading from the file.
 * @return The trimmed string, or an empty string if it was all whitespace.
 */
string Trim(const string& value) {
    const string whitespace = " \t\r\n";
    const auto first = value.find_first_not_of(whitespace);

    if (first == string::npos) {
        return "";
    }

    return value.substr(first, value.find_last_not_of(whitespace) - first + 1);
}

/**
 * Go through the courses one at a time until we find an exact match.
 *
 * @param courses The vector of courses to search.
 * @param courseNumber The course number we're looking for.
 * @return A pointer to the course, or nullptr if we didn't find it.
 */
const Course* FindCourse(const vector<Course>& courses, const string& courseNumber) {
    for (const Course& course : courses) {
        if (course.courseNumber == courseNumber) {
            return &course;
        }
    }

    return nullptr;
}

/**
 * Make sure each prerequisite is also listed as a course in the file.
 * If one's missing, print its number and the course that requires it.
 *
 * @param courses All of the courses we read from the file.
 * @return true if we found every prerequisite, or false at the first missing one.
 */
bool ValidatePrerequisites(const vector<Course>& courses) {
    for (const Course& course : courses) {
        for (const string& id : course.prerequisites) {
            if (FindCourse(courses, id) == nullptr) {
                std::cerr << "Invalid prerequisite: " << id
                          << " for course " << course.courseNumber << '\n';

                return false;
            }
        }
    }

    return true;
}

/**
 * Read the file one line at a time and build a Course object for each
 * record. If we run into a problem, print an error and keep the old catalog.
 *
 * @param filePath The name or path of the file we're loading.
 * @param[in,out] courses The current catalog, which we replace only if the load succeeds.
 * @return true if we loaded at least one course and all checks passed, or false otherwise.
 */
bool LoadCourses(const string& filePath, vector<Course>& courses) {
    std::ifstream file(filePath);

    if (!file) {
        std::cerr << "Unable to open file: " << filePath << '\n';
        return false;
    }

    // Use a temporary vector so a bad file won't wipe out the courses we already loaded.
    vector<Course> pending;
    string line;
    size_t lineNumber = 0;

    while (std::getline(file, line)) {
        ++lineNumber;

        if (Trim(line).empty()) {
            continue;
        }

        std::istringstream row(line);
        Course course;
        std::getline(row, course.courseNumber, ',');
        std::getline(row, course.name, ',');
        course.courseNumber = Trim(course.courseNumber);
        course.name = Trim(course.name);

        if (course.courseNumber.empty() || course.name.empty()) {
            std::cerr << "Line " << lineNumber << ": missing course number or title.\n";
            return false;
        }

        if (FindCourse(pending, course.courseNumber)) {
            std::cerr << "Line " << lineNumber << ": duplicate course "
                      << course.courseNumber << '\n';
            return false;
        }

        // The ABCU file leaves unused columns blank, so a row can end in commas.
        string id;
        bool padding = false;

        while (std::getline(row, id, ',')) {
            id = Trim(id);
            if (id.empty()) {
                padding = true;
            } else if (padding) {
                std::cerr << "Line " << lineNumber << ": gap in prerequisites.\n";
                return false;
            } else {
                course.prerequisites.push_back(id);
            }
        }

        pending.push_back(std::move(course));
    }

    if (file.bad() || !file.eof()) {
        std::cerr << "Error reading file: " << filePath << '\n';
        return false;
    }

    if (pending.empty()) {
        std::cerr << "No courses found.\n";
        return false;
    }

    // Wait until we've read the whole file. CSCI300, for example, comes before CSCI200.
    if (!ValidatePrerequisites(pending)) {
        return false;
    }

    courses.swap(pending);

    return true;
}

/**
 * Compare the next course in each half and take whichever comes first.
 *
 * @param[in,out] courses The catalog we're putting back in order.
 * @param buffer Temporary space shared by all the merges.
 * @param first Where the left half starts.
 * @param middle Where the right half starts.
 * @param end The index just past the last course we're merging.
 */
void Merge(vector<Course>& courses, vector<Course>& buffer,
           size_t first, size_t middle, size_t end) {
    size_t left = first;
    size_t right = middle;

    for (size_t i = first; i < end; ++i) {
        if (right == end || (left < middle &&
            courses[left].courseNumber <= courses[right].courseNumber)) {
            buffer[i] = std::move(courses[left++]);
        } else {
            buffer[i] = std::move(courses[right++]);
        }
    }

    for (size_t i = first; i < end; ++i) {
        courses[i] = std::move(buffer[i]);
    }
}

/**
 * Split the list until each piece has at most one course, then merge
 * the pieces back together in order by course number.
 *
 * @param[in,out] courses The catalog we're sorting.
 * @param buffer Temporary space for the sorted courses.
 * @param first The first index to sort.
 * @param end The index just past the last course to sort.
 */
void MergeSort(vector<Course>& courses, vector<Course>& buffer,
               size_t first, size_t end) {
    if (end - first < 2) {
        return;
    }

    const size_t middle = first + (end - first) / 2;

    MergeSort(courses, buffer, first, middle);
    MergeSort(courses, buffer, middle, end);
    Merge(courses, buffer, first, middle, end);
}

/**
 * Sort the catalog and print each course number and title, including math.
 *
 * @param[in,out] courses The catalog, which stays sorted after we print it.
 */
void PrintCourseList(vector<Course>& courses) {
    vector<Course> buffer(courses.size());

    MergeSort(courses, buffer, 0, courses.size());

    std::cout << "Here is a sample schedule:\n\n";

    for (const Course& course : courses) {
        std::cout << course.courseNumber << ", " << course.name << '\n';
    }
}

/**
 * Print the course and its prerequisites, or let the user know if
 * we couldn't find the course.
 *
 * @param courses The catalog we already validated.
 * @param courseNumber The number the user entered, in either case.
 */
void PrintCourse(const vector<Course>& courses, string courseNumber) {
    for (char& ch : courseNumber) {
        ch = static_cast<char>(std::toupper(static_cast<unsigned char>(ch)));
    }

    const Course* course = FindCourse(courses, courseNumber);

    if (!course) {
        std::cout << "Course not found: " << courseNumber << '\n';
        return;
    }

    std::cout << course->courseNumber << ", " << course->name << "\nPrerequisites: ";

    if (course->prerequisites.empty()) {
        std::cout << "None\n";
        return;
    }

    for (size_t i = 0; i < course->prerequisites.size(); ++i) {
        if (i > 0) {
            std::cout << ", ";
        }
        std::cout << course->prerequisites[i];
    }

    std::cout << '\n';

    // The sample lists just the numbers, but advisors also need the titles.
    for (const string& id : course->prerequisites) {
        const Course* prerequisite = FindCourse(courses, id);

        if (prerequisite) {
            std::cout << prerequisite->courseNumber << ", " << prerequisite->name << '\n';
        }
    }
}

/**
 * Show the menu until the user exits or there's no more input.
 * No command-line arguments are needed.
 *
 * @return 0 when the program closes.
 */
int main() {
    vector<Course> courses;
    string choice;

    std::cout << "Welcome to the course planner.\n";

    while (true) {
        std::cout << "\n    1. Load Data Structure.\n"
                  << "    2. Print Course List.\n"
                  << "    3. Print Course.\n"
                  << "    9. Exit\n\n"
                  << "What would you like to do? ";

        if (!std::getline(std::cin, choice)) {
            break;
        }

        choice = Trim(choice);

        if (choice == "1") {
            string filePath;
            std::cout << "Enter the course data filename: ";

            if (!std::getline(std::cin, filePath)) {
                break;
            }

            if (LoadCourses(filePath, courses)) {
                std::cout << "Courses loaded successfully: " << courses.size() << '\n';
            }
        } else if ((choice == "2" || choice == "3") && courses.empty()) {
            std::cout << "Load course data first.\n";
        } else if (choice == "2") {
            PrintCourseList(courses);
        } else if (choice == "3") {
            string courseNumber;

            std::cout << "What course do you want to know about? ";

            if (!std::getline(std::cin, courseNumber)) {
                break;
            }

            PrintCourse(courses, Trim(courseNumber));
        } else if (choice == "9") {
            break;
        } else {
            std::cout << choice << " is not a valid option.\n";
        }
    }

    std::cout << "Thank you for using the course planner!\n";

    return 0;
}
