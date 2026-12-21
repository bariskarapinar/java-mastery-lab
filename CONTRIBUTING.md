# Contributing to Java Mastery Lab

Thank you for helping make this curriculum more accurate and more useful.

## Contribution principles

- Keep each lesson focused on one concept and provide a standalone Java source file.
- Target Java 21 language and APIs unless a lesson explicitly compares versions.
- Explain the mental model, not only the syntax.
- Include deterministic output where possible; clearly label runtime-dependent or interactive output.
- Explain one common misconception and provide a practical exercise.
- Keep examples dependency-free unless the lesson is specifically about a library or framework.
- Prefer readable code over compressed code. A teaching example should be easy to discuss in a code review.

## Validation

```bash
./scripts/verify.sh
./scripts/run-example.sh foundation/hello-world
mvn clean verify
```

## Adding a lesson

1. Add a numbered chapter to `README.md` in the appropriate section.
2. Add the corresponding class beneath `src/main/java/com/javamasters/<group>/`.
3. Add the lesson to `LESSON_MANIFEST.json` and `docs/CURRICULUM.md`.
4. Confirm all source files compile with Java 21.
5. Include output notes, edge cases, and a learner exercise.

Avoid using this repository as a dumping ground for unrelated snippets. Every contribution should teach a transferable concept.
