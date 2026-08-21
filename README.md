# 🚀 CRM_Application_Automation_Framework — Hybrid Test Automation Framework

An enterprise-ready **Hybrid Test Automation Framework** built using **Java**, **Selenium WebDriver 4.x**, **TestNG**, **Apache Maven**, and **Apache POI** to automate end-to-end CRM workflows for the **vtiger CRM application** (`http://localhost:8888/`).

---

## 📌 Key Architectural Features

- **Page Object Model (POM):** Encapsulates web elements and UI action methods in dedicated classes (`LoginPage.java`, `Homepage.java`, `ContactsPage.java`, `ContactinfoPage.java`, `OrgPage.java`, `CreateOrgPage.java`, `HeaderInfoPage.java`, `LastName.java`, and `VadlidationofContactsAndOrganistatio0n.java`).
- **Data-Driven Testing (Apache POI):** `ExcelUtility.java` reads test datasets dynamically from `TestData2.xlsx` with version-safe null handling and parameterization.
- **Configuration Loader:** `PropertyFileUtility.java` dynamically fetches browser parameters (`browser: chrome`), application URLs (`http://localhost:8888/`), and user credentials (`admin` / `password`) from `CommonTestData.Properties`.
- **Automated Screenshot Listener:** `ListenersImplements.java` implements TestNG `ITestListener` to automatically capture timestamped PNG failure screenshots into `Errorshots/`.
- **Multi-Suite Runners:** Multiple XML suite runners (`testngRegressionSuite.xml`, `testng_BatchExecutionnew.xml`, `testng_testngCrossBrowserSute.xml`, and `testng_Distributed_prallelSuiteNew.xml`) for single-click execution of regression, batch, cross-browser, and distributed parallel test runs.
- **Generic Utility Helpers:** `WebDriverUtility.java` provides robust synchronization (Explicit Waits), select dropdown handling, Actions class mouse/keyboard interactions, JavaScript Executor, and parent-child window switching.

---

## 🛠️ Technology Stack

| Component | Technology | Version / Tool |
| :--- | :--- | :--- |
| **Language** | Java JDK | 8 / 11 / 17 / 21 |
| **Automation Tool** | Selenium WebDriver | 4.x (4.35.0 / 4.44.0) |
| **Testing Framework** | TestNG | 7.x |
| **Build & Dependency Tool** | Apache Maven | 3.8+ / 3.9+ |
| **Data Reader** | Apache POI (OOXML) | 5.x |
| **Reporting Engine** | ExtentReports / Extent Spark Reporter / TestNG HTML | 5.x |
| **Design Pattern** | Page Object Model (POM) | Hybrid Architecture |
| **Version Control** | Git & GitHub | Master / Main |

---

## 📋 Executed Test Cases

| # | Test Class | Executed Method | Verification Focus | Status |
| :-: | :--- | :--- | :--- | :-: |
| **1** | `TC00Contact01Test.java` | `CreateContact` | Creating Contact & Linking with Organization via Child Window Popup | `PASS` |
| **2** | `TCOrgnisation02Test.java` | `CreateOrg` | Mandatory Organization Creation & Header Info Verification | `PASS` |
| **3** | `TC00Organisation3Test.java` | `CreateOrgWithIndustry` | Organization Creation with Industry Dropdown Selection (`Healthcare`, `Energy`, etc.) | `PASS` |
| **4** | `TC00Organisation4Test.java` | `CreateOrgWithType` | Organization Creation with Type (`Press`, `Analyst`) & Rating Dropdown | `PASS` |

---

## 📂 Project Directory Structure

