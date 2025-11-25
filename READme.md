# FitoraBase Diet Management Tool
<img src="https://cseegit.essex.ac.uk/25-26-ce201-col/25-26_CE201-col_team26/-/raw/master/diettracker/src/main/resources/static/fitoralogo.png?ref_type=heads" alt="Website Logo" width="150">

## Prerequisites
Install these first before the proceeding

#### Programming Languages
**Java/JDK 21.0.9** - Maven version used in this project is 3.9.11. Please ensure that you have this version of Java in order for the application to work.  

#### IDE's
**VsCode Extensions (Highly Recommended IDE)** 
- [Spring Boot Extension Pack](https://code.visualstudio.com/docs/java/java-spring-boot)
- [Maven For Java](https://code.visualstudio.com/docs/java/java-build#_maven)

**Eclipse MarketPlace**
* [Spring Boot/tools](https://www.eclipse.org/community/eclipse_newsletter/2018/february/springboot.php)
* Maven is already in built 

**JetBrains Marketplace (IntellIJ)**
* [Spring Boot (Latest Version)](https://plugins.jetbrains.com/plugin/20211-spring-boot)
* Maven is already in-built

### How to Start (Terminal)

1. Open your IDE and create a project/folder

2. Open your terminal and clone the repository:

    ```powershell
    git clone https://cseegit.essex.ac.uk/25-26-ce201-col/25-26_CE201-col_team26.git
    ```

2. Navigate to the `diettracker` directory (copy in order):

    ```powershell
    cd 25-26_CE201-col_team26
    ```

    ```powershell
    cd diettracker
    ```

4. Run the backend (run first):

    ```powershell
    mvn spring-boot:run
    ```

    It should read at the end

    `
    2025-11-25T04:56:51.484Z  INFO 12300 --- [           main] c.t.diettracker.DietBackendApplication   : Started DietBackendApplication in 5.444 seconds (process running for 6.149)
    `

5. Run the frontend (start a new powershell terminal):

    ```powershell
    start "C:\Users\kelvi\Downloads\School Subjects\Year 2\Team Project Challenge\Gitlab Repository Access\25-26_CE201-col_team26\diettracker\src\main\resources\static\Homepage.html"
    ```

