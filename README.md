# Playlist

This program is the core of a small music app. It has three classes: Artist, Song and Playlist. A song belongs to one artist and counts its plays and likes. A playlist keeps songs in a fixed order in an array, and one song object can be in several playlists. Every class guards its own data, so bad input is replaced with an unknown value.

![Class diagram](docs/classes.png)

## How to compile and run

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

![Main output](docs/screenshots/main.png)
![Tests](docs/screenshots/tests.png)

## Questions

**Why may getArtist() return the object itself, while getSongs() must return a new array?**
Artist is immutable: all its fields are final and it has no setters, so the caller cannot change it. An array is mutable. If getSongs() returned the inner array, outside code could replace or erase songs and break the playlist while count stayed the same.

**Why is the link between Playlist and Song an aggregation?**
The playlist only holds references to songs that were created outside of it. A song keeps existing when it is removed or when the playlist is gone, and several playlists can share it.

**One bug and how I fixed it**
The code was written with AI help and passed all 21 checks on the first run, so I did not meet a bug in it.

## AI use

Claude (Anthropic) wrote the code of all classes, Main, LabTests, the class diagram and the text of this README. AI code completion in the IDE was turned off.
