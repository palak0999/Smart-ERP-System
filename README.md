
# Smart-ERP: Anti-Bias Attendance and Academic Planner

### The Core Problem: Systemic Unfairness and Variable Impact
Traditional College ERPs are built on a flawed, "one-size-fits-all" mathematical model. During my research, I identified a critical issue that affects thousands of students: The Mathematical Bias in Attendance Tracking.

* The Disproportionate Drop Ratio: Missing just 1 day (approx. 5-6 lectures) can tank a student's attendance by 4% to 5%.
* The Slow-Climb Recovery: To gain back that same 5%, a student must attend college consistently for 3 to 4 days.
* The Variable Impact Paradox: The impact of a single absence is not specific; it varies for every student.
    * High-Stakes Zone: A student at the 75% "Danger Zone" experiences a much more catastrophic drop than someone at 90%.
    * The Below 50% Gravity: For students already below 50%, the recovery is even slower. Because the "Total Lectures" count is already so high, every new "Present" mark adds only a tiny fraction, making it feel mathematically impossible to climb back up.
* **Uneven Increases:** Attending a lecture only increases the percentage by a tiny 0.2% to 0.5%, making it mathematically harder to "rise" than it is to "fall."

### My Solution: Smart-ERP
I developed **Smart-ERP** using **Spring Boot** to bridge the gap between system logic and student reality. It transforms raw data into a personalized **Academic Recovery Roadmap.**

### Key Features

**1. Personalized Recovery Analytics**
Instead of a generic percentage, the system calculates a specific Path to 75% for each student. It tells you exactly how many consecutive lectures you need to attend to fix a previous absence.

**2. Safe-Zone and Buffer Analysis**
The dashboard calculates your "Safe Leave Balance." It tells you exactly how many lectures you can afford to miss for emergencies or hackathons before your percentage hits the critical threshold.

**3. Fairness-Driven Alerts**
The system identifies the Variable Impact of every lecture. It provides real-time "Risk Alerts" to students who are in the "High-Penalty Zone," where even one more absence could require a week of recovery.

**4. Automated Medical and Special Leave Cushion**
To solve the "Slow-Climb" problem, I integrated a digital workflow for Medical Leaves. Approved leaves are treated as "Neutral" in the algorithm, ensuring students aren't mathematically punished for genuine health issues.

### Technical Stack
* **Backend:** Java 17, Spring Boot (MVC Architecture)
* **Security:** Spring Security (Role-Based Access Control)
* **Data Management:** Spring Data JPA with MySQL
* **Tooling:** IntelliJ IDEA, Git, Maven

### Project Structure
* **Controller:** Manages API endpoints for role-based dashboards.
* **Service:** The "Brain" containing the Recovery and Fairness Algorithms.
* **Model:** Optimized entities for Student, Faculty, and Timetable mapping.


### Why This Project Matters
Most ERPs are built for administration; **Smart-ERP is built for Fairness.** By exposing the "Recovery Gap" and providing specific, student-centric data, this project empowers students to plan their academic lives without the fear of hidden mathematical penalties.


