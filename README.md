# 🚀 Parallel Factorial Computation using Akka

## 📌 Overview

This project demonstrates parallel computation using the Actor Model with Akka in Java. Multiple worker actors compute factorials concurrently, while a master actor aggregates the results.

---

## ⚙️ Technologies Used

- Java
- Akka Actor Framework
- Maven

---

## 🧠 Concepts Demonstrated

- Actor Model
- Message Passing
- Parallel Processing
- Concurrency in Java

---

## 🏗️ Architecture

**Master Actor**
- Creates and supervises worker actors
- Distributes factorial tasks
- Collects and aggregates results

**Worker Actors**
- Compute factorials independently
- Return results to master

---

## ▶️ How to Run

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.example.MainApp"
```

---

## 📊 Sample Output

```
1! = 1
2! = 2
3! = 6
...
10! = 3628800
```

---

## 🚀 Future Improvements

- Add configurable input range
- Implement structured logging
- Visualize parallel execution metrics
- Extend to distributed systems
