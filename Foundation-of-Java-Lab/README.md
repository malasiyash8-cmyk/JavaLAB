# Foundation of Java – Lab Sheets 8 to 11

Solutions for the **Foundation of Java** lab sheets (COER University, BCA).

| Folder | Lab Sheet | Topic | Programs |
|---|---|---|---|
| `LabSheet8_Generics` | 8 | Generics | Q1 – Q15 |
| `LabSheet9_Collections` | 9 | Collections Framework | Q1 – Q15 |
| `LabSheet10_FileHandling` | 10 | File Handling | Q1 – Q10 |
| `LabSheet11_GUI_EventHandling` | 11 | AWT, Swing & Event Handling | Q1 – Q10 |

**Requirements:** JDK 19 or higher (tested on JDK 21).

## How to run

Every program is a single self-contained `.java` file (helper classes are nested inside), so you can run any one of them directly:

```bash
cd LabSheet8_Generics
javac Q01_GenericBox.java
java Q01_GenericBox
```

Or compile a whole folder at once:

```bash
javac *.java
java Q15_MiniGenericStudentManagement
```

### Notes
- **Lab Sheet 10:** run the programs from inside the `LabSheet10_FileHandling` folder. The sample input files (`data.txt`, `source.txt`, `notes.txt`, `input.txt`, `students.txt`) are included. Run `Q01` before `Q02` because Q2 reads `student.txt` created by Q1.
- **Lab Sheet 11:** these open GUI windows, so run them on a machine with a display. Login credentials for Q3 are `admin` / `1234`.
- **Lab Sheet 9, Q15:** the sheet prints this as "Q315" (a typo); it is saved as `Q15_...`.
