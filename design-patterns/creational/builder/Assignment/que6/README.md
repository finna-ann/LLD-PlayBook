## 6) ReportDirector Order Change (SRP/OCP Discussion)

A `ReportDirector` builds reports in the following fixed order:

1. header
2. body
3. charts
4. footer
5. summary

New client requirement:

- order should be: header, summary, body
- no charts
- no footer

Discuss whether:

- the Director should be modified,
- a new Director should be created, or
- the Director should be removed entirely.

Justify your answer with respect to SRP and OCP, and implement your chosen solution.