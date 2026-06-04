package com.mcqportal.config;

import com.mcqportal.entity.Question;
import com.mcqportal.repository.QuestionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(3)
public class MernQuestionInitializer implements CommandLineRunner {
    private final QuestionRepository questions;

    public MernQuestionInitializer(QuestionRepository questions) { this.questions = questions; }

    @Override
    public void run(String... args) {
        if (questions.countByCategoryIgnoreCase("MERN Stack") >= 50) return;
        for (int i = 0; i < BANK.length; i++) {
            Question q = new Question();
            q.setCategory("MERN Stack");
            q.setQuestion("Which description best matches " + BANK[i][0] + "?");
            q.setOptionA(BANK[i][1]);
            q.setOptionB(BANK[(i + 9) % BANK.length][1]);
            q.setOptionC(BANK[(i + 21) % BANK.length][1]);
            q.setOptionD(BANK[(i + 34) % BANK.length][1]);
            q.setCorrectAnswer("A");
            questions.save(q);
        }
    }

    private static final String[][] BANK = {
        {"MERN", "MongoDB, Express, React, and Node.js"},
        {"MongoDB", "A document-oriented NoSQL database"},
        {"document", "A MongoDB record stored in BSON format"},
        {"collection", "A MongoDB group of related documents"},
        {"ObjectId", "MongoDB's commonly generated unique document identifier"},
        {"Mongoose", "An object data modeling library for MongoDB and Node.js"},
        {"schema", "A definition describing the shape and validation of Mongoose documents"},
        {"MongoDB aggregation", "A pipeline used to transform and analyze MongoDB data"},
        {"MongoDB index", "A data structure that improves query performance"},
        {"Express", "A minimal web framework for Node.js"},
        {"middleware", "A function that runs during the Express request-response cycle"},
        {"route", "A server endpoint associated with an HTTP method and path"},
        {"request object", "The Express object containing incoming HTTP request data"},
        {"response object", "The Express object used to return an HTTP response"},
        {"express.json", "Express middleware that parses JSON request bodies"},
        {"REST API", "An HTTP-based interface organized around resources"},
        {"GET", "The HTTP method generally used to retrieve data"},
        {"POST", "The HTTP method generally used to create data"},
        {"PUT", "The HTTP method generally used to replace a resource"},
        {"PATCH", "The HTTP method generally used to partially update a resource"},
        {"DELETE", "The HTTP method generally used to remove a resource"},
        {"HTTP 200", "A status code indicating a successful request"},
        {"HTTP 201", "A status code indicating a resource was created"},
        {"HTTP 404", "A status code indicating a resource was not found"},
        {"HTTP 500", "A status code indicating an internal server error"},
        {"React", "A JavaScript library for building component-based interfaces"},
        {"component", "A reusable unit of React user interface"},
        {"JSX", "A JavaScript syntax extension used to describe React UI"},
        {"props", "Read-only values passed from a parent React component"},
        {"state", "Data managed by a React component that can trigger rendering"},
        {"useState", "A React hook used to add component state"},
        {"useEffect", "A React hook used for side effects"},
        {"React Router", "A library used for client-side navigation in React"},
        {"virtual DOM", "React's in-memory representation used to efficiently update the UI"},
        {"controlled input", "A form input whose value is managed by React state"},
        {"key prop", "A stable identifier React uses when rendering lists"},
        {"Node.js", "A JavaScript runtime built for server-side and tooling use"},
        {"npm", "The package manager commonly used with Node.js"},
        {"package.json", "The file containing Node project metadata, scripts, and dependencies"},
        {"CommonJS", "The Node module system commonly using require and module.exports"},
        {"ES module", "A JavaScript module commonly using import and export"},
        {"async/await", "Syntax for writing promise-based asynchronous code"},
        {"Promise", "An object representing a future asynchronous result"},
        {"event loop", "The Node mechanism that coordinates asynchronous callbacks"},
        {"environment variable", "External configuration commonly accessed through process.env"},
        {"CORS", "A browser security mechanism controlling cross-origin requests"},
        {"JWT", "A signed token commonly used for stateless authentication"},
        {"bcrypt", "A password hashing algorithm commonly used in Node applications"},
        {"dotenv", "A package that loads environment variables from a .env file"},
        {"nodemon", "A development tool that restarts Node when source files change"}
    };
}
