package com.mcqportal.config;

import com.mcqportal.entity.Question;
import com.mcqportal.repository.QuestionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class AdditionalQuestionInitializer implements CommandLineRunner {
    private final QuestionRepository questions;

    public AdditionalQuestionInitializer(QuestionRepository questions) {
        this.questions = questions;
    }

    @Override
    public void run(String... args) {
        if (questions.countByCategoryIgnoreCase("Java") < 50) seed("Java", JAVA);
        if (questions.countByCategoryIgnoreCase("UI/UX") < 50) seed("UI/UX", UI_UX);
    }

    private void seed(String category, String[][] bank) {
        for (int i = 0; i < bank.length; i++) {
            Question q = new Question();
            q.setCategory(category);
            q.setQuestion("Which description best matches " + bank[i][0] + "?");
            q.setOptionA(bank[i][1]);
            q.setOptionB(bank[(i + 11) % bank.length][1]);
            q.setOptionC(bank[(i + 23) % bank.length][1]);
            q.setOptionD(bank[(i + 37) % bank.length][1]);
            q.setCorrectAnswer("A");
            questions.save(q);
        }
    }

    private static final String[][] JAVA = {
        {"JVM", "The runtime that executes Java bytecode"},
        {"JDK", "The development kit containing compiler and Java tools"},
        {"JRE", "The environment needed to run Java applications"},
        {"class", "A blueprint used to create objects"},
        {"object", "An instance of a class"},
        {"inheritance", "A mechanism where one class acquires another class's behavior"},
        {"encapsulation", "Bundling data and methods while restricting direct access"},
        {"polymorphism", "Using one interface with multiple implementations"},
        {"abstraction", "Hiding implementation details and exposing essential behavior"},
        {"interface", "A contract that implementing classes must follow"},
        {"abstract class", "A class that cannot be instantiated directly"},
        {"constructor", "A special method used to initialize a new object"},
        {"method overloading", "Defining methods with the same name but different parameters"},
        {"method overriding", "Providing a subclass implementation of an inherited method"},
        {"final keyword", "A keyword used to prevent reassignment, overriding, or inheritance"},
        {"static keyword", "A keyword that makes a member belong to the class"},
        {"this keyword", "A reference to the current object"},
        {"super keyword", "A reference to the immediate parent class"},
        {"package", "A namespace used to organize related Java types"},
        {"exception", "An event that disrupts normal program execution"},
        {"try-catch", "A construct used to handle exceptions"},
        {"finally block", "A block that normally runs whether an exception occurs or not"},
        {"checked exception", "An exception checked by the compiler"},
        {"unchecked exception", "A runtime exception not required to be declared"},
        {"String", "An immutable sequence of characters"},
        {"StringBuilder", "A mutable sequence of characters for efficient modification"},
        {"array", "A fixed-size collection of elements of one type"},
        {"ArrayList", "A resizable ordered list implementation"},
        {"LinkedList", "A list implementation based on linked nodes"},
        {"HashSet", "A collection that stores unique elements without guaranteed order"},
        {"HashMap", "A collection that stores key-value pairs"},
        {"Iterator", "An object used to traverse a collection"},
        {"Stream API", "An API for declarative processing of data sequences"},
        {"lambda expression", "A concise way to represent a functional interface implementation"},
        {"functional interface", "An interface containing exactly one abstract method"},
        {"generic", "A feature enabling type-safe reusable classes and methods"},
        {"thread", "A lightweight path of execution within a process"},
        {"synchronized", "A keyword used to control concurrent access to shared resources"},
        {"garbage collection", "Automatic recovery of memory from unreachable objects"},
        {"serialization", "Converting an object into a storable or transferable byte form"},
        {"enum", "A type representing a fixed set of constants"},
        {"record", "A concise Java type for immutable data carriers"},
        {"annotation", "Metadata attached to Java program elements"},
        {"Spring Boot", "A framework that simplifies production-ready Spring applications"},
        {"dependency injection", "Providing an object's dependencies from outside the object"},
        {"Maven", "A Java build and dependency management tool"},
        {"JPA", "A Java specification for object-relational persistence"},
        {"repository", "A component responsible for data access operations"},
        {"REST controller", "A component that handles HTTP requests and returns response data"},
        {"BCrypt", "A password hashing algorithm designed to be computationally expensive"}
    };

    private static final String[][] UI_UX = {
        {"user interface", "The visual controls and surfaces through which users interact"},
        {"user experience", "The overall quality of a person's interaction with a product"},
        {"user research", "The study of users, needs, behaviors, and contexts"},
        {"persona", "A research-based representation of a target user group"},
        {"user journey", "A visualization of steps and experiences across a task"},
        {"wireframe", "A low-detail structural layout of an interface"},
        {"prototype", "An interactive model used to test a design concept"},
        {"mockup", "A high-fidelity static representation of a design"},
        {"usability testing", "Observing users performing tasks to find design problems"},
        {"accessibility", "Designing products usable by people with varied abilities"},
        {"information architecture", "Organizing and labeling content so it is easy to find"},
        {"visual hierarchy", "Arranging elements to communicate importance and reading order"},
        {"affordance", "A visual or physical clue suggesting how something can be used"},
        {"feedback", "A system response that confirms or explains a user action"},
        {"consistency", "Using predictable patterns and behaviors throughout a product"},
        {"contrast", "A visible difference that improves emphasis and readability"},
        {"white space", "Intentional empty space that improves clarity and grouping"},
        {"typography", "The selection and arrangement of type for readability and tone"},
        {"color palette", "A planned set of colors used across a design"},
        {"design system", "A shared collection of reusable standards and components"},
        {"component", "A reusable interface element with defined behavior"},
        {"responsive design", "A layout approach that adapts to different screen sizes"},
        {"mobile-first design", "Designing for small screens before expanding layouts"},
        {"progressive disclosure", "Showing only necessary information until more is requested"},
        {"cognitive load", "The amount of mental effort required to use an interface"},
        {"heuristic evaluation", "Reviewing an interface against established usability principles"},
        {"A/B testing", "Comparing two design variants using user behavior data"},
        {"card sorting", "A research method for understanding how users group information"},
        {"task flow", "A sequence of actions required to complete one user goal"},
        {"user flow", "A mapped path a user may take through a product"},
        {"call to action", "An element prompting the user to perform a clear action"},
        {"navigation", "Controls that help users move through content and features"},
        {"breadcrumb", "A trail showing the user's location in a hierarchy"},
        {"onboarding", "The experience that introduces new users to a product"},
        {"empty state", "A screen shown when no content or data is available"},
        {"error prevention", "Designing interactions that reduce the chance of mistakes"},
        {"error message", "Clear guidance explaining a problem and how to recover"},
        {"microinteraction", "A small focused interaction providing feedback or delight"},
        {"Fitts's Law", "The principle that larger and closer targets are easier to select"},
        {"Hick's Law", "The principle that more choices increase decision time"},
        {"Gestalt proximity", "The principle that nearby items appear related"},
        {"Gestalt similarity", "The principle that visually similar items appear related"},
        {"WCAG", "Guidelines for making web content more accessible"},
        {"alt text", "A textual description of an image for assistive technology"},
        {"keyboard navigation", "Operating an interface without requiring a pointing device"},
        {"contrast ratio", "A measure of visual difference between foreground and background"},
        {"focus indicator", "A visible marker showing the currently keyboard-focused element"},
        {"minimum viable product", "The smallest product version that tests core value"},
        {"design critique", "A structured discussion used to improve design decisions"},
        {"analytics", "Behavioral data used to understand and improve product usage"}
    };
}
