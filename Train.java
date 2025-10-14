public class Train {
    private int train_id;
    private String train_name;
    private String train_source;
    private String train_destination;
    private int totalSeats;

    private int availableSeats;

    public Train(int train_id, String train_name, String train_source, String train_destination, int total_seats) {
        this.train_id = train_id;
        this.train_name = train_name;
        this.train_source = train_source;
        this.train_destination = train_destination;
        this.totalSeats = total_seats;
        this.availableSeats =total_seats ;
    }

    public int getTrain_id() {
        return train_id;
    }

    public void setTrain_id(int train_id) {
        this.train_id = train_id;
    }

    public String getTrain_name() {
        return train_name;
    }

    public void setTrain_name(String train_name) {
        this.train_name = train_name;
    }

    public String getTrain_source() {
        return train_source;
    }

    public void setTrain_source(String train_source) {
        this.train_source = train_source;
    }

    public String getTrain_destination() {
        return train_destination;
    }

    public void setTrain_destination(String train_destination) {
        this.train_destination = train_destination;
    }

    public int getTrain_seats() {
        return totalSeats;
    }

    public void setTrain_seats(int train_seats) {
        this.totalSeats = totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public boolean bookSeats(int count){
        if(count<=availableSeats){
            availableSeats-=count;
            return true;

        }
        return false;
    }


    public void cancelSeats(int count){
            availableSeats+=count;

    }

    @Override
    public String toString() {
        return train_id + " | "+train_name+" | "+train_source+"-->"+train_destination+"Seats available: "+availableSeats;
    }
}
