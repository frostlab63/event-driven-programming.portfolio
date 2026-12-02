# Week 9 self-assessment

## Implementation evidence

`FreezeDemo` shows the failure mode: sleeping in an action handler blocks the JavaFX Application Thread. `AsyncDemo` moves repeated work into a `Service`-created `Task`, binds progress and status to the scene, and exposes cancellation through a separate control.

## Technical limitation

The worker uses a short simulated delay rather than a real network or database operation. The important evidence is the thread boundary and state propagation, not the duration of the simulated work.
