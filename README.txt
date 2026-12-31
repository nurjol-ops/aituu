INHERITANCE vs COMPOSITION vs AGGREGATION
=========================================

PART 1. COMPARISON TABLE

+----------------+----------------------+----------------------+----------------------+
| Criterion      | Inheritance          | Composition          | Aggregation          |
+----------------+----------------------+----------------------+----------------------+
| Relationship   | is-a                 | has-a (owns a part)  | has-a (uses a part)  |
+----------------+----------------------+----------------------+----------------------+
| Meaning        | A subclass is a      | The part belongs to  | The part exists      |
|                | special kind of its  | one whole object     | independently of     |
|                | superclass           |                      | the whole            |
+----------------+----------------------+----------------------+----------------------+
| In Java        | extends keyword      | The whole creates    | The whole receives   |
|                |                      | the part itself      | a ready object from  |
|                |                      | (new inside class)   | outside              |
+----------------+----------------------+----------------------+----------------------+
| Lifetime       | One object, there is | The part lives only  | The part can outlive |
|                | no separate part     | as long as the whole | the whole            |
+----------------+----------------------+----------------------+----------------------+
| Coupling       | Strong               | Medium               | Weak                 |
+----------------+----------------------+----------------------+----------------------+
| Flexibility    | Low: the superclass  | High: the part is    | High: parts can be   |
|                | is fixed at compile  | hidden and can be    | shared, added or     |
|                | time                 | changed internally   | replaced at runtime  |
+----------------+----------------------+----------------------+----------------------+
| Code reuse     | Inherits fields and  | Calls methods of     | Calls methods of     |
|                | methods              | the inner object     | the passed object    |
+----------------+----------------------+----------------------+----------------------+
| UML symbol     | Line with a hollow   | Line with a filled   | Line with a hollow   |
|                | triangle             | diamond              | diamond              |
+----------------+----------------------+----------------------+----------------------+
| When to use    | There is a true is-a | The part makes no    | Objects are related  |
|                | relation and         | sense without the    | but have independent |
|                | polymorphism needed  | whole                | lives                |
+----------------+----------------------+----------------------+----------------------+
| Example        | Dog is an Animal     | House has Rooms      | Team has Players     |
+----------------+----------------------+----------------------+----------------------+


PART 2. CODE EXAMPLES

Inheritance: aitu/src/relationships/Animal.java, aitu/src/relationships/Dog.java
Composition:  aitu/src/relationships/House.java,  aitu/src/relationships/Room.java
Aggregation:  aitu/src/relationships/Team.java,   aitu/src/relationships/Player.java
Demo:         aitu/src/relationships/Main.java

How to run:
  javac -d out aitu/src/relationships/*.java
  java -cp out relationships.Main
