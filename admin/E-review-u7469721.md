## Code Review

Reviewed by: Liz Yevdokimov, u7469721

Reviewing code written by: Pratham Roy, u7442650

Component: [countRoads(), countKnights(), Hexagon()]("https://gitlab.cecs.anu.edu.au/u7490752/comp1140-ass2/-/blob/main/src/comp1140/ass2/Player.java#L75-99")
                                                    ("https://gitlab.cecs.anu.edu.au/u7490752/comp1140-ass2/-/blob/main/src/comp1140/ass2/gui/Hexagon.java)

### Comments 
- The countRoads() and countKnights() methods are very intuitive and easy to follow as they do exactly what the method 
  name specifies which is the best features of this code. The code is well-documented and they are appropriate methods
  in the Player class as they count the roads and knights of a player. The Hexagon class contains the JavaFX code for 
  the hexagons used for the board of 19 hexagons. By running Viewer and Game, it can be seen that the code in Hexagon 
  does what it is meant to do as the hexagons are regular and the points are correctly placed in each hexagon. Since the 
  code visually appears to fulfil its task, there do not seem to be errors in the code. The code is broken up into 
  methods and it is clear what each method does from its name ie rotatePoint() and generatePoints(). More documentation 
  in terms of comments could be helpful but I think it is fine as is here since the methods are not too complex. Having 
  the hexagons in their own class is useful as breaks down the structure of the game into parts that are easier to work 
  with. The style seems to be consistent throughout the code as it is understandable and the method and variable names 
  are clear and the Java code conventions are followed.



