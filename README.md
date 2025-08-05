# Chain of Responsibility Pattern

## Definition
The Chain of Responsibility pattern is a behavioral design pattern that allows an object to pass a request along a chain of potential handlers until one of them handles the request. This pattern decouples the sender of a request from its receivers, giving more flexibility in assigning responsibilities to objects.

## When to Use
- When multiple objects can handle a request, but the handler is not known a priori.
- When you want to decouple the sender and receiver.
- When you want to process requests in a sequence of handlers.

## Structure
- **Handler**: Declares an interface for handling requests and optionally implements the successor link.
- **ConcreteHandler**: Handles requests it is responsible for; otherwise, forwards the request to its successor.
- **Client**: Initiates the request to a handler in the chain.

## UML Diagram
```
Client --> Handler --> Handler --> Handler
```

## Example in Java
Below is a simple example of the Chain of Responsibility pattern:

```java
abstract class Handler {
    protected Handler next;
    public void setNext(Handler next) {
        this.next = next;
    }
    public abstract void handleRequest(String issueType);
}

class LevelOneHandler extends Handler {
    public void handleRequest(String issueType) {
        if (issueType.equals("basic")) {
            System.out.println("Handled by Level 01");
        } else if (next != null) {
            next.handleRequest(issueType);
        }
    }
}

class LevelTwoHandler extends Handler {
    public void handleRequest(String issueType) {
        if (issueType.equals("intermediate")) {
            System.out.println("Handled by Level 02");
        } else if (next != null) {
            next.handleRequest(issueType);
        }
    }
}

class LevelThreeHandler extends Handler {
    public void handleRequest(String issueType) {
        if (issueType.equals("advanced")) {
            System.out.println("Handled by Level 03");
        } else if (next != null) {
            next.handleRequest(issueType);
        } else {
            System.out.println("Cannot handle the issue");
        }
    }
}

public class ChainOfResponsibilityDemo {
    public static void main(String[] args) {
        Handler levelOne = new LevelOneHandler();
        Handler levelTwo = new LevelTwoHandler();
        Handler levelThree = new LevelThreeHandler();

        levelOne.setNext(levelTwo);
        levelTwo.setNext(levelThree);

        levelOne.handleRequest("advanced"); // Output: Handled by Level 03
        levelOne.handleRequest("basic"); // Output: Handled by Level 01
        levelOne.handleRequest("intermediate"); // Output: Handled by Level 02
        levelOne.handleRequest("unknown"); // Output: Cannot handle the issue
    }
}
```

## Key Points
- Each handler decides either to process the request or to pass it to the next handler in the chain.
- The client only needs to know the first handler in the chain.
- Promotes loose coupling between sender and receiver.

## Advantages
- Reduces coupling between sender and receiver.
- Adds flexibility in assigning responsibilities to objects.
- Simplifies object interconnections.

## Disadvantages
- Can make debugging difficult due to dynamic handler chains.
- Request may go unhandled if no handler processes it.

## Real World Examples
- Event handling systems (e.g., GUI frameworks).
- Logging frameworks.
- Technical support systems (as shown in the example).

---
**Study Tip:** Practice by implementing the pattern in different scenarios and try to visualize the chain and how requests flow through it.

