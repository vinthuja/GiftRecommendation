📘 README.md for GiftRecommendation Project
🎁 Gift Recommendation System

The **Gift Recommendation System** is a Spring Boot + MongoDB backend project designed to help users find the best gifts based on categories, interests, and ratings.  
It provides powerful features like gift search, filtering, and automatic recommendations.

---

🚀 Features

⭐ 1. Add New Gifts
- Add gift name  
- Add description  
- Add category (Birthday, Anniversary, Kids, Couples, Friends, etc.)  
- Add price  
- Add photo URL  
- Add rating  

⭐ 2. View All Gifts
- Fetch all gifts stored in MongoDB  
- Supports sorting and filtering  

⭐ 3. Search Gifts
Search by:
- Name  
- Category  
- Keywords  

Example:  
Searching for **“birthday”** shows all birthday gift items.

⭐ 4. Recommendation Engine
The system recommends gifts automatically if:
- Category matches  
- Interests match  
- Price range matches  
- Ratings match  

If **2 or more fields match**, the gift is recommended.

⭐ 5. Update & Delete Gifts
Admin can:
- Update a gift  
- Delete a gift  
- Manage gift data easily

---

🛠️ Technologies Used

- **Java 17**
- **Spring Boot**
- **Spring Data MongoDB**
- **MongoDB Atlas**
- **Postman** for testing

---

📦 Project Structure


GiftRecommendation/
├─ src/main/java/com/example/gift/
│   ├─ controller/
│   ├─ service/
│   ├─ repository/
│   ├─ model/
│   └─ GiftRecommendationApplication.java
├─ src/main/resources/
│   └─ application.properties
└─ pom.xml

---

🧪 API Endpoints

➕ Add Gift  
`POST /api/gifts/add`

📄 View All Gifts  
`GET /api/gifts/all`

 🔍 Search Gifts  
`GET /api/gifts/search?query=keyword`

🎯 Recommendations  
`GET /api/gifts/recommend?category=...&interest=...`

✏️ Update Gift  
`PUT /api/gifts/update/{id}`

🗑️ Delete Gift  
`DELETE /api/gifts/delete/{id}`

---

🔧 How to Run the Project

1. Clone the repository  
   ```bash
   git clone https://github.com/vinthuja/GiftRecommendation.git



Open the project in VS Code or IntelliJ

Add your MongoDB connection inside
src/main/resources/application.properties

Run the Spring Boot application

Test APIs using Postman



📌 Example MongoDB Document
{
  "name": "Custom Photo Frame",
  "category": "Birthday",
  "description": "Personalized frame with custom photos",
  "price": 1500,
  "rating": 4.8,
  "interest": ["photos", "personalized", "memories"],
  "imageUrl": "https://example.com/frame.jpg"
}


👩‍💻 Author
Vinthuja
GitHub: vinthuja
Made with ❤️ for learning and real e-commerce projects.

⭐ Future Improvements

Add AI-based gift recommendation
Add user profile + saved interests
Add frontend (React / React Native)
Add admin dashboard
Add payment integration


🎉 Thank You for Viewing This Project!
If you like the project, please ⭐ star the repository!

