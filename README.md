# 🛒 Product Scraper using Java

## 📌 Project Overview
This project is a **Java-based Product Scraper** developed as part of **Task 4** of my Software Development Internship at SkillCraft Technology.

The application extracts product information such as **product name, price, and rating** from an e-commerce website using web scraping techniques and stores the extracted data in a structured **CSV file**.

It also provides a **Graphical User Interface (GUI)** built with Java Swing for better user interaction.

---

## ✨ Features
- 🔍 Scrapes product details from an e-commerce website
- 📦 Extracts:
  - Product Name
  - Product Price
  - Product Rating
- 🖥 Displays data in a Java Swing table
- 📁 Exports scraped data into CSV format
- 📊 Shows total number of products fetched
- 🎨 Clean and user-friendly GUI

---

## 🛠 Tech Stack
- **Java**
- **Java Swing**
- **JSoup** (for Web Scraping)
- **CSV File Handling**
- **Git & GitHub**

---

## 📂 Project Structure
```bash
Product-Scraper/
│
├── WebScraper.java
├── Product.java
├── ProductScraperGUI.java
├── CSVExporter.java
├── products.csv
├── jsoup-1.22.2.jar
└── OUTPUT/
```

---

## ⚙ How It Works

### Step 1: Enter Website URL
Provide the e-commerce website URL in the input field.

Example:
```bash
https://books.toscrape.com/
```

### Step 2: Fetch Products
Click **Fetch Products** to scrape product details.

The application collects:
- Product Names
- Product Prices
- Product Ratings

### Step 3: View Results
The extracted products are displayed in the GUI table.

### Step 4: Export CSV
Click **Export CSV** to save the data locally.

---

## 📸 Output Screenshots

### 🖥 Home Screen
Shows the Product Scraper GUI with URL input field and action buttons.

![Home Screen](OUTPUT/homescreen.png)

---

### 📊 Scraped Products / CSV Export
Displays fetched product details and successful CSV export.

![Output](OUTPUT/output2.png)

---

## 🌐 Sample Website Used
This project was tested using:

**Books to Scrape**  
A demo website designed for web scraping practice.

```bash
https://books.toscrape.com/
```

---

## 📚 Concepts Learned
Through this project, I improved my understanding of:

- Web Scraping
- HTML Parsing
- Java GUI Development
- Event Handling
- File Handling
- Debugging
- Git & GitHub Workflow

---

## 🚀 Future Enhancements
- Support multiple e-commerce websites
- Add search/filter options
- Export to Excel format
- Add product images
- Implement sorting by price/rating

---

## 👩‍💻 Author
**Kommireddy Neelamrutha**  

---
