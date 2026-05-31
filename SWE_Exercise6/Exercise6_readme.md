## 1. Naming Conventions

Good names make code easier to read and understand. I followed these rules:

* **PascalCase:** Used for all classes and interfaces (e.g., `Website` or `ComparisonStrategy`).
* **camelCase:** Used for variables and methods (e.g., `previousContent` or `hasChanged()`).
* **Clear English Words:** I only used meaningful English names and avoided unclear names such as `var1` or `tmp`.
* **Action Words:** Methods are named using verbs. I also followed common naming conventions with prefixes such as `get`, `set`, and `has` (for example, `getMonitoredSiteNode()`).

## 2. Formatting and Layout

I formatted the code consistently to improve readability:

* **K&R Style:** I used the Kernighan & Ritchie brace style. The opening brace `{` is placed on the same line as the statement, while the closing brace `}` is placed on a new line.
* **Line Length:** I tried to keep lines reasonably short (around 80–120 characters) to avoid unnecessary horizontal scrolling.
* **Shallow Nesting:** I avoided deep nesting of loops and conditional statements wherever possible. The nesting depth generally stays below five levels.

## 3. Clean Code and Refactoring

While implementing the project, I actively avoided common code smells described by Martin Fowler:

* **No Duplicate Code (DRY):** I followed the "Don't Repeat Yourself" principle. For example, instead of implementing string comparison logic multiple times, I moved it into dedicated Strategy classes.
* **No Data Clumping:** Rather than passing many related variables separately, I grouped them into meaningful objects such as the `User` and `Website` classes.
* **No Speculative Generality:** I did not add classes, methods, or interfaces without a concrete purpose. Every implemented component is currently used within the project.

## 4. Comments and Documentation

I used comments and documentation where they help improve the understanding of the code. While straightforward code is kept self-explanatory to avoid unnecessary clutter, I consistently used **Javadoc** (`/** ... */`) to document the core logic and interfaces.