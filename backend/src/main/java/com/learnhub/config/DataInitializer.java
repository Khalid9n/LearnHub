package com.learnhub.config;

import com.learnhub.entity.Course;
import com.learnhub.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CourseRepository courseRepository;

    @Override
    public void run(String... args) {
        if (courseRepository.count() == 0) {
            initializeCourses();
        }
    }

    private void initializeCourses() {
        // Course 1: Web Development
        Course course1 = new Course();
        course1.setTitle("Complete Web Development Bootcamp");
        course1.setInstructor("Dr. Angela Yu");
        course1.setPrice(new BigDecimal("49.99"));
        course1.setRating(4.7);
        course1.setStudents(125000);
        course1.setDuration("52 hours");
        course1.setImage("https://images.unsplash.com/photo-1498050108023-c5249f4df085?w=400&h=250&fit=crop");
        course1.setDescription("Learn HTML, CSS, JavaScript, Node.js, React, MongoDB and more! Build real-world projects and become a full-stack developer.");
        course1.setCategory("Web Development");
        course1.setTopics(Arrays.asList(
                "HTML5 & CSS3 Fundamentals",
                "JavaScript ES6+ Programming",
                "React & Redux Framework",
                "Node.js & Express Backend",
                "MongoDB Database Design",
                "RESTful API Development"
        ));

        // Course 2: Python for Data Science
        Course course2 = new Course();
        course2.setTitle("Python for Data Science and Machine Learning");
        course2.setInstructor("Jose Portilla");
        course2.setPrice(new BigDecimal("39.99"));
        course2.setRating(4.6);
        course2.setStudents(98000);
        course2.setDuration("36 hours");
        course2.setImage("https://images.unsplash.com/photo-1526379095098-d400fd0bf935?w=400&h=250&fit=crop");
        course2.setDescription("Master Python programming and data analysis with NumPy, Pandas, Matplotlib, and Machine Learning algorithms.");
        course2.setCategory("Data Science");
        course2.setTopics(Arrays.asList(
                "Python Programming Basics",
                "NumPy & Pandas Libraries",
                "Data Visualization with Matplotlib",
                "Machine Learning Fundamentals",
                "Statistical Analysis Techniques",
                "Real-World Data Projects"
        ));

        // Course 3: UI/UX Design
        Course course3 = new Course();
        course3.setTitle("UI/UX Design Masterclass");
        course3.setInstructor("Daniel Schifano");
        course3.setPrice(new BigDecimal("44.99"));
        course3.setRating(4.8);
        course3.setStudents(67000);
        course3.setDuration("28 hours");
        course3.setImage("https://images.unsplash.com/photo-1561070791-2526d30994b5?w=400&h=250&fit=crop");
        course3.setDescription("Learn user interface and user experience design from scratch. Master Figma, design thinking, wireframing, and prototyping.");
        course3.setCategory("Design");
        course3.setTopics(Arrays.asList(
                "Design Principles & Theory",
                "Figma Mastery & Prototyping",
                "User Research Methods",
                "Wireframing & User Flows",
                "Design Systems Creation",
                "Portfolio Building"
        ));

        // Course 4: Machine Learning
        Course course4 = new Course();
        course4.setTitle("Machine Learning A-Z: AI, Python & R");
        course4.setInstructor("Hadelin de Ponteves");
        course4.setPrice(new BigDecimal("54.99"));
        course4.setRating(4.5);
        course4.setStudents(156000);
        course4.setDuration("44 hours");
        course4.setImage("https://images.unsplash.com/photo-1555949963-aa79dcee981c?w=400&h=250&fit=crop");
        course4.setDescription("Master Machine Learning with Python and R. Deep Learning, Computer Vision, NLP, and more advanced AI techniques.");
        course4.setCategory("Machine Learning");
        course4.setTopics(Arrays.asList(
                "Supervised Learning Algorithms",
                "Unsupervised Learning Methods",
                "Deep Learning & Neural Networks",
                "Computer Vision Applications",
                "Natural Language Processing",
                "Model Deployment Strategies"
        ));

        // Course 5: Digital Marketing
        Course course5 = new Course();
        course5.setTitle("Complete Digital Marketing Course");
        course5.setInstructor("Phil Ebiner");
        course5.setPrice(new BigDecimal("29.99"));
        course5.setRating(4.4);
        course5.setStudents(89000);
        course5.setDuration("24 hours");
        course5.setImage("https://images.unsplash.com/photo-1460925895917-afdab827c52f?w=400&h=250&fit=crop");
        course5.setDescription("Master SEO, Social Media Marketing, Email Marketing, Google Ads, and Analytics. Grow your business online effectively.");
        course5.setCategory("Marketing");
        course5.setTopics(Arrays.asList(
                "SEO & Search Marketing",
                "Social Media Strategy",
                "Google Ads & PPC",
                "Email Marketing Campaigns",
                "Content Marketing",
                "Analytics & Conversion"
        ));

        // Course 6: Java Spring Boot
        Course course6 = new Course();
        course6.setTitle("Java Spring Boot Essentials");
        course6.setInstructor("Chad Darby");
        course6.setPrice(new BigDecimal("39.99"));
        course6.setRating(4.6);
        course6.setStudents(72000);
        course6.setDuration("40 hours");
        course6.setImage("https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=400&h=250&fit=crop");
        course6.setDescription("Build enterprise Java applications with Spring Boot, Spring MVC, Spring Data JPA, Hibernate, and Microservices architecture.");
        course6.setCategory("Backend Development");
        course6.setTopics(Arrays.asList(
                "Spring Boot Fundamentals",
                "REST API Development",
                "Spring Data JPA & Hibernate",
                "Spring Security Implementation",
                "Microservices Architecture",
                "Testing & Deployment"
        ));

        // Course 7: React JS
        Course course7 = new Course();
        course7.setTitle("React JS - The Complete Guide 2024");
        course7.setInstructor("Maximilian Schwarzmüller");
        course7.setPrice(new BigDecimal("49.99"));
        course7.setRating(4.7);
        course7.setStudents(142000);
        course7.setDuration("48 hours");
        course7.setImage("https://images.unsplash.com/photo-1633356122544-f134324a6cee?w=400&h=250&fit=crop");
        course7.setDescription("Master React with Hooks, Redux, React Router, Next.js and build amazing single-page applications with modern practices.");
        course7.setCategory("Frontend Development");
        course7.setTopics(Arrays.asList(
                "React Fundamentals & JSX",
                "Hooks & Context API",
                "Redux Toolkit & State Management",
                "React Router & Navigation",
                "Next.js Framework",
                "Testing & Best Practices"
        ));

        // Course 8: Cloud Computing
        Course course8 = new Course();
        course8.setTitle("AWS Cloud Computing Masterclass");
        course8.setInstructor("Stephane Maarek");
        course8.setPrice(new BigDecimal("59.99"));
        course8.setRating(4.8);
        course8.setStudents(95000);
        course8.setDuration("56 hours");
        course8.setImage("https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=400&h=250&fit=crop");
        course8.setDescription("Master AWS Cloud - EC2, S3, RDS, Lambda, and more. Prepare for AWS Solutions Architect certification with hands-on projects.");
        course8.setCategory("Cloud Computing");
        course8.setTopics(Arrays.asList(
                "AWS Cloud Fundamentals",
                "EC2 & VPC Networking",
                "S3 & CloudFront CDN",
                "RDS & DynamoDB Databases",
                "Lambda & Serverless",
                "DevOps on AWS"
        ));

        // Course 9: Cyber Security
        Course course9 = new Course();
        course9.setTitle("Complete Cyber Security & Ethical Hacking");
        course9.setInstructor("Zaid Sabih");
        course9.setPrice(new BigDecimal("64.99"));
        course9.setRating(4.7);
        course9.setStudents(78000);
        course9.setDuration("62 hours");
        course9.setImage("https://images.unsplash.com/photo-1550751827-4bd374c3f58b?w=400&h=250&fit=crop");
        course9.setDescription("Learn penetration testing, network security, web application security, and ethical hacking from scratch to advanced level.");
        course9.setCategory("Cyber Security");
        course9.setTopics(Arrays.asList(
                "Network Security Fundamentals",
                "Penetration Testing Methods",
                "Web Application Security",
                "Wireless Network Hacking",
                "Cryptography & Encryption",
                "Security Tools & Practices"
        ));

        // Course 10: Mobile App Development
        Course course10 = new Course();
        course10.setTitle("iOS & Android App Development with Flutter");
        course10.setInstructor("Angela Yu");
        course10.setPrice(new BigDecimal("47.99"));
        course10.setRating(4.6);
        course10.setStudents(83000);
        course10.setDuration("45 hours");
        course10.setImage("https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?w=400&h=250&fit=crop");
        course10.setDescription("Build beautiful native mobile apps for iOS and Android using Flutter and Dart. From beginner to app store deployment.");
        course10.setCategory("Mobile Development");
        course10.setTopics(Arrays.asList(
                "Flutter & Dart Basics",
                "UI Design & Widgets",
                "State Management",
                "API Integration & Firebase",
                "Local Storage & Databases",
                "App Store Deployment"
        ));

        // Save all courses
        courseRepository.saveAll(Arrays.asList(
                course1, course2, course3, course4, course5,
                course6, course7, course8, course9, course10
        ));

        System.out.println("✅ Successfully initialized 10 courses!");
    }
}