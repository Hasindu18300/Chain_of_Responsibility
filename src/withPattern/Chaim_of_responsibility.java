package withPattern;


import java.util.logging.Handler;

abstract class Handler1 {

    protected Handler1 nextHandler;

    public void setNextHandler(Handler1 nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void handlingRequest(String issueType);
}

//concreate handles

class level1 extends Handler1 {

    @Override
    public void handlingRequest(String issueType) {
        if (issueType.equals("basic")) {
            System.out.println(issueType + " is level 1");
        }else if ( nextHandler != null ) {
            nextHandler.handlingRequest(issueType);
        }
    }
}

class level2 extends Handler1 {

    @Override
    public void handlingRequest(String issueType) {
        if (issueType.equals("intermediante")) {
            System.out.println(issueType + " is level 2");
        }else if ( nextHandler != null ) {
            nextHandler.handlingRequest(issueType);
        }
    }
}

class level3 extends Handler1 {
    @Override
    public void handlingRequest(String issueType) {
        if (issueType.equals("advanced")) {
            System.out.println(issueType + " is level 3");
        }else {
            System.out.println("Request not handled");
        }
    }
}
public class Chaim_of_responsibility {
    public static void main(String[] args) {

        Handler1 level1 = new level1();
        Handler1 level2 = new level2();
        Handler1 level3 = new level3();

        level1.setNextHandler(level2);
        level2.setNextHandler(level3);

        level1.handlingRequest("advanced");
    }

}
