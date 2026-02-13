# Basic Selenium WebDriver Assignment

## Purpose

This project demonstrates basic browser automation using Selenium WebDriver in Java.

The script performs the following actions:

1. Opens a Chromium/Chrome browser.
2. Navigates to https://www.wikipedia.org
3. Validates that the page title contains "Wikipedia".
4. Takes a screenshot and saves it as `homepage.png`.
5. Closes the browser.

---

## How the Script Works

- Selenium WebDriver initializes the ChromeDriver.
- The browser opens and loads the Wikipedia homepage.
- The script checks if the page title contains the word "Wikipedia".
- A screenshot of the homepage is captured and saved in the project root directory.
- Finally, the browser is closed using `driver.quit()`.

---

## Challenges Faced

- Ensuring the browser version matched the ChromeDriver version.
- Setting up Selenium dependencies using Maven.
- Handling minor runtime warnings during execution.

---

## How to Execute

1. Clone the repository.
2. Navigate into the project directory.
3. Run:

   ```bash
   mvn compile  
   mvn exec:java -Dexec.mainClass="com.assignment.App"
   ```

4. After execution, `homepage.png` will be saved in the project folder.

---

# Prerequisites & Installation Guide

Before running this project, ensure the following tools are installed.

---

## 1 Java (JDK)

### Check if Java is Installed

**Linux / macOS:**
```bash
java -version
```

**Windows (Command Prompt):**
```cmd
java -version
```

If installed, it will display the Java version.

### Install Java

**Arch Linux:**
```bash
sudo pacman -S jdk-openjdk
```

**Ubuntu/Debian:**
```bash
sudo apt install openjdk-17-jdk
```

**Windows:**
1. Download JDK from: https://www.oracle.com/java/technologies/downloads/
2. Install it.
3. Add Java to PATH if required.
4. Restart Command Prompt.
5. Verify using:
```cmd
java -version
```

---

## 1 Maven

### Check if Maven is Installed

```bash
mvn -version
```

### Install Maven

**Arch Linux:**
```bash
sudo pacman -S maven
```

**Ubuntu/Debian:**
```bash
sudo apt install maven
```

**Windows:**
1. Download from: https://maven.apache.org/download.cgi
2. Extract it.
3. Add the `bin` folder to System PATH.
4. Verify:
```cmd
mvn -version
```

---

## 3 Chrome / Chromium Browser

### Check Installed Version

**Linux:**
```bash
chromium --version
```
or
```bash
google-chrome --version
```

**Windows:**
Open Chrome → Help → About Google Chrome

---

## 4 ChromeDriver

ChromeDriver version must match the browser major version.

### Check Version

```bash
chromedriver --version
```

### Download ChromeDriver

Download from: https://chromedriver.chromium.org/downloads

Make sure the major version matches your Chrome/Chromium version.

After downloading:

**Linux:**
- Extract the file.
- Move it to `/usr/bin` or add its location to PATH.

**Windows:**
- Extract the file.
- Place it in a folder.
- Add that folder to System PATH.

Verify installation:
```bash
chromedriver --version
```
