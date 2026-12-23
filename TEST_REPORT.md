# Part 5: Testing and Code Quality Report

## 1. Testing Framework

JUnit 5 was used to test the main functionalities of the Student Course Registration System.

## 2. Test Cases

A total of 13 test cases were implemented.

| Test Class | Number of Tests |
|---|---:|
| StudentManagerTest | 4 |
| CourseManagerTest | 4 |
| RegistrationManagerTest | 5 |
| **Total** | **13** |

## 3. Test Results

The tests covered:

- Adding students successfully.
- Rejecting duplicate student IDs.
- Rejecting invalid student data.
- Finding existing and non-existing students.
- Adding courses and rejecting duplicate courses.
- Displaying available courses.
- Successful student registration.
- Rejecting registration for non-existing students or courses.
- Rejecting duplicate registrations.
- Rejecting registration in unavailable courses.

**Final Results:**

- Tests Run: 13
- Failures: 0
- Errors: 0
- Skipped: 0
- Build Status: BUILD SUCCESS

## 4. Code Quality Analysis

Checkstyle 3.6.0 was used to analyze the Java source code.

The initial analysis detected 108 code-quality violations, including:

- Missing Javadoc comments.
- Incorrect formatting.
- Naming and parameter conventions.
- Design for extension warnings.
- Line wrapping issues.

These violations were addressed by improving documentation, formatting, naming conventions, and class design.

**Final Checkstyle Result: 0 violations.**

## 5. Conclusion

The Student Course Registration System successfully passed all 13 JUnit tests.

Checkstyle also reported zero violations after the code improvements.

The project meets the testing and code-quality requirements of Part 5.