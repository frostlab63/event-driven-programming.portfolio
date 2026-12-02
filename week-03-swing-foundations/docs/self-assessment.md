# Week 3 self-assessment

## Implementation evidence

`StudentPortal` creates its window through `SwingUtilities.invokeLater`, uses `BorderLayout` for the outer frame, and uses `GridLayout` for the labelled student form. `BasicWindow` isolates the smallest JFrame example, while `EdtCheck` makes the thread rule observable instead of leaving it as a comment.

## Technical limitation

This week demonstrates layout and EDT structure only. The portal has no persistence layer and no validation workflow; those concerns belong to later activities. A desktop interaction record is separate from the successful source compilation record.
