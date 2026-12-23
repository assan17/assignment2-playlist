# Assignment 2. Playlist

## 1. What the program does
I created a small music app.`Artist` class never changes after it was created. `Song` class belong to one artist and counts plays and likes. `Playlist` class keeps songs in a fixed order in an array, and one song can be in several playlists at once. Bad input never crashes the program, becasue it is stored as an unknown value.

![Class diagram](docs/classes.png)

## 2. How to compile and run
```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Main output:

![Main output 1](docs/screenshots/main1.png)

![Main output 2](docs/screenshots/main2.png)

All tests pass:

![LabTests output](docs/screenshots/tests.png)

## 3. Questions
**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**

Artist is a final variable that cannot change it is value and the user even if he gets the real value of artist he will not be able to change it. While in the getSongs where we return array, if we return the original array the user could change it by himself and broke all the rules. So it is needed to create a copy and return the new copy to the user, not the original value. Because in another way it will broke the rules that are created in the setters.

**Why is the link between Playlist and Song an aggregation?**

Playlist itself stores only the links to the songs, because even if we delete the playlist songs should be not deleted.

**One bug I met and how I fixed it**

In the Playlist class in playAll() I played the songs until the songs.length, but it was wrong. Because in the array can be stored null, which can not be played and calls the error NullPointerException. So i just change in the for the limit to the count, because i know that null is stored only after count.

## 4. AI use
I used the Gemini to fix the error from the NullPointerException. Also i used gemini to see how i can mark variables in this readme file so they would seen in this file.