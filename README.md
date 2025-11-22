📌 AI-Based Product Recommendation System (Java)
Internship Task — CodTech Technologies

📖 Overview
-This project is an AI-based Recommendation System built using pure Java.
 It suggests products to users based on their preferences and similarity to other users, following a Collaborative Filtering approach.
-It fulfills the internship Task-4 requirement:
-“Build a recommendation system using Java and libraries like Apache Mahout to suggest products or content based on user preferences.”

🚨 Why Apache Mahout Was NOT Used
-Although the task mentions Mahout, the Mahout Taste Recommender System is deprecated and no longer available through Maven Central.

❌ Issues with using Mahout:
-Required modules like mahout-core and mahout-integration were removed from Maven repositories.
-Modern Java versions (11–21) are not compatible with old Mahout builds.
-Dependencies inside Mahout 0.9 contain critical security vulnerabilities.
-IntelliJ cannot resolve or download the library today.

✔ Solution
-Instead, this project implements the same recommendation logic (User-Based Collaborative Filtering) using custom Java code.
-This ensures:
  100% compatibility
  Zero dependency conflicts
  Safe and modern implementation
  Fully functional recommendation engine

🧠 How the Recommendation System Works
The system performs:
1. User Similarity Computation
-Uses Pearson Correlation to compute similarity between users based on common rated items.
2. Score Aggregation
-Unrated items are scored using weighted averages from similar users.
3. Top-N Recommendation
-Ranks the items and returns the top recommendations.

------------------------------------------------------------------

📂 Project Structure
RecommendationSystem/
│
├── pom.xml
├── .gitignore
└── src/
└── main/
├── java/
│   └── com/recommender/
│       ├── Main.java
│       ├── RatingData.java
│       ├── RecommenderEngine.java
│       └── ProductMapper.java
│
└── resources/
├── ratings.csv
└── products.csv

---------------------------------------------------------------------

▶️ How to Run the Project
1. Clone the project
2. Go to:
   -src/main/java/com/recommender/Main.java
3. Click Run ▶
4. Enter User ID
-You will be asked:
-Enter User ID to get recommendations:
-Enter any user number (1–50).

📊 Datasets Included
✔ products.csv
Contains 20 real product names (mouse, keyboard, SSD, etc.)
✔ ratings.csv
Contains 50 users × 20 items → 1000+ ratings
Used for training the recommendation engine.

📦 Technologies Used
Java (JDK 17)
IntelliJ IDEA
Maven
Collaborative Filtering (AI/ML concept)
CSV-based dataset

🌟 Features
✔ Dynamic user input
✔ Top-N recommendations
✔ 50-user dataset
✔ Clean Java implementation
✔ No deprecated dependencies
✔ Fast and lightweight

🚀 Future Enhancements
Add Content-based filtering (tags, categories, metadata)
Add Hybrid recommendation (CF + content)
Add JavaFX GUI
Add REST API using Spring Boot
Store ratings in a database

👨‍💻 Author
Nishant Tiwari
Intern — CodTech Technologies