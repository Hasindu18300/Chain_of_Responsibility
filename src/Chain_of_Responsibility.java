class HelpDesk {
    public void Handler(String issueType) {
        if (issueType.equals("basic")) {
            System.out.println("Handle by level 01");
        } else if (issueType.equals("intermediate")) {
            System.out.println("Handle by level 02");
        } else if (issueType.equals("advanced")) {
            System.out.println("Handle by level 03");
        } else {
            System.out.println("Can;t update the issue");
        }
    }
}

public class Chain_of_Responsibility {
    public static void main(String[] args) {

        HelpDesk helpDesk = new HelpDesk();
        helpDesk.Handler("advanced");
    }
}