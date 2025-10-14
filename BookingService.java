import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {

    private List<Train> trainList=new ArrayList<>();
    private List<Ticket> ticketList=new ArrayList<>();

    public BookingService(){
      trainList.add(new Train(101,"RajDhani Express","Delhi","Nagpur",100));
      trainList.add(new Train(102,"Shatapdi Express","Pune","Mumbai",80));
      trainList.add(new Train(103,"Jhelum Express","Mumbai","Delhi",90));
      trainList.add(new Train(104,"Malwa Express","Banglore","Pune",70));
      trainList.add(new Train(105,"Vande Bharat Express","Bhopal","Hyderabad",90));
      trainList.add(new Train(106,"Patalkot Express","Delhi","Pune",100));
    }

    public List<Train> searchTrain(String Source,String Destination){
        List<Train> res=new ArrayList<>();;
        for (Train train:trainList){
            if(train.getTrain_source().equalsIgnoreCase(Source) && train.getTrain_destination().equalsIgnoreCase(Destination)){
                res.add(train);
            }

        }
        return res;
    }


    public Ticket bookTicket(User user,int trainId,int seatCount){
        for(Train train:trainList){
            if(train.getTrain_id()==trainId){
                if(train.bookSeats(seatCount)){
                    Ticket ticket=new Ticket(user,train,seatCount);
                    ticketList.add(ticket);
                    return ticket;
                }
                else {
                    System.out.println("Not Enough Seat Available....");
                    return null;
                }
            }

        }
        System.out.println("Train id is not Found");
        return null;
    }

    public List<Ticket>  getTicketByUser(User user){
        List<Ticket> res=new ArrayList<>();
        for(Ticket ticket:ticketList){
           if(ticket.getUser().getUserName().equalsIgnoreCase(user.getUserName())){
                res.add(ticket);
            }
        }
        return res;

    }


    public boolean cancelTicket(int ticketId,User user){
        Iterator<Ticket> iterator=ticketList.listIterator();
        while(iterator.hasNext()){
            Ticket ticket=iterator.next();
            if(ticket.getTicket_id()==ticketId && ticket.getUser().getUserName().equalsIgnoreCase(user.getUserName())){
                Train train=ticket.getTrain();
                train.cancelSeats(ticket.getSeatBooked());
                iterator.remove();
                System.out.print("Ticket"+ticketId+"Cancelled Successfully");
                return true;

            }
        }
        System.out.println("Ticket does not belongs to Current User");
        return false;
    }


    public void listAllTRains(){
        System.out.println("List of All Trains");
        for (Train train:trainList){
            System.out.println(train);
        }
    }






}
