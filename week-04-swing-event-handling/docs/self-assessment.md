# Week 4 self-assessment

## Implementation evidence

`RegistrationForm` uses an action listener for submission, an item listener for programme selection, and a document listener for live text validation. `ListenerTechniques` places a named listener, lambda, and method reference beside one another so the difference is visible in code rather than only described in prose.

## Technical limitation

The validation rule is intentionally small: it checks that the required fields contain text. It does not yet validate email format, duplicate registration numbers, or persistence. Those would be separate requirements rather than assumptions hidden inside the event handlers.
