# Student Grade Manager 🎓

[![Tests](https://github.com/youssefshawat/student-grade-manager/actions/workflows/tests.yml/badge.svg)](https://github.com/youssefshawat/student-grade-manager/actions/workflows/tests.yml)

A Java console project for managing students and their subject grades:
averages, GPA, letter grades, class ranking, per-subject averages, and
CSV export. No external libraries — plain Java 17+.

## Features

- Add students with grades per subject (validated: 0–100, unique ids)
- Per-student average, GPA (4.0 scale), letter grade, and best subject
- Class ranking from highest to lowest average
- Class average and per-subject averages (e.g. how the class did in Statistics)
- Filter students above a threshold
- Export the ranking to `students.csv`

## Project structure

```
src/
  Student.java           # one student + their grades
  GradeManager.java      # the class: ranking, averages, CSV export
  Main.java              # demo with sample students
  GradeManagerTest.java  # self-checks, no test framework needed
```

## How to run

```bash
javac -d out src/*.java
java -cp out Main
```

Sample output:

```
=== Student Ranking ===
1. Sara (S002) - average 95.00, GPA 3.80, grade A
2. Ahmed (S001) - average 88.75, GPA 3.55, grade B
3. Nour (S004) - average 87.50, GPA 3.50, grade B
4. Omar (S003) - average 68.75, GPA 2.75, grade D

Class average: 85.00
Top student: Sara (best subject: Programming)
```

Run the checks:

```bash
java -cp out GradeManagerTest
```

## Concepts practiced

OOP (encapsulation, validation in constructors/methods), `ArrayList`,
`LinkedHashMap`, `Optional`, sorting with `Comparator`, file I/O with
`java.nio.file`, and formatted output with `printf`.

## Roadmap

- [ ] Interactive menu (add student / add grade from the console)
- [ ] Load students from a CSV file
- [ ] Save/load with JSON
- [ ] GUI version with JavaFX

---

## Author

**Youssef Shawat** (Youssef Yasser) — AI & Data Science Student @ Alexandria National University | Aspiring AI & Data Engineer

- GitHub: [@youssefshawat](https://github.com/youssefshawat)
- LinkedIn: [youssef-yasser-4310b343a](https://www.linkedin.com/in/youssef-yasser-4310b343a)
- Email: [youssefshawat0@gmail.com](mailto:youssefshawat0@gmail.com)
- WhatsApp: [+20 128 492 6787](https://wa.me/201284926787)
