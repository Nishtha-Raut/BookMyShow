public class Ticket {

        private int ticket_id;
        private User user;
        private Train train;
        private int seatBooked;
        private static int counter=1000;

    public Ticket(User user, Train train, int seatBooked) {

        this.ticket_id = ++counter;
        this.user = user;
        this.train = train;
        this.seatBooked = seatBooked;
    }

    public int getTicket_id() {
        return ticket_id;
    }

    public void setTicket_id(int ticket_id) {
        this.ticket_id = ticket_id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public int getSeatBooked() {
        return seatBooked;
    }

    public void setSeatBooked(int seatBooked) {
        this.seatBooked = seatBooked;
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Ticket.counter = counter;
    }

    @Override
    public String toString() {
      return "Ticket ID:"+ticket_id+" | Train:"+train.getTrain_name()+" |Route "+train.getTrain_source()+"-->"+train.getTrain_destination()+
              "|Seats: "+seatBooked+" |BookedBy: "+user.getFullName();
    }
}
