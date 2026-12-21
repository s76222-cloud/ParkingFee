# Part E: Evidence and Short Answers - Parking Fee Calculator Lab

## 1. Logcat Sequence (6 marks)
When pressing **Calculate** (with valid input) until `ResultActivity` is fully visible, the chronological sequence of lifecycle log messages is:

```text
D/LC_Main: onPause
D/LC_Result: onCreate
D/LC_Result: onStart
D/LC_Result: onResume
D/LC_Main: onStop
```

## 2. Activity Lifecycle Timing & onPause (3 marks)
- **Order:** Screen 1's `onStop` runs **after** screen 2's `onResume`. Screen 1 first goes through `onPause`, then screen 2 starts (`onCreate`, `onStart`, `onResume`), and only after screen 2 is fully visible does screen 1 enter `onStop`.
- **Implication for `onPause`:** Because `onPause` executes while screen 1 is still partially visible (before screen 2's `onResume`), any heavy, blocking, or long-running operations in `onPause` will delay screen 2 from appearing, causing UI jank or sluggish navigation transitions. Therefore, `onPause` must be kept lightweight.

## 3. Plain Variable vs. ViewModel on Rotation (3 marks)
- If the counter were stored as a plain variable inside `MainActivity`, it would return to `0` after rotation because an Activity instance is destroyed and recreated on configuration changes (such as screen rotation). All local variables and member properties tied to that Activity instance are lost.
- Using a `ViewModel` (`MainViewModel`) survives configuration changes because `ViewModel` instances are retained by the system across activity recreation cycles.

## 4. Explicit vs. Implicit Intents (3 marks)
- **Explicit Intent:** Used for **Calculate** because the app wants to launch a specific, known component within its own package (`ResultActivity`). It targets `ResultActivity::class.java` directly.
- **Implicit Intent:** Used for **Share** because the app does not know or care which specific app handles the text sharing action (e.g., WhatsApp, Gmail, Notes). It specifies an action (`Intent.ACTION_SEND`) and data type (`"text/plain"`), allowing the Android system to resolve and present a chooser dialog of available applications capable of handling the intent.
