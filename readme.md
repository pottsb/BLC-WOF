<p align="center">
  <img src="./example.png" alt="Grafana Dashboard example" />
  <br/>
  <img src="./example_1.png" alt="Grafana Dashboard example" />
</p>

# About
I made this at collage and despite the code being eldritch nightmare quality it's actually the project I'm most proud of and remember very fondly. We were shown how to create the GUI window and place a non-functional button. We then had to figure the rest out independently by googling, reading the docs and combing through Stack Overflow. This wasn't really an exercise in writing good Java, it was about being self sufficient and solving problems. I managed to make a playable game, I enjoyed it so much I added sounds and made custom artwork in Gimp. 
<br/>
I achieved a distinction for this work.

# Requirements
Java of some flavour. I built and ran this with openjdk version 26.0.2.

# Build and Run
```sh
javac -encoding UTF-8 -d out src/com/company/*.java
java -cp out com.company.Main
```
# Limitations
The wheel animation does not work correctly. I seem to recall this was a threading problem but never got to the bottom of it. <br/>
The wheel spinning sound duration does not match the animation duration.<br/>
Score calculation isn't correct.<br/>
<br/>
Project Demo: https://youtu.be/q0ScLrgJSr8