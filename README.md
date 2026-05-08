# CDSS v2.0: University Path Finder

A premium Decision Support System built with JavaFX and MySQL to help students select their ideal university department.

## 🚀 Presentation Features
- **Modern Glassmorphism UI**: Dark theme with gradients and rounded cards.
- **20-Question Intelligent Assessment**: Grouped categories with progress tracking.
- **Interactive Drag-and-Drop**: Mathematically impacts results (+10% bias).
- **Data Visualization**: Bar charts and ranked departmental comparisons.
- **Smart History**: Searchable and filterable previous results.
- **MySQL Integration**: With automated fallback to Demo Mode.

## 🛠 Setup Instructions

### Database (MySQL)
1. Create a database `cdss_db`.
2. Import `sql/schema.sql`.
3. (Optional) Adjust credentials in `com.cdss.p2.MySQLConnection`.

### Build and Run
```bash
mvn clean compile
mvn javafx:run
```

## 👥 Team presentation Roles
| Teammate | Focus | Package |
| :--- | :--- | :--- |
| **User 1** | App Bootstrap & Navigation | `p0` |
| **User 2** | Domain Entities & Data Modeling | `p1` |
| **User 3** | MySQL Integration & Repositories | `p2` |
| **User 4** | DSS Logic & Weighted Algorithms | `p3` |
| **User 5** | Premium UI & Interaction Design | `p4` |
| **User 6** | Analytical Results & History Search | `p5` |
