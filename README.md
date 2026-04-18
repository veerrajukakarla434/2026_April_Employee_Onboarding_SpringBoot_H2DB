# Getting Started

### Reference Documentation
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/4.0.5/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/4.0.5/maven-plugin/build-image.html)

### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM.
While most of the inheritance is fine, it also inherits unwanted elements like `<license>` and `<developers>` from the parent.
To prevent this, the project POM contains empty overrides for these elements.
If you manually switch to a different parent and actually want the inheritance, you need to remove those overrides.

* H2 Console: http://localhost:8080/h2-console
* Swagger UI: http://localhost:8080/swagger-ui.html

⚠️ Important Note about data.sql
Since we're using spring.jpa.hibernate.ddl-auto=create-drop in application.properties, the database schema will be created fresh each time you start the application, and the data.sql file will populate it with sample data.
If you don't want sample data, simply:

Delete the data.sql file, OR
Comment out all the INSERT statements


Verification Steps:

Start your Spring Boot application
Access H2 Console: http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:onboardingdb
Username: sa
Password: (leave blank)


Run queries to verify:

sql   SELECT * FROM EMPLOYEES;
SELECT * FROM WORK_HISTORIES;

Test via Swagger UI: http://localhost:8080/swagger-ui.html

Try GET /api/v1/employees to see all employees
Try GET /api/v1/employees/1 to get employee with ID 1


```Script
 AI Script for Culaude Code
 Project : Employee onboarding application using ReactJS-18, with wizard having 3 component (profile, work history, review submit)
Use Tech stack: Spring Boot With H2 Database, ReactJS and typescript and Metrical UI (MUI)

Steps: 
- Develope onboarding application using layered architecture. 
- Built reusable React components reducing UI development in a better way Prepare & Give one by one clearly and also use Open API for Rest API's
- Use reusable CSS/MUI components also
- use best way to handle statemenagement (use UseContext/Context AP)
- use react patterns where it required in a best way it should be understandable, axios for api calls.
- use properly  
- Use React Hooks, and Forms properly 
- use helper classes OR util classes to handle/transform DB entities to response objects properly
- Use Service classes as interfaces to have only action methods and use serviceImpl 's to implements  clearly & Give one by one clearly
 Give one by one clearly Give with folder structures/project structure One by one First Backend then Frontend
```

