package com.mcqportal.config;

import com.mcqportal.entity.Question;
import com.mcqportal.entity.Role;
import com.mcqportal.entity.User;
import com.mcqportal.repository.QuestionRepository;
import com.mcqportal.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, QuestionRepository questionRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.questionRepository = questionRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@fic.com")) {
            User admin = new User();
            admin.setFullname("FIC Administrator");
            admin.setEmail("admin@fic.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ROLE_ADMIN);
            userRepository.save(admin);
        }
        if (questionRepository.countByCategoryIgnoreCase("Cybersecurity") < 50) {
            seedCybersecurity();
        }
        if (questionRepository.countByCategoryIgnoreCase("Web Development") < 50) {
            seedWebDevelopment();
        }
    }

    private void seedCybersecurity() {
        add("Cybersecurity", "What is phishing?", "A network cable", "A fraudulent attempt to steal information", "A firewall rule", "A backup method", "B");
        add("Cybersecurity", "Which security principle gives users only the access they need?", "Least privilege", "Open access", "Full control", "Public sharing", "A");
        add("Cybersecurity", "What does MFA stand for?", "Main File Access", "Multi-Factor Authentication", "Managed Firewall Application", "Manual Fraud Alert", "B");
        add("Cybersecurity", "Which protocol is commonly used for secure web browsing?", "HTTP", "FTP", "HTTPS", "Telnet", "C");
        add("Cybersecurity", "What is malware?", "Helpful software", "Malicious software", "Database software", "Cloud storage", "B");
        add("Cybersecurity", "Which tool filters incoming and outgoing network traffic?", "Compiler", "Firewall", "Text editor", "Browser", "B");
        add("Cybersecurity", "What is ransomware?", "Software that encrypts files and demands payment", "A password manager", "A network switch", "An antivirus update", "A");
        add("Cybersecurity", "Which password is strongest?", "123456", "password", "Selva@2026#Portal", "qwerty", "C");
        add("Cybersecurity", "What is encryption?", "Deleting files", "Converting data into unreadable form without a key", "Renaming folders", "Compressing images", "B");
        add("Cybersecurity", "What is a vulnerability?", "A security weakness", "A backup copy", "A strong password", "A trusted certificate", "A");
        add("Cybersecurity", "Which attack floods a service with traffic?", "SQL injection", "DDoS", "Phishing", "Spoofing", "B");
        add("Cybersecurity", "What does VPN stand for?", "Virtual Private Network", "Verified Public Node", "Visual Packet Number", "Virtual Program Name", "A");
        add("Cybersecurity", "Which one is an authentication factor?", "Something you know", "Something you print", "Something you delete", "Something you compile", "A");
        add("Cybersecurity", "What is social engineering?", "Manipulating people to reveal information", "Building websites", "Writing CSS", "Testing hardware speed", "A");
        add("Cybersecurity", "Which header helps prevent clickjacking?", "X-Frame-Options", "Content-Length", "User-Agent", "Host", "A");
        add("Cybersecurity", "What is SQL injection?", "Injecting malicious SQL into input fields", "Installing MySQL", "Creating a database", "Exporting a table", "A");
        add("Cybersecurity", "Which practice protects stored passwords?", "Plain text storage", "Hashing with salt", "Emailing passwords", "Using one password", "B");
        add("Cybersecurity", "What is a zero-day vulnerability?", "A known fixed issue", "A vulnerability unknown to the vendor", "A daily backup", "A disabled account", "B");
        add("Cybersecurity", "Which port is default for HTTPS?", "21", "22", "80", "443", "D");
        add("Cybersecurity", "What is the CIA triad?", "Confidentiality, Integrity, Availability", "Code, Internet, Access", "Control, Identity, Audit", "Cloud, Input, API", "A");
        add("Cybersecurity", "Which is a common password attack?", "Brute force", "Responsive design", "Code minifying", "Image cropping", "A");
        add("Cybersecurity", "What does IDS stand for?", "Intrusion Detection System", "Internet Data Script", "Internal Design Service", "Input Delivery Server", "A");
        add("Cybersecurity", "What does IPS stand for?", "Intrusion Prevention System", "Internet Password Service", "Internal Packet Script", "Input Processing Server", "A");
        add("Cybersecurity", "What is a security patch?", "An update that fixes security issues", "A browser theme", "A CSS class", "A database row", "A");
        add("Cybersecurity", "Which command-line tool tests network reachability?", "ping", "paint", "print", "pause", "A");
        add("Cybersecurity", "What is a Trojan?", "Malware disguised as legitimate software", "A firewall model", "A secure protocol", "A database engine", "A");
        add("Cybersecurity", "Which file permission concept controls who can read or write?", "Access control", "Color grading", "SEO ranking", "Page routing", "A");
        add("Cybersecurity", "What is spoofing?", "Pretending to be another trusted source", "Backing up data", "Scanning CSS", "Creating a view", "A");
        add("Cybersecurity", "Which is safer on public Wi-Fi?", "Using a VPN", "Disabling passwords", "Sharing OTP", "Opening unknown links", "A");
        add("Cybersecurity", "What is a digital certificate used for?", "Verifying identity and enabling trust", "Editing photos", "Counting users", "Styling buttons", "A");
        add("Cybersecurity", "Which is an example of sensitive data?", "Credit card number", "Public logo", "CSS color", "Website title", "A");
        add("Cybersecurity", "What is endpoint security?", "Protecting devices like laptops and phones", "Designing landing pages", "Building charts", "Writing HTML", "A");
        add("Cybersecurity", "Which attack tries many passwords quickly?", "Brute-force attack", "Cache warming", "Lazy loading", "Responsive testing", "A");
        add("Cybersecurity", "What should you do with suspicious email links?", "Click immediately", "Ignore checks", "Verify before opening", "Forward password", "C");
        add("Cybersecurity", "What is hashing?", "One-way transformation of data", "Two-way file download", "Image rendering", "Network cabling", "A");
        add("Cybersecurity", "Which is a secure coding practice?", "Validate user input", "Trust all input", "Disable logging", "Expose secrets", "A");
        add("Cybersecurity", "What is XSS?", "Cross-Site Scripting", "Extra Secure Server", "XML Style Sheet", "External System Sync", "A");
        add("Cybersecurity", "Which cookie flag helps protect cookies from JavaScript access?", "HttpOnly", "Visible", "Editable", "Plain", "A");
        add("Cybersecurity", "Which cookie flag sends cookies only over HTTPS?", "Secure", "Public", "Local", "Fast", "A");
        add("Cybersecurity", "What is backup used for?", "Recovering data after loss", "Increasing spam", "Sharing passwords", "Disabling login", "A");
        add("Cybersecurity", "What is penetration testing?", "Authorized security testing", "Illegal data theft only", "Changing UI colors", "Compressing Java files", "A");
        add("Cybersecurity", "Which item should not be hard-coded in source code?", "Passwords and API keys", "Button text", "CSS class names", "Page headings", "A");
        add("Cybersecurity", "What is a security audit?", "Reviewing systems for security risks", "Making animations", "Uploading images", "Changing fonts", "A");
        add("Cybersecurity", "Which protocol is insecure for remote login?", "Telnet", "SSH", "HTTPS", "SFTP", "A");
        add("Cybersecurity", "Which protocol is secure for remote login?", "SSH", "Telnet", "HTTP", "FTP", "A");
        add("Cybersecurity", "What is data integrity?", "Data remains accurate and unchanged improperly", "Data is public", "Data is deleted", "Data is hidden always", "A");
        add("Cybersecurity", "What is confidentiality?", "Only authorized people can access data", "Data is always free", "Data is printed", "Data is compressed", "A");
        add("Cybersecurity", "What is availability?", "Systems are accessible when needed", "Data is encrypted only", "Passwords are short", "Files are renamed", "A");
        add("Cybersecurity", "What is an antivirus used for?", "Detecting and removing malware", "Writing Java code", "Creating tables", "Styling pages", "A");
        add("Cybersecurity", "What is the safest response to an OTP request from a stranger?", "Share it", "Post it online", "Never share it", "Save it in chat", "C");
    }

    private void seedWebDevelopment() {
        add("Web Development", "What does HTML stand for?", "HyperText Markup Language", "High Transfer Machine Language", "Hyperlink Text Manager", "Home Tool Markup Language", "A");
        add("Web Development", "Which language styles web pages?", "HTML", "CSS", "SQL", "Java", "B");
        add("Web Development", "Which language adds interactivity in browsers?", "JavaScript", "MySQL", "XML", "Bash", "A");
        add("Web Development", "Which HTML tag creates a link?", "<a>", "<p>", "<div>", "<span>", "A");
        add("Web Development", "Which tag is used for an image?", "<img>", "<image>", "<pic>", "<src>", "A");
        add("Web Development", "Which CSS property changes text color?", "color", "font-size", "margin", "display", "A");
        add("Web Development", "Which CSS property controls space outside an element?", "margin", "padding", "border", "height", "A");
        add("Web Development", "Which CSS property controls space inside an element?", "padding", "margin", "outline", "position", "A");
        add("Web Development", "Which Bootstrap class creates a primary button?", "btn btn-primary", "button primary", "primary-btn", "btn-main", "A");
        add("Web Development", "Which HTTP method is commonly used to submit forms?", "POST", "TRACE", "CONNECT", "PATCH only", "A");
        add("Web Development", "Which HTTP method is commonly used to fetch data?", "GET", "POST", "DELETE", "PUT", "A");
        add("Web Development", "What does URL stand for?", "Uniform Resource Locator", "Universal Render Link", "User Route List", "Unique Resource Login", "A");
        add("Web Development", "Which status code means Not Found?", "200", "201", "404", "500", "C");
        add("Web Development", "Which status code means OK?", "200", "301", "403", "500", "A");
        add("Web Development", "What is responsive design?", "Design that adapts to screen sizes", "Only desktop design", "Only print design", "Database design", "A");
        add("Web Development", "Which CSS layout is one-dimensional?", "Flexbox", "Grid", "Table", "Float", "A");
        add("Web Development", "Which CSS layout is two-dimensional?", "Grid", "Flexbox", "Inline", "Static", "A");
        add("Web Development", "Which HTML input type is used for email?", "email", "mail", "text-email", "address", "A");
        add("Web Development", "Which attribute makes an input mandatory?", "required", "needed", "must", "validate", "A");
        add("Web Development", "Which JavaScript method logs output?", "console.log()", "print()", "echo()", "writeLog()", "A");
        add("Web Development", "Which JavaScript keyword declares a block-scoped variable?", "let", "var only", "define", "dim", "A");
        add("Web Development", "Which JavaScript keyword declares a constant?", "const", "static", "final", "fixed", "A");
        add("Web Development", "Which DOM method selects an element by id?", "getElementById", "queryById", "findId", "selectId", "A");
        add("Web Development", "What is JSON?", "A lightweight data format", "A CSS framework", "A database server", "An image type only", "A");
        add("Web Development", "Which symbol starts an id selector in CSS?", "#", ".", "*", "@", "A");
        add("Web Development", "Which symbol starts a class selector in CSS?", ".", "#", "$", "&", "A");
        add("Web Development", "Which tag creates a table row?", "<tr>", "<td>", "<table>", "<th>", "A");
        add("Web Development", "Which tag creates a table cell?", "<td>", "<tr>", "<tbody>", "<thead>", "A");
        add("Web Development", "Which semantic tag represents navigation?", "<nav>", "<main>", "<footer>", "<article>", "A");
        add("Web Development", "Which semantic tag represents page footer?", "<footer>", "<bottom>", "<end>", "<section>", "A");
        add("Web Development", "What is Bootstrap?", "A CSS framework", "A database", "A JVM", "A server only", "A");
        add("Web Development", "Which file usually contains JavaScript?", ".js", ".css", ".sql", ".png", "A");
        add("Web Development", "Which file usually contains CSS?", ".css", ".js", ".java", ".json", "A");
        add("Web Development", "Which HTML tag is the largest heading?", "<h1>", "<h6>", "<head>", "<title>", "A");
        add("Web Development", "Which tag contains metadata and linked CSS?", "<head>", "<body>", "<main>", "<section>", "A");
        add("Web Development", "Which tag contains visible page content?", "<body>", "<head>", "<meta>", "<link>", "A");
        add("Web Development", "What is an API?", "A way for software systems to communicate", "A color palette", "A font type", "A monitor", "A");
        add("Web Development", "What does REST commonly use?", "HTTP methods", "Only images", "Only CSS", "Only keyboard input", "A");
        add("Web Development", "Which database language is used for queries?", "SQL", "CSS", "HTML", "JSON", "A");
        add("Web Development", "What is localhost?", "The current machine used as a server", "A public domain", "A CSS class", "A cloud region", "A");
        add("Web Development", "Which port does this Spring Boot app use by default?", "8080", "3306", "80", "21", "A");
        add("Web Development", "Which Spring template engine is used here?", "Thymeleaf", "React", "Angular", "Vue", "A");
        add("Web Development", "Which annotation marks a Spring MVC controller?", "@Controller", "@Entity", "@Table", "@Column", "A");
        add("Web Development", "Which annotation maps a GET request?", "@GetMapping", "@PostMapping", "@Entity", "@ServiceOnly", "A");
        add("Web Development", "Which annotation marks a JPA entity?", "@Entity", "@Controller", "@RepositoryOnly", "@Css", "A");
        add("Web Development", "Which Maven file stores dependencies?", "pom.xml", "package.txt", "style.css", "schema.html", "A");
        add("Web Development", "Which folder stores Thymeleaf templates?", "templates", "static/css", "target", "postman", "A");
        add("Web Development", "Which folder stores CSS and JavaScript assets?", "static", "entity", "repository", "service", "A");
        add("Web Development", "Which Bootstrap class makes a dropdown menu?", "dropdown-menu", "menu-list", "select-menu", "drop-list", "A");
        add("Web Development", "Which Bootstrap file provides dropdown behavior?", "bootstrap.bundle.min.js", "style.css", "schema.sql", "pom.xml", "A");
    }

    private void add(String category, String text, String a, String b, String c, String d, String correct) {
        Question question = new Question();
        question.setCategory(category);
        question.setQuestion(text);
        question.setOptionA(a);
        question.setOptionB(b);
        question.setOptionC(c);
        question.setOptionD(d);
        question.setCorrectAnswer(correct);
        questionRepository.save(question);
    }
}
