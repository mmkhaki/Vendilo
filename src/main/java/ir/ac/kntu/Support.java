package ir.ac.kntu;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Support {

    private String username;
    private String password;
    private static List<Request> allrequests = new ArrayList<>();
    private static List<Order> allorders = new ArrayList<>();
    private List<Message> messages = new ArrayList<>();
    private boolean productquality = false;
    private boolean ordermismatch = false;
    private boolean setting = false;
    private boolean receiveorder = false;

    public void addMessage(Message message) {
        messages.add(message);
    }

    public List<Message> getMessages() {
        return messages;
    }

    public boolean isProductquality() {
        return productquality;
    }

    public void setProductquality(boolean productquality) {
        this.productquality = productquality;
    }

    public boolean isOrdermismatch() {
        return ordermismatch;
    }

    public void setOrdermismatch(boolean ordermismatch) {
        this.ordermismatch = ordermismatch;
    }

    public boolean isSetting() {
        return setting;
    }

    public void setSetting(boolean setting) {
        this.setting = setting;
    }

    public boolean isReceiveorder() {
        return receiveorder;
    }

    public void setReceiveorder(boolean receiveorder) {
        this.receiveorder = receiveorder;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public static List<Order> getAllorders() {
        return allorders;
    }

    public static void setAllorders(List<Order> allorders) {
        Support.allorders = allorders;
    }

    private Scanner scanner = new Scanner(System.in);

    public static void addrequest(Request request) {
        allrequests.add(request);
    }

    public static void addorder(Order order) {
        allorders.add(order);
    }

    // public void showrequests() {
    // if (allrequests.isEmpty()) {
    // System.out.println("No Request :)");
    // } else {
    // for (Request request : allrequests) {
    // System.out.println(request.getProblem() + ", " + request.getDescription() +
    // ", " + request.getStatus());
    // System.out.print("Write your answer: ");
    // String answer = scanner.next();
    // String status;
    // System.out.println("1.Pending\t2.Closed");
    // System.out.print("Choose status: ");
    // int req1=scanner.nextInt();
    // switch (req1) {
    // case 1 -> status="Pending";
    // case 2 -> status="Closed";
    // default ->{
    // status="Registered";
    // System.out.println("Invalid number");
    // return;
    // }
    // }
    // request.setStatus(status);
    // request.setAnswer(answer);
    // }
    // }
    // }
    public void showrequests() {
        if (allrequests.isEmpty()) {
            System.out.println("No Request :)");
            return;
        }
        showRequestsFor();

    }

    private void showRequestsFor() {
        for (Request request : allrequests) {
            if ("Product quality report".equals(request.getProblem()) && this.isProductquality()
                    && !"Closed".equals(request.getStatus())) {
                filterRequest(request);
            }
            if ("Order mismatch".equals(request.getProblem()) && this.isOrdermismatch()
                    && !"Closed".equals(request.getStatus())) {
                filterRequest(request);
            }
            if ("Setting".equals(request.getProblem()) && this.isSetting() && !"Closed".equals(request.getStatus())) {
                filterRequest(request);
            }
            if ("Failure to receive order".equals(request.getProblem()) && this.isReceiveorder()
                    && !"Closed".equals(request.getStatus())) {
                filterRequest(request);
            }
        }
    }

    private void filterRequest(Request request) {
        User user = request.getUser();
        System.out.println(request.getProblem() + ", " + request.getDescription() + ", " + request.getStatus());
        System.out.print("Write your answer: ");
        String answer = scanner.next();
        scanner.nextLine(); // مصرف \n
        System.out.println("1.Pending\t2.Closed\nChoose status: ");
        String status = "Registered";
        if (scanner.hasNextInt()) {
            int req1 = scanner.nextInt();
            scanner.nextLine(); // مصرف \n
            LocalDate todaydate = LocalDate.now();
            Message newmessage=new Message();
            helpFilter1(user, req1, request,newmessage);// change with daniiii
            helpFilter2(user, status, newmessage, req1);// change with daniiii
            helpFilter3(user, todaydate,newmessage,req1 );// change with daniiii
        } else {
            scanner.nextLine(); // مصرف ورودی اشتباه
            System.out.println("Invalid input (not a number)");
        }
        request.setStatus(status);
        request.setAnswer(answer);
    }

    public void helpFilter1(User user, int req1, Request request, Message message) {
        if (req1 == 1) {
            message.setUser(user);
            System.out.println(user.getFirstName());
            message.setMessage("Support check your request status->Pending");
            message.setRequest(request);
            message.setTopic("request");
        } else if (req1 == 2) {
            message.setUser(user);
            System.out.println(user.getFirstName());
            message.setMessage("Support check your request status->Closed");
            message.setRequest(request);
            message.setTopic("request");
        } else {
            System.out.println("Invalid number");
        }
    }

    public void helpFilter2(User user, String status, Message message,int req1) {
        if (req1 == 1) {
            message.setTopic("request");
            status = "Pending";
        } else if (req1 == 2) {
            message.setTopic("request");
            status = "Closed";
        } else {
            System.out.println("Invalid number");
        }
    }

    public void helpFilter3(User user,LocalDate todaydate, Message message,int req1) {
        if (req1 == 1) {
            System.out.println(user.getFirstName());
            message.setDate(todaydate);
            user.addMessage(message);
        } else if (req1 == 2) {
            message.setDate(todaydate);
            message.setTopic("request");
            user.addMessage(message);
        } else {
            System.out.println("Invalid number");
        }
    }

    public void showorders() {
        int req;
        if (!allorders.isEmpty()) {
            for (Order order : allorders) {
                System.out.println(
                        order.getUser().getFirstName() + " " + order.getUser().getEmail() + " " + order.getDate());
                System.out.println("If you want to show more enter 1");
                req = scanner.nextInt();
                if (req == 1) {
                    System.out.println("User name: " + order.getUser().getFirstName());
                    System.out.println("Seller name: " + "Mohammd"); // تکمیل شود
                    System.out.println("User Address: " + order.getUser().getAddresses().get(0).getTitle()); // تکمیل
                    System.out.println("Order cost: " + "6200");
                    System.out.println("Order shiping cost: " + "200");
                    Showbooks showbooks = new Showbooks(order.getUser().getCartBooks());
                    Showlaptops showlaptops = new Showlaptops(order.getUser().getCartLaptops());
                    Showmobiles showmobiles = new Showmobiles(order.getUser().getCartMobiles());
                    showbooks.show();
                    showlaptops.show();
                    showmobiles.show();
                }
            }
        } else {
            System.out.println("No order :)");
        }
        scanner.close();
    }
    // public void showordersbydate(){
    // Scanner scanner = new Scanner(System.in);
    // String start;
    // String end;
    // System.out.println("Enter your start date:");
    // start=scanner.next();
    // System.out.println("Enter your final date");
    // end=scanner.next();
    // for(Order order : allorders){
    // if(order.getDate().isBefore(null))
    // }

    // }
}
