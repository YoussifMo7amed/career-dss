package com.cdss.p2;

import com.cdss.p1.DepartmentProfile;
import com.cdss.p1.Question;

import java.util.*;

/**
 * Teammate 3: Database & MySQL
 * Expanded Repository with 24 targeted questions and 6 department profiles.
 */
public class Repository {
    private List<DepartmentProfile> departments = new ArrayList<>();
    private List<Question> questions = new ArrayList<>();

    public Repository() {
        initDepartments();
        initQuestions();
    }

    private void initDepartments() {
        // 1. Computer Science (CS)
        Map<String, Double> wCS = new HashMap<>();
        wCS.put("CODING", 1.0); wCS.put("LOGIC", 1.0); wCS.put("MATH", 0.8); wCS.put("RESEARCH", 0.7); wCS.put("SYSTEMS", 0.6);
        departments.add(new DepartmentProfile("CS", "Computer Science", 
            "The study of computation, information, and automation. Focuses on software engineering and algorithms.",
            "Independent thinkers who enjoy creating complex software and understanding theoretical foundations.",
            "C++, Java, Python, Algorithmic Analysis, Compiler Design",
            "Software Engineer, System Architect, Research Scientist",
            "Data Structures, Theory of Computation, OS Architecture", wCS));

        // 2. Artificial Intelligence (AI)
        Map<String, Double> wAI = new HashMap<>();
        wAI.put("DATA", 1.0); wAI.put("MATH", 1.0); wAI.put("LOGIC", 0.9); wAI.put("CODING", 0.8); wAI.put("RESEARCH", 0.9);
        departments.add(new DepartmentProfile("AI", "Artificial Intelligence", 
            "Focuses on creating intelligent agents that can learn and solve problems using data and neural networks.",
            "Data enthusiasts who love math, statistics, and making machines 'think'.",
            "Python, R, Neural Networks, Deep Learning, Calculus",
            "Machine Learning Engineer, Data Scientist, AI Researcher",
            "Neural Networks, NLP, Optimization, Probability", wAI));

        // 3. Information Systems (IS)
        Map<String, Double> wIS = new HashMap<>();
        wIS.put("SYSTEMS", 1.0); wIS.put("DATA", 0.9); wIS.put("LOGIC", 0.8); wIS.put("CODING", 0.6); wIS.put("RESEARCH", 0.5);
        departments.add(new DepartmentProfile("IS", "Information Systems", 
            "The intersection of technology and business. Focuses on organizing data and optimizing organizational processes.",
            "System thinkers who enjoy planning, management, and solving business challenges with tech.",
            "SQL, ERP Systems, Project Management, SAP",
            "IT Manager, Database Administrator, Systems Analyst",
            "E-Business, Database Management, Strategic IT", wIS));

        // 4. Scientific Computing (SC)
        Map<String, Double> wSC = new HashMap<>();
        wSC.put("MATH", 1.0); wSC.put("LOGIC", 0.9); wSC.put("CODING", 0.8); wSC.put("RESEARCH", 1.0); wSC.put("DATA", 0.8);
        departments.add(new DepartmentProfile("SC", "Scientific Computing", 
            "Applying computational models and simulations to solve scientific and engineering problems.",
            "Strong mathematicians who enjoy physics, simulation, and high-performance computing.",
            "Fortran, Python, MATLAB, Numerical Modeling",
            "Computational Scientist, Simulation Engineer, Quant Analyst",
            "Numerical Analysis, Parallel Computing, Calculus III", wSC));

        // 5. Networks (NW)
        Map<String, Double> wNW = new HashMap<>();
        wNW.put("SYSTEMS", 1.0); wNW.put("LOGIC", 0.8); wNW.put("SECURITY", 0.8); wNW.put("CODING", 0.6); wNW.put("RESEARCH", 0.5);
        departments.add(new DepartmentProfile("NW", "Networks", 
            "Designing and managing the physical and logical infrastructure of data communication.",
            "Practical problem solvers who enjoy hardware and the architecture of the internet.",
            "Cisco, TCP/IP, Cloud Infrastructure, Linux Admin",
            "Network Engineer, Cloud Architect, Systems Integrator",
            "Data Communication, Routing & Switching, IoT Networks", wNW));

        // 6. Information Security (SEC)
        Map<String, Double> wSEC = new HashMap<>();
        wSEC.put("SECURITY", 1.0); wSEC.put("LOGIC", 1.0); wSEC.put("SYSTEMS", 0.9); wSEC.put("CODING", 0.7); wSEC.put("RESEARCH", 0.8);
        departments.add(new DepartmentProfile("SEC", "Information Security", 
            "Protecting information assets and systems from cyber threats, hacking, and unauthorized access.",
            "Detail-oriented students with a strong sense of ethics and defensive thinking.",
            "Cryptography, Ethical Hacking, Forensics, Firewalls",
            "Cybersecurity Analyst, Security Consultant, Penetration Tester",
            "Network Security, Digital Forensics, Risk Management", wSEC));
    }

