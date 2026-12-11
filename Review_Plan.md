# Awali Library Management System
## Phase VI – Code Review Plan

### 1. Objective

The objective of this review plan is to improve the quality, readability, reliability, and maintainability of the project's source code through peer code reviews using GitHub Flow.

### 2. Review Distribution

| Reviewer | Developer | Use Case to Review |
|---|---|---|
| Sakeenah Sayed Ahmed Jasim | Zainab Abdulkarim Hasan | UC-3: Search Book |
| Zainab Abdulkarim Hasan | Sondos Isa Aqeel | UC-7: Return Book |
| Sondos Isa Aqeel | Sakeenah Sayed Ahmed Jasim | UC-4: Borrow Book |

### 3. Review Criteria

Each reviewer will examine the assigned use case based on the following criteria:

- Code correctness and functionality.
- Code readability and naming conventions.
- Class and method documentation.
- Input validation and error handling.
- Separation of Presentation, Business, and Data layers.
- Code duplication and unnecessary code.
- Test coverage and correctness.

### 4. Review Process

The team will follow GitHub Flow to perform the code review:

1. Each developer creates a separate branch for the assigned use case.
2. The developer creates a pull request targeting the master branch and assigns the reviewer.
3. The reviewer examines the code and provides comments and suggestions for improvement.
4. The reviewer requests changes through GitHub.
5. The original developer implements the requested improvements.
6. The developer commits and pushes the updated code to the same branch.
7. The reviewer checks the updated code and confirms that the requested changes have been completed.
8. The automated GitHub Actions checks are executed.
9. After approval and successful checks, the pull request is merged into the master branch.

### 5. Review Completion

A code review is considered complete when the requested improvements have been implemented, verified by the assigned reviewer, and approved before merging.
