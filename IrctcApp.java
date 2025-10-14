import java.util.List;
import java.util.Scanner;

public class IrctcApp {
    private final Scanner scanner=new Scanner(System.in);
    private final UserService userService=new UserService();
    private final BookingService bookingService=new BookingService();

    public static void main(String[] args) {
        new IrctcApp().start();


    }
    public void start(){
        while(true){
            System.out.println("!-----Welcome to Irctc App-----!");
            if(!userService.isLoggedIn()){
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter Choice:");
                int choice=scanner.nextInt();
                switch (choice){
                    case 1->register();
                    case 2->login();
                    case 3->exitApp();
                    default -> System.out.println("Invalid Choice");

                }
            }
            else{
                showUserMenu();
            }

        }

    }
    public void register(){
        System.out.print("Enter UserName: ");
        String userName=scanner.next();
        System.out.print("Enter PassWord: ");
        String pass=scanner.next();
        scanner.nextLine();
        System.out.print("Enter Full Name: ");
        String fullName=scanner.next();
        scanner.nextLine();
        System.out.print("Enter Contact: 1");
        String contact=scanner.next();
        userService.registeredUser(userName,pass,fullName,contact);

    }

    public void login(){


        System.out.print("Enter UserName:");
        String userName=scanner.next();
        System.out.print("Enter PassWord:");
        String pass=scanner.next();
        scanner.nextLine();
        userService.LoginUser(userName,pass);
    }
    private void showUserMenu(){

        while(userService.isLoggedIn()){
            System.out.print("!---User Menu---!");
            System.out.println("Search for Train:");
            System.out.println("Booked Ticket:");
            System.out.println("View My Ticket:");
            System.out.println("Cancel Ticket:");
            System.out.println("See All Trains:");
            System.out.println("Logout:");
            System.out.println("Enter Your Choice:");
            int choice=scanner.nextInt();
            switch (choice){
                case 1->searchTrain();
                case 2->bookTicket();
                case 3->viewTicket();
                case 4->cancelTicket();
                case 5->bookingService.listAllTRains();
                case 6->userService.logoutUser();
                default -> System.out.println("Invalid Choice");
            }



        }

    }
    private void searchTrain(){
        System.out.println("Enter Source Station");
        String source=scanner.next();
        System.out.println("Enter Destination Station");
        String destination=scanner.next();

        List<Train> trains=bookingService.searchTrain(source,destination);
        if(trains.isEmpty()){
            System.out.println("No Trains were Found Between "+source+"and "+destination);
        }
        System.out.println("Trains Found");
        for(Train train:trains){
            System.out.println(train);
        }
        System.out.println("Do you want to Book Ticket ?(yes/no): ");
        String choice =scanner.next();
        if(choice.equalsIgnoreCase("yes")){
            System.out.println("Enter TrainId to Book: ");
            int trainId=scanner.nextInt();
            System.out.println("Enter number of Seats to Book: ");
            int seats=scanner.nextInt();
            Ticket ticket=bookingService.bookTicket(userService.getCurrentUser(),trainId,seats);
            if(ticket!=null){
                System.out.println("Booking is successfull!");
                System.out.println(ticket);
            }


        }
        else {
            System.out.print("Returning to User Menu......");
        }





    }
    private void bookTicket(){
        System.out.println("Enter Source Station");
        String source=scanner.next();
        System.out.println("Enter Destination Station");
        String destination=scanner.next();
        List<Train> trains=bookingService.searchTrain(source,destination);
        if(trains.isEmpty()){

            System.out.println("No Train Available for Booking");
            return;
        }
        System.out.println("Available Trains:");
        for (Train train:trains){
            System.out.print(train);
        }
        System.out.println("");
    }

    private void viewTicket(){
        List<Ticket> ticketByUser=bookingService.getTicketByUser(userService.getCurrentUser());
        if(ticketByUser.isEmpty()){
            System.out.println("No ticket is Booked Yet");
        }
        else{
            for(Ticket ticket:ticketByUser){
               System.out.println(ticket);

            }
        }




    }
private void cancelTicket(){
        System.out.println("Enter Ticket Id to cancel: ");
        int ticketId=scanner.nextInt();
        bookingService.cancelTicket(ticketId,userService.getCurrentUser());
}



    private void exitApp(){
        System.out.println("Thank You for using BookMyTicket Application");
        System.exit(0);
    }
}
