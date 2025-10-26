# Job Portal Web Application

A full-stack web application built with **Spring Boot** and **JSP** for managing job postings. This project demonstrates MVC architecture, form handling, and in-memory data storage.

## 🚀 Features

- **Add New Jobs**: Post job openings with details like profile, description, experience, and tech stack
- **View All Jobs**: Browse all posted job listings in a clean, organized interface
- **Home Dashboard**: Landing page with navigation to all features
- **Responsive UI**: Bootstrap-powered design that works on all devices

## 🛠️ Technologies Used

### Backend
- **Spring Boot 3.5.7** - Core framework
- **Spring Web MVC** - Web layer and routing
- **Lombok** - Reduces boilerplate code
- **Java 21** - Programming language

### Frontend
- **JSP (JavaServer Pages)** - Server-side templating
- **JSTL 3.0** - JSP Standard Tag Library
- **Bootstrap 5.3.2** - UI framework
- **HTML5/CSS3** - Markup and styling

### Server
- **Apache Tomcat 10.1.48** (Embedded) - Servlet container

## 📁 Project Structure

```
jobapp/
├── src/
│   ├── main/
│   │   ├── java/com/barik/jobapp/
│   │   │   ├── JobappApplication.java      # Main Spring Boot application
│   │   │   ├── JobController.java          # MVC Controller
│   │   │   ├── model/
│   │   │   │   └── JobPost.java            # Data model
│   │   │   ├── service/
│   │   │   │   └── JobService.java         # Business logic layer
│   │   │   └── repo/
│   │   │       └── JobRepo.java            # Data access layer
│   │   ├── resources/
│   │   │   └── application.properties      # App configuration
│   │   └── webapp/
│   │       ├── views/
│   │       │   ├── home.jsp                # Home page
│   │       │   ├── addjob.jsp              # Add job form
│   │       │   ├── success.jsp             # Job submission success
│   │       │   └── viewalljobs.jsp         # List all jobs
│   │       ├── style.css                   # Custom styles
│   │       └── style1.css
│   └── test/
│       └── java/com/barik/jobapp/
│           └── JobappApplicationTests.java
├── pom.xml                                  # Maven dependencies
└── README.md
```

## 🔧 Prerequisites

Before running this application, ensure you have:

- **Java Development Kit (JDK) 21** or higher
- **Apache Maven 3.6+**
- **Git** (optional, for cloning)

## 📦 Installation & Setup

### 1. Clone the Repository

```bash
git clone <your-repo-url>
cd jobapp
```

Or download and extract the ZIP file.

### 2. Build the Project

```bash
mvn clean install
```

This will:
- Download all dependencies
- Compile the source code
- Run tests
- Package the application

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on **http://localhost:8080**

## 🌐 Accessing the Application

Once the server is running, open your browser and navigate to:

- **Home Page**: http://localhost:8080/ or http://localhost:8080/home
- **Add Job**: http://localhost:8080/addjob
- **View All Jobs**: http://localhost:8080/viewalljobs

## 📝 Usage Guide

### Adding a New Job

1. Navigate to the **Add Job** page
2. Fill in the required fields:
   - **Post ID**: Unique identifier for the job
   - **Post Profile**: Job title (e.g., "Java Developer")
   - **Post Description**: Detailed job description
   - **Required Experience**: Years of experience needed
   - **Tech Stack**: Select one or more technologies (hold Ctrl/Cmd for multiple selections)
3. Click **Submit**
4. You'll be redirected to a success page showing the job details

### Viewing All Jobs

1. Click on **All Jobs** in the navigation bar
2. Browse through the list of available job postings
3. Each job card displays:
   - Job title/profile
   - Description
   - Required experience
   - Tech stack requirements

## ⚙️ Configuration

### Application Properties

Located in `src/main/resources/application.properties`:

```properties
spring.application.name=jobapp
spring.mvc.view.prefix=/views/
spring.mvc.view.suffix=.jsp
server.port=8080
```

### Customization

- **Change Port**: Modify `server.port` in `application.properties`
- **Database Integration**: Currently uses in-memory storage. Can be extended to use JPA/Hibernate with MySQL/PostgreSQL
- **Styling**: Modify `src/main/webapp/style.css` and `style1.css`

## 🏗️ Architecture

### MVC Pattern

```
Client Request
     ↓
JobController (Controller Layer)
     ↓
JobService (Service Layer)
     ↓
JobRepo (Repository Layer)
     ↓
In-Memory Storage
```

### Key Components

1. **JobPost Model**: POJO with Lombok annotations for data representation
2. **JobController**: Handles HTTP requests and routes to appropriate views
3. **JobService**: Business logic layer (can be extended with validation, etc.)
4. **JobRepo**: Data access layer with in-memory ArrayList storage

## 🧪 Running Tests

```bash
mvn test
```

## 📦 Building for Production

Create a standalone JAR file:

```bash
mvn clean package
```

Run the JAR:

```bash
java -jar target/jobapp-0.0.1-SNAPSHOT.jar
```

## 🐛 Troubleshooting

### Common Issues

**Issue**: White-label error page (500)
- **Solution**: Ensure JSP files are in `src/main/webapp/views/` and field names in forms match the model class

**Issue**: Application won't start - Port already in use
- **Solution**: Change the port in `application.properties` or kill the process using port 8080

**Issue**: JSP pages not rendering
- **Solution**: Verify `tomcat-jasper` dependency is in `pom.xml` and view prefix/suffix are correctly configured

**Issue**: NullPointerException in service layer
- **Solution**: Ensure `@Autowired` is on the field, not on the method

## 🔮 Future Enhancements

- [ ] Add database persistence (MySQL/PostgreSQL)
- [ ] Implement Spring Data JPA
- [ ] Add user authentication and authorization
- [ ] Implement job search and filtering
- [ ] Add pagination for job listings
- [ ] REST API endpoints
- [ ] Unit and integration tests
- [ ] Docker containerization
- [ ] File upload for job descriptions/resumes

## 👤 Author

**Barik**

## 📄 License

This project is open source and available for educational purposes.

## 🙏 Acknowledgments

- Spring Boot Documentation
- Bootstrap Framework
- Telusko YouTube Channel (for the tutorial)

---

**Happy Coding! 🚀**
