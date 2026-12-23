# Assignment 2: Playlist

## 1. Overview and Class Diagram

This Java console application models the core of a music player using three classes: `Artist`, `Song`, and `Playlist`. An `Artist` is immutable with `final` fields and no setters, validating name, genre, and debut year into safe defaults when input is missing or out of range. A `Song` belongs to one `Artist`, validates its title and duration, and tracks `plays` and `likes` while enforcing at most one like per play. A `Playlist` stores songs in a fixed-size array (capacity `1` to `100`) without gaps, prevents `null` and duplicate song references, and allows the same `Song` object to belong to multiple playlists at once.

![Class Diagram](docs/classes.png)

## 2. How to Compile, Run, and Screenshots

Requires **Java 17** or newer. Run from the repository root:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main Output

![Main Output](docs/screenshots/main-output.png)

### LabTests Output

![LabTests Output](docs/screenshots/tests-output.png)

## 3. Reflection

- **Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**
  `Artist` is completely immutable: all three of its fields are `private final` and it has no setters, so callers holding the returned reference cannot change the artist's state or break any invariant of `Song`. In contrast, a Java array (`Song[]`) is mutable even when the field itself is `final`. If `getSongs()` returned `songs` directly, external code could overwrite elements with `null`, insert duplicates, or leave gaps, breaking `Playlist`'s invariants (`count` and compact layout), so it returns a fresh copy of length `count`.

- **Why is the link between `Playlist` and `Song` an aggregation?**
  A `Song` exists independently of any `Playlist`. In this program, the same `Song` instance is placed in two playlists (`Morning` and `Workout`) at the same time, and calling `remove()` on one playlist or losing the playlist object does not destroy the song itself. That "has-a" relationship with independent lifetimes is aggregation rather than composition.

- **One bug encountered and how it was fixed:**
  When writing `Song.likeRate()`, dividing `likes / plays` directly performs integer division in Java, so any rate strictly below `1.0` (such as `2 / 3`) evaluates to `0` and gets widened to `0.0`. I fixed it by casting the numerator first: `(double) likes / plays`, and returning `0.0` when `plays == 0`.

## 4. AI Use

None.
