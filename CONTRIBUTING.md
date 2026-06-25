# Contributing

Use issues for planned changes, branches for implementation, and pull requests before merging into `main`.

## Workflow

1. Open or pick a GitHub issue.
2. Create a branch from `main`.
3. Commit focused changes with Conventional Commits.
4. Run `./gradlew clean build`.
5. Open a pull request and wait for CI.

Branch names:

```text
feature/<short-description>
fix/<short-description>
chore/<short-description>
```

Commit examples:

```text
feat: add shared inventory GUI helper
fix: handle empty message prefixes
ci: add release workflow
chore: update Gradle wrapper
```