    private void initQuestions() {
        // SECTION 1 — Interests
        questions.add(new Question("Q1", "I enjoy writing code and solving technical problems.", "INTERESTS", "You have a weekend to build a small app."));
        questions.add(new Question("Q2", "I like building applications and seeing immediate results.", "INTERESTS", "A user asks for a feature and you build it."));
        questions.add(new Question("Q3", "I enjoy working with data and extracting useful insights.", "INTERESTS", "You are given a spreadsheet of 10,000 records."));
        questions.add(new Question("Q4", "I like studying how systems work internally.", "INTERESTS", "You wonder how a CPU handles billions of operations."));
        questions.add(new Question("Q5", "I enjoy protecting systems from attacks.", "INTERESTS", "A hacker is trying to bypass a firewall."));

        // SECTION 2 — Skills
        questions.add(new Question("Q6", "I am good at logical thinking.", "SKILLS", "You enjoy solving riddles and complex puzzles."));
        questions.add(new Question("Q7", "I am comfortable with mathematics.", "SKILLS", "Solving equations feels natural to you."));
        questions.add(new Question("Q8", "I understand basic programming concepts well.", "SKILLS", "Variables, loops, and conditions are clear to you."));
        questions.add(new Question("Q9", "I can analyze problems and break them into smaller parts.", "SKILLS", "A large project seems manageable when split."));
        questions.add(new Question("Q10", "I can learn technical topics quickly.", "SKILLS", "A new tech stack takes you days, not months."));

        // SECTION 3 — Personality / Work Style
        questions.add(new Question("Q11", "I prefer structured work over open-ended work.", "PERSONALITY", "You like clear instructions and documentation."));
        questions.add(new Question("Q12", "I enjoy working in teams.", "PERSONALITY", "A group project is better than working solo."));
        questions.add(new Question("Q13", "I like research and reading technical material.", "PERSONALITY", "A 50-page whitepaper is interesting to you."));
        questions.add(new Question("Q14", "I prefer practical work over theoretical work.", "PERSONALITY", "Hands-on implementation over abstract math."));
        questions.add(new Question("Q15", "I can work patiently on long technical tasks.", "PERSONALITY", "Spending 8 hours fixing one bug is acceptable."));

        // SECTION 4 — Department-specific tendencies
        questions.add(new Question("Q16", "I like working with networks and communication systems.", "SPECIFIC", "Setting up a router or cloud server."));
        questions.add(new Question("Q17", "I am interested in system security and digital defense.", "SPECIFIC", "Encrypting messages so no one can read them."));
        questions.add(new Question("Q18", "I enjoy algorithms and performance optimization.", "SPECIFIC", "Making a function run 10x faster."));
        questions.add(new Question("Q19", "I like databases and organizing information.", "SPECIFIC", "Designing a schema for a library system."));
        questions.add(new Question("Q20", "I enjoy mathematical or scientific computing.", "SPECIFIC", "Simulating weather patterns or physical laws."));

        // SECTION 5 — Preference ranking
        questions.add(new Question("Q21", "I prefer software development more than hardware/infrastructure.", "PREFERENCE", "Coding an app vs. configuring a network."));
        questions.add(new Question("Q22", "I prefer analysis more than implementation.", "PREFERENCE", "Thinking about the 'what' vs 'how'."));
        questions.add(new Question("Q23", "I prefer theory more than hands-on application.", "PREFERENCE", "Math proofs vs. writing code."));
        questions.add(new Question("Q24", "I prefer security more than general development.", "PREFERENCE", "Defending vs building features."));
    }

    public List<DepartmentProfile> getAllDepartments() { return departments; }
    public List<Question> getAllQuestions() { return questions; }
}
