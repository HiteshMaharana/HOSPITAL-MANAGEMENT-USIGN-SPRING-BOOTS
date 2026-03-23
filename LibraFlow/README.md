# 📚 LibraFlow — Library Management System

A full-featured, modern Library Management System built with **Java Swing**, **Hibernate ORM**, and an embedded **H2 database**. UI inspired by the SkillSet dashboard design.

---

## 🎨 Features

| Module | Description |
|--------|-------------|
| 🏠 Dashboard | Stats overview, recent issues, quick actions |
| 📚 Books | Add, search, browse all books with availability |
| 👥 Members | Register members, search, view history |
| 📤 Issue Book | Issue books to members with due-date tracking |
| 📥 Return Book | Process returns, auto-calculate fines (₹2/day) |
| 📋 Reports | Full history, overdue list, issue logs |

---

## 🏗 Project Structure

```
LibraFlow/
├── pom.xml                                    ← Maven build file
├── README.md
└── src/main/
    ├── java/com/libraflow/
    │   ├── Main.java                          ← Entry point
    │   ├── model/
    │   │   ├── Book.java                      ← Book entity
    │   │   ├── Member.java                    ← Member entity
    │   │   └── IssuedBook.java                ← Issue/Return entity
    │   ├── dao/
    │   │   ├── HibernateUtil.java             ← Session factory
    │   │   ├── BookDAO.java                   ← Book DB operations
    │   │   ├── MemberDAO.java                 ← Member DB operations
    │   │   └── IssuedBookDAO.java             ← Issue DB operations
    │   ├── service/
    │   │   └── LibraryService.java            ← Business logic layer
    │   └── ui/
    │       └── LibraFlowApp.java              ← Full Swing UI
    └── resources/
        └── hibernate.cfg.xml                  ← DB configuration
```

---

## 🚀 How to Run

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Steps

1. **Clone/extract** the project folder

2. **Build the fat JAR** (includes all dependencies):
   ```bash
   cd LibraFlow
   mvn clean package -q
   ```

3. **Run the application**:
   ```bash
   java -jar target/LibraFlow-jar-with-dependencies.jar
   ```

   Or double-click the JAR file on Windows/Mac.

4. The **H2 database** (`libraflow_db`) is created automatically in the same folder — no setup needed!

---

## 🛠 Tech Stack

| Technology | Version | Purpose |
|-----------|---------|---------|
| Java Swing | JDK 11+ | Desktop GUI |
| Hibernate ORM | 5.6.x | Database mapping |
| H2 Database | 2.2.x | Embedded SQL DB |
| Maven | 3.6+ | Build & dependency management |

---

## 📌 Business Rules

- Each member can borrow **up to 3 books** at a time
- Loan period: **14 days**
- Fine for late return: **₹2.00 per day** overdue
- Member IDs are auto-generated (e.g., LF0001, LF0002)

---

## 🖥 UI Design

The UI is inspired by the **SkillSet dashboard design** with:
- Purple/pink/teal color palette
- Rounded cards with soft shadows
- Active sidebar navigation with indicator bar
- Gradient hero banner
- Striped data tables with status coloring
- Live badge in top bar

---

*Built with ❤️ using Java + Hibernate*