```
CRM_Application_Automation_Framework/
├── pom.xml                                 # Maven project build configuration & dependencies
├── testng.xml                              # Default parallel execution suite
├── testng_BatchExecutionnew.xml            # Batch execution suite
├── testngRegressionSuite.xml               # Full regression test suite
├── testng_testngCrossBrowserSute.xml       # Cross-browser suite (Chrome, Firefox, Edge)
├── testng_Distributed_prallelSuiteNew.xml  # Distributed parallel execution suite
├── Errorshots/                             # Destination for failure screenshots
├── src/
│   ├── main/java/
│   │   ├── ElementRepository/              # Page Object Model (POM) Classes
│   │   │   ├── LoginPage.java              # Login page locators & action methods
│   │   │   ├── Homepage.java               # Header, modules navigation menu, logout
│   │   │   ├── OrgPage.java                # Organization list & lookup interactions
│   │   │   ├── OrgpagePlus.java            # Quick-create organization modal
│   │   │   ├── CreateOrgPage.java          # Organization creation form fields
│   │   │   ├── ContactsPage.java           # Contacts listing & table actions
│   │   │   ├── ContactinfoPage.java        # Contact creation form fields
│   │   │   ├── HeaderInfoPage.java         # Organization / Contact detail header verification
│   │   │   ├── LastName.java               # Contact search & child window selectors
│   │   │   └── VadlidationofContactsAndOrganistatio0n.java # UI assertions & validation checks
│   │   │
│   │   └── GenericUtility/                 # Reusable Core Framework Utilities
│   │       ├── BaseClass.java              # TestNG lifecycle annotations (@BeforeClass, @BeforeMethod, etc.)
│   │       ├── WebDriverUtility.java       # Waits, dropdowns, actions, alerts, window handling
│   │       ├── ExcelUtility.java           # Read/write test data from Excel (.xlsx) via Apache POI
│   │       ├── PropertyFileUtility.java    # Environment configuration loader (.properties)
│   │       ├── JavaUtility.java            # Random numbers, system date & time formatters
│   │       └── ListenersImplements.java    # ITestListener implementation for auto screenshot capture
│   │
│   └── test/
│       ├── java/
│       │   ├── Contacts/
│       │   │   └── TC00Contact01Test.java        # End-to-end Contact creation & Org linking test
│       │   ├── Organistion/
│       │   │   ├── TCOrgnisation02Test.java      # Mandatory Organization creation test
│       │   │   ├── TC00Organisation3Test.java    # Organization with industry dropdown test
│       │   │   └── TC00Organisation4Test.java    # Organization with type & rating test
│       │   ├── ExtendsSparksReporterImp/         # Custom Extent Spark Report setup
│       │   └── practice/                         # Data provider and test experiments
│       │
│       └── resources/
│           ├── CommonTestData.Properties         # Global config (URL, credentials, browser)
│           └── TestData2.xlsx                    # Parametrized test data sheets
```

---

## 🚀 How to Run the Project

### Prerequisites:
- **Java JDK 8 / 11 / 17 / 21+**
- **Apache Maven 3.6+**
- **Eclipse IDE** or **IntelliJ IDEA**
- **Chrome / Firefox / Edge Browser**
- **vtiger CRM Application** running locally or on server (`http://localhost:8888/`)

### Execution Steps:

1. **Clone the repository:**
   ```bash
   git clone https://github.com/raushankumar000/CRM_Application_Automation_Framework.git
   ```

2. **Open the project in Eclipse IDE / IntelliJ IDEA:**
   - In Eclipse: `File` -> `Import` -> `Existing Maven Projects` -> Browse to project directory -> `Finish`.
   - In IntelliJ: `File` -> `Open` -> Select the `pom.xml` file -> `Open as Project`.

3. **Configure Environment:**
   Update `src/test/resources/CommonTestData.Properties` with your application URL and credentials:
   ```properties
   url=http://localhost:8888/
   username=admin
   password=password
   browser=chrome
   ```

4. **Execute via TestNG XML Suite (Single-Click):**
   - Right-click `testngRegressionSuite.xml` -> **Run As** -> **TestNG Suite**.
   - Right-click `testng_testngCrossBrowserSute.xml` -> **Run As** -> **TestNG Suite** (for Cross-Browser testing).

5. **Execute via Maven Command Line (CLI):**
   ```bash
   # Run full regression suite
   mvn clean test -Dsurefire.suiteXmlFiles=testngRegressionSuite.xml

   # Run cross-browser suite
   mvn clean test -Dsurefire.suiteXmlFiles=testng_testngCrossBrowserSute.xml

   # Run batch execution suite
   mvn clean test -Dsurefire.suiteXmlFiles=testng_BatchExecutionnew.xml
   ```

---

## 📊 Test Reports & Defect Screenshots

- **TestNG HTML Reports:** Available in `test-output/index.html` and `test-output/emailable-report.html`.
- **Extent Spark Report:** Available in `test-output/` or `Reports/` for visual charts, status graphs, and step-by-step logs.
- **Defect Screenshots:** Captured automatically on failure into `Errorshots/`:
  ```
  Errorshots/
  └── ErrorshotsCreateContact [timestamp].png
  ```

---

## 👨‍💻 Author

**Raushan Kumar** — QA Automation Engineer  
- **GitHub:** [@raushankumar000](https://github.com/raushankumar000)  
- **Repository:** [CRM_Application_Automation_Framework](https://github.com/raushankumar000/CRM_Application_Automation_Framework)
