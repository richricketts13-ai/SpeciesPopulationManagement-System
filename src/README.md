🌿 Species Population Management System

📌 Overview

This is a Java-based console application that allows users to manage and analyze species population data.
The system supports tracking species information, monitoring population changes over time, and performing various analytical operations such as growth rate calculations and population statistics.

⸻

🚀 Features

🐾 Species Management
	•	Add new species
	•	Remove species
	•	Update population
	•	View all species
	•	Search species by name

🔍 Filtering
	•	Filter species by habitat
	•	Filter species by conservation status
	•	Sort species by growth rate

📈 Growth Analysis
	•	Calculate growth rate for a species
	•	View species with positive growth
	•	View species with negative growth
	•	Find maximum and minimum growth rates
	•	Display top N species by growth rate

📊 Population Analysis
	•	Average population of all species
	•	Average population of a specific species (based on history)
	•	Maximum and minimum population
	•	Earliest and latest population records
	•	Top N species by population

⸻

🧠 Concepts Used
	•	Object-Oriented Programming (OOP)
	•	Classes and Encapsulation
	•	Enums (Conservation Status)
	•	Collections:
	•	ArrayList
	•	HashMap
	•	Iteration and Control Flow
	•	Sorting with Comparator
	•	Lambda Expressions & Method References
	•	Time-based data tracking using LocalDate

⸻

🛠️ How It Works
	•	Each species stores its population history using a HashMap<LocalDate, Integer>
	•	Population updates automatically record timestamps
	•	Analytical methods process this historical data to calculate:
	•	Growth rates
	•	Averages
	•	Trends over time

⸻

▶️ How to Run
	1.	Clone the repository:

git clone <your-repo-link>

	2.	Open in VS Code or any Java IDE
	3.	Compile and run:

javac SpeciesApp.java
java SpeciesApp


⸻

💡 Example Use Case
	•	Track marine species like sharks, dolphins, and coral reefs
	•	Monitor how populations change over time
	•	Identify species with declining or increasing trends

⸻

🔮 Future Improvements
	•	Add file saving/loading (persistence)
	•	Improve input validation (try/catch for enums)
	•	Add graphical interface (GUI)
	•	Extend to full ecosystem simulation (predator-prey relationships)

⸻

📚 Author

Richard Ricketts

⸻

