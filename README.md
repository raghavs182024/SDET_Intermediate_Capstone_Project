# NSE Stock Validation Framework

## 📌 Overview
This is a Selenium-based automation framework designed to validate stock information from the [NSE India website](https://www.nseindia.com). It dynamically navigates through the Nifty50 section, accesses individual stock pages via the Heat Map, and extracts key financial metrics such as the 52 Week High and Low.

## 🚀 Key Features
- Automated navigation across multiple browser tabs
- Dynamic interaction with NSE’s Heat Map and stock detail pages
- Extraction and validation of 52 Week High/Low values
- Data-driven execution using TestNG `@DataProvider` and Excel input
- Integrated logging and reporting via SLF4J and Extent Reports

## 📂 Test Data
Test data is sourced from an Excel file containing stock symbols. Each symbol is used to drive a separate test case.

## 🧪 Technologies Used
- Java 11+
- Selenium WebDriver
- TestNG
- Apache POI (Excel integration)
- WebDriverManager
- Extent Reports
- SLF4J + Log4j2

## 📁 Project Structure
- `actions/` – UI interaction logic
- `tests/` – TestNG test cases
- `utils/` – Excel reader and helper utilities
- `resources/` – Test data files (Excel)
- `base/` – Driver and report setup

## 🛠 Execution
Run tests via Maven:
```bash
mvn clean test
