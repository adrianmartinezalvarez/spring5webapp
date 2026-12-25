# The reading room

Search six classic novels by title or author. The catalog is a compact example of MVC request handling, a stateless Java service and server-rendered results.

## Run the demo

Use JDK 21 and Maven 3.9+ from this directory. The first build needs Maven Central.

```sh
mvn verify
java -jar target/spring5webapp-0.0.1-SNAPSHOT.jar
```

Open [the local app](http://127.0.0.1:8080/). Press Ctrl+C to stop. If port 8080 is busy, append `--server.port=8081` to the Java command and use the new port.

| Try | What to look for |
| --- | --- |
| Open the page | Six titles appear with their authors and publication years. |
| Search for [Austen](http://127.0.0.1:8080/?q=Austen) | Two books remain, including *Persuasion*. |
| Search for `machine` | *The Time Machine* appears. |
| Try `unlisted`, then **Show all** | A useful empty state appears before all six titles return. |

## How it works

The service strips surrounding whitespace and folds case with a fixed locale. It compares literal substrings, so punctuation has no special search syntax. The template binds results and the current query as escaped values.

- [Catalog](src/main/java/guru/springframework/spring5webapp/Catalog.java) contains the domain rules. [The controller](src/main/java/guru/springframework/spring5webapp/CatalogController.java) handles requests and supplies view data.
- [The page](src/main/resources/templates/index.html) uses Thymeleaf and [local CSS](src/main/resources/static/app.css). It supports keyboard input and small screens without client-side JavaScript, external fonts or tracking.
- The default listener is loopback only. The demo runs without an account or external database. Query strings may be stored in browser history, so use fictional examples.

## Verification

- Run `mvn test` for [unit tests](src/test/java/guru/springframework/spring5webapp/CatalogTest.java) and [HTTP rendering tests](src/test/java/guru/springframework/spring5webapp/Spring5webappApplicationTests.java).
- Run `mvn verify` to package the app and check both Java source sets with PMD. Compilation warnings fail the build.
- [GitHub Actions](.github/workflows/monthly-security.yml) checks pull requests and pushes to `master` with actionlint, template parsing, Stylelint and Maven verification. Monthly scans cover Git history, source and dependencies. Dependabot opens separate dependency proposals.
- With Node 24 installed, run `npx --yes --ignore-scripts stylelint@18.3.0 "src/main/resources/static/**/*.css"` to reproduce the CSS check.

## Scope and maintenance

This sample builds on the Spring Framework Guru web application course. Lesson branches remain intact. The default branch uses Java 21 and Spring Boot 4.2.1. The catalog is an immutable collection, so there is no checkout, account system or durable inventory.
