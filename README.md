# HashMap_KeyValue_Rivera_Mervin_John

# HashMap and Key-Value Structures

## Table of Contents

1. [Objectives](#1-objectives)
2. [Discussion of Concepts](#2-discussion-of-concepts)
3. [Pseudocode and Implementation](#3-pseudocode-and-implementation)
4. [Output (Screenshots or Logs)](#4-output-screenshots-or-logs)
5. [Complexity Analysis](#5-complexity-analysis)
6. [Challenge Question](#6-challenge-question)
7. [Reflection (Learning Insights)](#7-reflection-learning-insights)

---

## 1. Objectives

The objectives of this project are:

- Understand how Java's HashMap data structure stores information using key-value pairs.
- Practice adding, retrieving, updating, and removing key-value pairs.
- Learn how to check whether a key exists using `containsKey()`.
- Understand how to iterate through HashMap entries using `entrySet()`.
- Apply HashMap to store and manage Student objects.
- Develop a simple Product Inventory Management System.
- Apply HashMap to practical problems involving student records, library books, and character frequency counting.
- Understand hashing, collision handling, and the time complexity of HashMap operations.

## 2. Discussion of Concepts

### HashMap

A HashMap is a Java data structure that stores information in key-value pairs. Each key is unique and is used to access its corresponding value.

The project uses Java's built-in `java.util.HashMap<K, V>`, where:

- `K` represents the key.
- `V` represents the value associated with the key.

### Basic HashMap Methods

| Method | Description |
|---|---|
| `put(key, value)` | Adds a new key-value pair or updates an existing value. |
| `get(key)` | Retrieves the value associated with a key. |
| `remove(key)` | Removes a key-value pair. |
| `containsKey(key)` | Checks whether a key exists. |
| `entrySet()` | Returns all key-value entries for iteration. |
| `keySet()` | Returns all keys in the HashMap. |
| `values()` | Returns all values stored in the HashMap. |
| `getOrDefault(key, defaultValue)` | Retrieves a value or returns a default value if the key does not exist. |

### Hashing and Collision Handling

Hashing determines the bucket where a key-value entry is stored. A hash function processes a key to help determine its storage location.

A collision occurs when different keys are assigned to the same bucket. Java handles collisions by storing multiple entries within a bucket using chaining. In modern Java implementations, a heavily populated bucket may also be converted into a tree structure to improve searching.

### Key-Value Relationships

HashMap is useful when information needs to be retrieved using a unique identifier.

Examples from this project include:

- Student ID as the key and Student object as the value.
- Product code as the key and stock quantity as the value.
- Book title as the key and available copies as the value.
- Character as the key and its frequency as the value.

## 3. Pseudocode and Implementation

The project contains four Java files. Each file has a specific responsibility and demonstrates how HashMap can be applied to different data management problems.

### 3.1 Student.java

**Purpose:** Represents a student record used by the student management program and Student Directory.

**Fields:**

- `id` - Stores the student's ID.
- `name` - Stores the student's name.
- `grade` - Stores the student's grade.

**Methods implemented:**

- `Student(String id, String name, double grade)` - Initializes a Student object.
- `getId()` - Returns the student's ID.
- `getName()` - Returns the student's name.
- `getGrade()` - Returns the student's grade.
- `setGrade(double grade)` - Updates the student's grade.
- `toString()` - Returns a readable representation of the student record.

The ID and name are kept unchanged after construction, while the grade can be updated. The `setGrade()` method is used by the Student Directory when modifying a student's grade.

### 3.2 HashMap.java

**Purpose:** Demonstrates how Student objects can be stored and managed using a HashMap.

**Data structure:**

`java.util.HashMap<String, Student>`

The student ID serves as the key, while the Student object serves as the value.

**Methods implemented:**

- `addStudent(Student student)` - Adds a student using their ID as the key. It rejects invalid records and duplicate IDs.
- `getStudent(String id)` - Retrieves a student using their ID. Returns `null` if the student does not exist.
- `updateStudent(String id, String name, double grade)` - Checks whether the ID exists and replaces the existing Student object with updated information.
- `displayStudents()` - Displays all student records using `entrySet()` and a for-each loop.
- `main(String[] args)` - Demonstrates adding students, rejecting duplicate IDs, retrieving existing and missing records, updating a student, and displaying the records.

The class is named `HashMap`, which is also the name of Java's built-in collection. Therefore, the program uses `java.util.HashMap` explicitly to distinguish the built-in data structure from the custom class.

### 3.3 ProductInventory.java

**Purpose:** Demonstrates how HashMap can manage product codes and their stock quantities.

**Data structure:**

`java.util.HashMap<String, Integer>`

The product code serves as the key, while the stock quantity serves as the value.

**Methods implemented:**

- `addProduct(String productCode, Integer quantity)` - Adds a new product and its initial stock quantity.
- `updateStock(String productCode, Integer newQuantity)` - Updates the stock quantity of an existing product.
- `displayProducts()` - Displays all product codes and quantities using `entrySet()` and a for-each loop.
- `main(String[] args)` - Demonstrates the inventory operations.

**Validation and error handling:**

- Duplicate product codes are rejected to prevent accidental replacement of existing products.
- Null or negative quantities are rejected.
- A quantity of zero is allowed.
- Updating a product code that does not exist displays an error message.
- An empty inventory displays an appropriate message.

### 3.4 PracticeProblems.java

**Purpose:** Contains three independent applications that demonstrate practical uses of HashMap.

The program provides a menu that allows the user to select and run each problem.

#### Problem 1: Student Directory

**Data structure:**

`java.util.HashMap<String, Student>`

**Implementation:**

- Adds five student records.
- Uses student IDs as keys and Student objects as values.
- Retrieves a student's record using `getStudentById()`.
- Updates a student's grade using `updateStudentGrade()` and the Student class's `setGrade()` method.
- Rejects duplicate student IDs.

#### Problem 2: Library Book Tracker

**Data structure:**

`java.util.HashMap<String, Integer>`

**Implementation:**

- Adds books with their available copy counts.
- Removes books using `removeBook()`.
- Borrows books by decreasing their available copies.
- Returns books by increasing their available copies.
- Prevents borrowing when no copies are available.
- Reports when a requested book does not exist.

A book remains in the HashMap when its available copies reach zero. This allows the program to distinguish between a book that is out of stock and a book that has been removed.

#### Problem 3: Character Frequency Counter

**Data structure:**

`java.util.HashMap<Character, Integer>`

**Implementation:**

- Accepts a sentence from the user.
- Counts the occurrences of letters.
- Treats uppercase and lowercase letters as the same character by converting letters to lowercase.
- Ignores spaces, numbers, and punctuation.
- Uses `getOrDefault()` and `put()` to update character frequencies.
- Uses a `TreeSet` to display the characters in alphabetical order.

The menu uses `Scanner` and `nextLine()` to read user input.

## 4. Output (Screenshots or Logs)

### 4.1 Basic HashMap Operations

![Basic HashMap Operations](Lab7_ScreenShots/Screenshot 2026-12-16 000435.png)

### 4.2 Student Object Management

![Student Management](Screenshot 2026-12-16 010515.png)

### 4.3 Product Inventory

![Product Inventory](Screenshot 2026-12-15 225747.png)

### 4.4 Student Directory

![Student Directory](Screenshot 2026-12-16 005154.png)

### 4.5 Library Book Tracker

![Library Book Tracker](Screenshot 2026-12-16 010515.png)

### 4.6 Frequency Counter

![Frequency Counter](Screenshot 2026-12-16 010723.png)


## 5. Complexity Analysis

The following table presents the expected time complexity of common HashMap operations.

| Operation | Average-Case | Worst-Case |
|---|---|---|
| `put()` | O(1) | O(n) |
| `get()` | O(1) | O(n) |
| `containsKey()` | O(1) | O(n) |
| `remove()` | O(1) | O(n) |
| `entrySet()` iteration | O(n) | O(n) |

*Note: HashMap iteration technically depends on both the number of entries and the internal table capacity, commonly expressed as O(capacity + n).*

### Explanation

- **Average Case – O(1):** HashMap operations are generally constant time because hashing helps locate the bucket where an entry is stored.
- **Worst Case – O(n):** When multiple keys collide and are stored in the same bucket, additional searching may be required. Modern Java can improve heavily populated buckets through tree structures.
- **Iteration – O(n):** Iterating through the entries requires visiting the stored key-value pairs, with the internal table capacity also affecting traversal.

### Additional Complexity of the Frequency Counter

Let:

- `s` represent the length of the input sentence.
- `k` represent the number of unique letters found.

| Operation | Time Complexity |
|---|---|
| Counting character frequencies | O(s) average |
| Sorting unique characters | O(k log k) |
| Displaying sorted frequencies | O(k) |

The frequency counter processes each character once and stores the number of occurrences in a HashMap. The unique characters are then sorted alphabetically before displaying the results.

## 6. Challenge Question

**Question: What is a collision in a HashMap, and how does Java handle it using chaining?**

A collision occurs when two or more different keys produce the same bucket location in a HashMap.

Java handles collisions through a technique called chaining. This allows multiple entries to be stored in the same bucket. When retrieving an entry, Java uses the key's hash information and equality comparison to identify the correct key-value pair.

In modern Java implementations, a bucket containing many entries may be converted into a balanced tree to improve search performance.

Collisions cannot always be completely avoided, but their occurrence and impact can be reduced by using keys with well-distributed hash codes and implementing `hashCode()` and `equals()` correctly. Immutable keys, such as String values, are also useful because their hash-related behavior remains consistent while stored in the map.

## 7. Reflection (Learning Insights)

### 1. How is a HashMap more efficient than an ArrayList or LinkedList?

A HashMap is more efficient when retrieving information using a specific key. It uses hashing to locate the corresponding value, providing an average lookup time of O(1).

In comparison, searching for a particular value in an ArrayList or LinkedList generally requires O(n) time because the elements may need to be checked one by one.

However, ArrayList and LinkedList are still useful for other purposes. ArrayList provides efficient access through indexes, while LinkedList can be useful for certain insertion and deletion operations. HashMap is especially suitable when records need to be accessed using unique identifiers.

### 2. What types of problems are best solved with key-value data structures?

Key-value data structures are useful for problems where information needs to be associated with a unique identifier.

Examples include:

- Student management systems, where student IDs identify student records.
- Inventory systems, where product codes identify stock quantities.
- Library systems, where book titles identify available copies.
- Character frequency counters, where each character is associated with its occurrence count.

These examples demonstrate how HashMap can organize information and make retrieving or updating specific records more efficient.

### 3. What are the potential issues of hash collisions and how can they be avoided?

Hash collisions happen when different keys are assigned to the same bucket. Too many collisions can reduce the performance of HashMap operations because additional comparisons may be needed to locate the correct entry.

Java handles collisions through chaining and may use tree structures for heavily populated buckets.

Collisions can be reduced by using well-distributed hash codes and correctly implementing `hashCode()` and `equals()` when creating custom key objects. Using immutable keys also helps prevent problems caused by changing a key while it is stored in a HashMap.

Through this project, I learned that HashMap is useful for organizing and retrieving information through key-value relationships. I also understood that choosing the appropriate data structure depends on how information needs to be stored, accessed, and updated.
