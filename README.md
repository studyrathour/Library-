# Men's Library - Full Stack Java Website

This is a full-stack website featuring a Java (Javalin) backend and a vanilla HTML/CSS/JS frontend. It showcases a modern, masculine design with a custom CSS "book loading" animation.

The project is designed to be run locally with Java or deployed to Vercel (using a Node.js API fallback).

## Features

-   **Backend (Java):** Uses [Javalin](https://javalin.io/) to serve static files and provide a REST API (`/api/books`).
-   **Frontend:** Pure HTML5, CSS3, and JavaScript (ES6+). No frameworks like React or Vue.
-   **Design:** Dark mode aesthetic with gold accents and serif typography.
-   **Animation:** A unique, pure CSS loading icon that flips pages like a book.
-   **Deployment Ready:** Includes configuration for Vercel deployment.

## Project Structure

-   `src/main/java`: Java backend source code.
-   `public/`: Static frontend assets (HTML, CSS, JS). served by both the Java backend and Vercel.
-   `api/`: Node.js serverless functions for Vercel deployment (mimics the Java API).
-   `pom.xml`: Maven build configuration.

## How to Run Locally (Java)

1.  **Prerequisites:** Java 21+ and Maven.
2.  **Compile:**
    ```bash
    mvn compile
    ```
3.  **Run:**
    ```bash
    mvn exec:java -Dexec.mainClass="com.library.Main"
    ```
4.  **Access:** Open `http://localhost:7000` in your browser.

## How to Deploy to Vercel

This project is configured for seamless deployment on Vercel.

1.  **Push** this repository to GitHub/GitLab/Bitbucket.
2.  **Import** the project into Vercel.
3.  **Deploy**. Vercel will automatically:
    -   Serve static files from the `public/` directory.
    -   Deploy the API from `api/books.js` as a serverless function.

*Note: The Java backend code in `src/` is not used during Vercel deployment, as Vercel uses the `api/` directory for serverless functions. The functionality remains identical.*
