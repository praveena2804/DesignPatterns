# Design Patterns Demo (Java)

This repository demonstrates **six** use-cases across **three** categories of design patterns:

- **Behavioral**: Strategy, Observer
- **Creational**: Singleton, Factory Method
- **Structural**: Adapter, Decorator

## Highlights & Constraints followed
- Implemented in **Java 17** as a Maven project.
- Each class in its own file; clean package structure.
- Robust logging using `java.util.logging` (console + file).
- Defensive programming and validation checks.
- Transient error handling with a `RetryHandler` (exponential backoff + jitter).
- No hard-coded `while(true)` loops; the CLI loop exits by user input (`exit`).
- Ready to run demo via CLI `Main` class which presents a menu to run each pattern demo.

## How to run locally
1. Ensure Java 17+ and Maven are installed.
2. Build:
```bash
mvn clean package
```
3. Run:
```bash
java -jar target/design-patterns-demo-1.0-SNAPSHOT-jar-with-dependencies.jar
```
4. Follow the interactive menu. Type the number of the demo to run it; type `exit` to quit.

## What I will deliver (if you want me to push to GitHub)
I cannot push to your GitHub account from here. However, this project is fully prepared — you can upload it to a GitHub repo quickly:

```bash
git init
git add .
git commit -m "Initial commit - design patterns demo"
# create repo on GitHub (via web UI or gh cli)
git remote add origin <your-github-repo-url>
git branch -M main
git push -u origin main
```

If you prefer, I can also provide step-by-step guidance or a script to create the repo using `gh` CLI (you will need to authenticate locally).

---

Demo list (menu options):
1) Strategy Pattern — Text formatting strategies (Upper, Lower, Title)
2) Observer Pattern — Weather station -> displays
3) Singleton Pattern — Configuration manager singleton
4) Factory Method Pattern — Notification factory (Email/SMS)
5) Adapter Pattern — Adapter for a legacy payment gateway
6) Decorator Pattern — Message service decorators (encryption, compression, logging)

Logs will be written to `logs/app.log` in the working directory.

---

If you want me to push this to a GitHub repository directly, share a GitHub repository URL with write access or let me know and I will provide the exact `gh` commands to run locally.
