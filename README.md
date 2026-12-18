**Automation Test Framework Web UI and API**

Description:
Project ini dilakukan pada halaman website https://www.demoblaze.com yang berfokus pada Web UI fitur sign up dan login , pengujian Web UI tersebut mencakup skenario input 
valid, invalid, dan kolom input kosong. 

Selain itu terdapat pengujian API menggunakan dummy API https://dummyapi.io/docs/user untuk pengambilan data Get User by ID, 
Create User, Update User, Delete User, serta pengambilan Get List of Tags pada https://dummyapi.io/docs/tag .

Automation Test ini menggunakan ava, Gradle, Selenium WebDriver, Rest Assured, dan Cucumber dengan sintaks Gherkin. Terdapat hasil laporan pengujian dengan format html dan 
json, serta GitHub Actions untuk menjalankan test yang sudah dibuat dengan cara (event) manual trigger dan setiap kali ada Pull Request.

Tools:
1. Java
2. Gradle
3. Selenium WebDriver
4. Cucumber
5. Rest Assured
6. JUnit
7. WebDriver Manager
8. GitHub Actions

Running:
Web UI Test : ./gradlew cucumberWeb
API Test : ./gradlew cucumberApi

Reports:
reports/web-report.html
report/web-report.json
reports/api-report.html
report/api-report.json
