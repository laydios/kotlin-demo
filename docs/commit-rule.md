# Commit Rules

All commit messages in this repository follow [Conventional Commits 1.0.0](https://www.conventionalcommits.org/ko/v1.0.0/#%EA%B0%9C%EC%9A%94).

## Message format

```text
<type>[optional scope][!]: <description>

[optional body]

[optional footer(s)]
```

- Use a short, imperative description that explains the change.
- Use a scope in parentheses when it helps identify the affected area, for example `fix(api): handle empty response`.
- Separate an optional body from the subject with a blank line. Use it to explain context or rationale.
- Add footers for references or breaking changes. Mark a breaking change with `!` before the colon and/or a `BREAKING CHANGE: <description>` footer.

## Types

Use the type that best describes the change:

- `feat`: add functionality
- `fix`: fix a bug
- `docs`: change documentation
- `style`: formatting or style-only change
- `refactor`: restructure code without changing behavior
- `perf`: improve performance
- `test`: add or update tests
- `build`: change build system or dependencies
- `ci`: change CI configuration
- `chore`: maintenance that does not fit another type
- `revert`: revert an earlier change

The spec requires `feat` and `fix` meanings; the other types are conventional examples and may be used as appropriate.

## Local commit boundary

Complete changes through local Git commits only. Do not push commits or publish changes to a remote repository. Keep each commit focused on one logical change and use the message format above.

## Examples

```text
docs: add commit message rules

build(gradle): upgrade wrapper to 9.9.4

feat(api)!: replace legacy response format

BREAKING CHANGE: clients must read the new response envelope
```
