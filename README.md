# Asig-1
# Divide and Conquer Algorithms

## Описание
Проект реализует алгоритмы "разделяй и властвуй":

- **MergeSort** – сортировка слиянием.
- **QuickSort** – быстрая сортировка.
- **Select (Deterministic Select)** – поиск k-го наименьшего элемента.
- **Closest Pair** – нахождение минимального расстояния между точками.

Все алгоритмы собирают метрики (сравнения, перестановки, глубина рекурсии) и сохраняют их в `metrics.csv`.

## Структура

Серийный номер тома: 86C2-CB98
C:.
├───.idea
├───out
│   └───production
│       └───Asig-1
│           └───.idea
├───src
│   ├───main
│   │   └───java
│   │       └───com
│   │           └───myproject
│   └───test
│       └───java
│           └───com
│               └───myproject
└───target
├───classes
│   └───com
│       └───myproject
├───generated-sources
│   └───annotations
├───generated-test-sources
│   └───test-annotations
├───maven-status
│   └───maven-compiler-plugin
│       ├───compile
│       │   └───default-compile
│       └───testCompile
│           └───default-testCompile
└───test-classes
PS C:\Users\User\IdeaProjects\Asig-1> tree /F
Структура папок тома Windows-SSD
Серийный номер тома: 86C2-CB98
C:.
│   .gitignore
│   metrics.csv
│   pom.xml
│   README.md
│
├───.idea
│       .gitignore
│       Asig-1.iml
│       compiler.xml
│       jarRepositories.xml
│       misc.xml
│       vcs.xml
│       workspace.xml
│
├───out
│   └───production
│       └───Asig-1
│           │   .gitignore
│           │   README.md
│           │
│           └───.idea
│                   .gitignore
│                   Asig-1.iml
│                   misc.xml
│                   modules.xml
│                   vcs.xml
│                   workspace.xml
│
├───src
│   ├───main
│   │   └───java
│   │       └───com
│   │           └───myproject
│   │                   ClosestPair.java
│   │                   Main.java
│   │                   MergeSort.java
│   │                   Metrics.java
│   │                   QuickSort.java
│   │                   Select.java
│   │
│   └───test
│       └───java
│           └───com
│               └───myproject
│                       ClosestPairTest.java
│                       MergeSortTest.java
│                       QuickSortTest.java
│                       SelectTest.java
│
└───target
├───classes
│   └───com
│       └───myproject
│               ClosestPair$Point.class
│               ClosestPair.class
│               Main.class
│               MergeSort.class
│               Metrics.class
│               QuickSort.class
│               Select.class
│
├───generated-sources
│   └───annotations
├───generated-test-sources
│   └───test-annotations
├───maven-status
│   └───maven-compiler-plugin
│       ├───compile
│       │   └───default-compile
│       │           createdFiles.lst
│       │           inputFiles.lst
│       │
│       └───testCompile
│           └───default-testCompile
│                   createdFiles.lst
│                   inputFiles.lst
│
├───surefire-reports
│       com.myproject.ClosestPairTest.txt
│       com.myproject.MergeSortTest.txt
│       com.myproject.QuickSortTest.txt
│       com.myproject.SelectTest.txt
│       TEST-com.myproject.ClosestPairTest.xml
│       TEST-com.myproject.MergeSortTest.xml
│       TEST-com.myproject.QuickSortTest.xml
│       TEST-com.myproject.SelectTest.xml
│
└───test-classes
└───com
└───myproject
ClosestPairTest.class
MergeSortTest.class
QuickSortTest.class
SelectTest.class


## Использование
1. Скомпилировать проект:
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.myproject.Main"
mvn test
