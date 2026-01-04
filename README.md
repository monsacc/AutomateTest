### OrangeHRM Automate Testing Framework
Automation testing project for OrangeHRM Demo site using Selenium WebDriver, Java, and TestNG.

#### 🛠 Tools & Technologies
- **Language:** Java (JDK 17)
- **Framework:** Selenium WebDriver
- **Test Runner:** TestNG
- **Design Pattern:** Page Object Model (POM)
- **Reporting:** Extent Reports 5
- **Build Tool:** Maven

#### 📂 Project Structure
- `src/pages/java/pages`: Page Objects (Locators & Methods)
- `src/test/java/tests`: Test Scripts
- `src/main/resources`: Configuration files
- `utils`: Listeners & Utilities

#### 🚀 How to Run
1. Clone this repository.
2. Open `src/main/resources/config.properties` to check configurations.
3. Run `testng.xml` as TestNG Suite.
4. Check reports at `test-output/ExtentReport.html`.

#### 🧪 Test Scenarios Covered
1. Login (Positive & Negative)
2. PIM (Add Employee)
3. Admin (Search User)
4. Data-Driven Testing implementation