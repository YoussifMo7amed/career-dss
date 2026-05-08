# Final Project Report: CDSS v2.0 - University Path Finder

## 1. Project Vision
The **Career Decision Support System (CDSS) v2.0** is a high-fidelity desktop application designed to solve the critical problem of university department selection. By transforming the traditional quiz into a data-driven Decision Support System, we provide students with an analytical roadmap for their academic future.

## 2. Decision Support Model (DSS)
The application implements an advanced **Multi-Criteria Decision Making (MCDM)** engine. It evaluates students across 24 high-signal dimensions, normalized into core technical and interest categories.

### Target Departments:
- **Computer Science**: Software & Theory focus.
- **Artificial Intelligence**: Data & Neural Logic focus.
- **Information Systems**: Systems & Business focus.
- **Scientific Computing**: Math & Physics focus.
- **Networks**: Infrastructure & Hardware focus.
- **Information Security**: Security & Defense focus.

### Weighted Scoring Algorithm:
The final recommendation is a hybrid of **Analytical Test Scores (85%)** and **Interactive Priorities (15%)**.
1. **Analytic Scoring**: Based on 24 questions across 5 sections (Interests, Skills, Personality, Specific Tendencies, and Preferences).
2. **Priority Mapping**: The Drag-and-Drop board allows students to override global weights by assigning departments to **High (+15%)**, **Medium (+7%)**, or **Low (+2%)** priority zones.

## 3. Premium Architectural Design
The project follows a modular, 6-person team structure:
- **`p0` (Bootstrap)**: Modern glass-themed navigation and global session orchestration.
- **`p1` (Models)**: High-fidelity domain entities for Departments, Students, and Analytical Results.
- **`p2` (Persistence)**: MySQL 8.0 integration with a transparent JDBC wrapper and high-fidelity mock fallback.
- **`p3` (DSS Engine)**: The analytical "Brain" implementing the multi-zone weighted ranking logic.
- **`p4` (UX/UI)**: Professional JavaFX implementation including segmented rating scales and the 3-zone Drag-and-Drop board.
- **`p5` (Analytics)**: Visual result breakdown using BarCharts, progress indicators, and historical search indexing.

## 4. Key Innovations
- **Smarter Interaction**: Replaced binary radio buttons with a 1-5 segmented rating scale for more granular data collection.
- **Multi-Zone Drag-and-Drop**: A sophisticated board where choices directly impact mathematical match percentages.
- **Visual Analytics**: Top recommendations include match confidence charts and alternative path progress bars.
- **Fail-Safe Demo Mode**: The app automatically detects if MySQL is missing and switches to an in-memory repository to ensure a perfect presentation.

## 5. Conclusion
CDSS v2.0 combines aesthetic excellence with mathematical rigor. It demonstrates how a Decision Support System can move beyond simple "quizzes" to provide genuine value through explainable results and historical tracking.
