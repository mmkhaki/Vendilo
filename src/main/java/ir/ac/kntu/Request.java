package ir.ac.kntu;
import java.util.Scanner;

public class Request {
    private String problem = " ";
    private String description = " ";
    private String status = "Registered";
    private String answer = " ";
    private User user = null;
    private Scanner scanner = new Scanner(System.in);

    public String getProblem() {
        return problem;
    }

    public void setProblem(String problem) {
        this.problem = problem;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Request(User user) {
        this.user = user;
    }

    public void addRequest(User user) {
        System.out.println("1.Product quality report\t2.Order mismatch\t3.Setting\t4.Failure to receive order\t5.Back");
        System.out.print("Enter your Problem:");
        int choice = scanner.nextInt();
        String problem="";
        switch (choice) {
            case 1 -> problem = "Product quality report";
            case 2 -> problem = "Order mismatch";
            case 3 -> problem = "Setting";
            case 4 -> problem = "Failure to receive order";
            case 5 -> {
                return;
            }
            default -> System.out.println("invalid choice");
        }
        System.out.print("Enter details of your Problem: ");
        description = scanner.next();
        System.out.println("Your request add Successfuly");
        user.addUserRequest(problem, description);
        this.user=user;
        Support.addrequest(this);
    }
}
