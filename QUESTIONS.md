# Reflection Questions

Answer these questions thoroughly, using examples from your code. Good answers will be 1-2 paragraphs that cite specific code examples and show a meaningful reflection on how your development went, and how it could be improved in the future.

## Question 1

In part 2, you now have to support two different inputs, CSV and XLSX. Imagine we asked you to also support reading in another file format, such as JSON. How much code would you need to add/change to enable this? Cite specific existing functions/classes that would need to change.

## Answer

Minimal changes will be needed to add JSON support. A new method would be needed in SheetHandling.java, where we would add readJSON(String filename). This will follow the same format as readCSV() and readXLSX(). The method will essentially work the same way, but instead of reading from a spreadsheet, it will parse JSON data into State objects. The method will also check for the same rules as the others, such as making sure the population is not negative, state names are not empty, and there are no duplicates.
In Main.java, we would need to add another condition for reading files. If a file ends with .json, then readJSON() will be called. Finally, a JSON library would need to be added to build.gradle, similar to how Apache POI was added for Excel.

## Question 2

Looking back, which part was more difficult? Part 1, where you had to start from scratch, or Part 2, where you had to change existing code. Explain your answer, citing any specific challenges. In hindsight, would you do anything differently?

## Answer

Part 2 was harder than Part 1 because changing existing code and debugging took more time and effort. For example, there was a bug in the Hamilton algorithm in ApportionmentAlgorithms.java. A small mistake was using (remainder = remainder - (double) reps;) instead of (remainder = remainder - reps;) which produced incorrect remainder values and representative counts. Fixing this required extra test programs and manual math to verify the results. In hindsight, writing better unit tests and adding clear comments before making algorithm changes would have been very helpful. More detailed debugging tools would also make it easier to catch errors, especially when working in a group.
