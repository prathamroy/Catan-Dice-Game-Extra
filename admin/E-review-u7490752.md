## Code Review

Reviewed by: Felix O'Brien, u7490752

Reviewing code written by: Liz Yevdokimov, u7469721

Component: [longestRoad(), longestHelper(), stateToAdjMap()]("https://gitlab.cecs.anu.edu.au/u7490752/comp1140-ass2/-/blob/main/src/comp1140/ass2/Player.java#L353-406")

### Comments 
- This section of code is responsible for finding the length of the longest road that a given Player() has. I think that some of the best features are 1. that it works perfectly,
  2. Its functionality is split up across 3 methods, each responsible for different elements making it easier to manage and follow and 3. has clearly named variables and method names.
  I feel as if some additional documentation would be useful as the more complex longestHelper() and stateToAdjMap() and methods are not 100% clear about their functionality
  and it can be easy to get lost in them internally. The style is very consistent throughout and is inline with Java conventions, making it readable. I don't see any obvious instances
  where the code would fail, as it takes edge cases (such as no roads) into consideration and the majority of its inputs are attached to the Player() class and hence 
  it is fair to assume they are well defined.


