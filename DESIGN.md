# Design explanation

**Why is this topic personal or humorous to you?**
I like chess and I play it online, with my friends, and at home
**What does each class represent and why does the primary class contain an object of the second class?**
Primary class is a chess game, with all the different instance variables referring to stats about the game.
The Second class is used when I make a reference object to it in the Primary class. The Second class
has its own variables encapsulated for a different object, player. A game has 2 players with their own
variables. The Third class is the tester class and its straightforward. I make objects of the primary class and utilize
my methods.
**What defaults does your no-argument constructor use, and why?**
It sets to a chess game with two players. I decided on Bruce and Clark like Bruce Wayne and Clark Kent, as in Batman and Superman
That's kindof just what I thought of for fun.
**What is the purpose of your third constructor? Which arguments does it accept?**
My third contructor is my partial argument constructor, which takes in only two players, a time control, and game name.
this is so that you can create a game very quickly, with basic inputs.
**How do you ensure the creation counter increases exactly once per object?**
In each constructor, I increase the counter by 1, since a object only runs through a single constructor only once 
**What does your tester demonstrate?**
My tester demonstrates my setter and getter methods, toString, and creation counter of my class and subclass!0000000022