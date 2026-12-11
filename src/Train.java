// Train's functionality

public class Train
{
    // These are all the things which our entity(class) Train consists of

    private int trainId;

    private String name;

    private String source;

    private String destination;

    private int totalSeats;

    private int availableSeats;

    public Train(int trainId, String name, String source, String destination, int totalSeats)
    {
        this.trainId = trainId;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;

       /*  this.availableSeats = availableSeats;
        Because when a new Train will be made then Available Seats will be the same as Total Seats
        So no need of availableSeats in the Train constructor  */
    }

    // Now setting getter and setter of these attributes -->

    public int getTrainId()
    {
        return trainId;
    }
    public void setTrainId(int trainId)
    {
        this.trainId = trainId;
    }
    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public String getSource()
    {
        return source;
    }
    public void setSource(String source)
    {
        this.source = source;
    }
    public String getDestination()
    {
        return destination;
    }
    public void setDestination(String destination)
    {
        this.destination = destination;
    }
    public int getTotalSeats()
    {
        return totalSeats;
    }
    public void setTotalSeats(int totalSeats)
    {
        this.totalSeats = totalSeats;
    }
    public int getAvailableSeats()
    {
        return availableSeats;
    }
    public void setAvailableSeats(int availableSeats)
    {
        this.availableSeats = availableSeats;
    }

    // Now seat booking logic -->

    public boolean bookSeats(int count)
    {
        if(count<=availableSeats)
        {
            availableSeats-=count; // Seat booked Available Seats are reduced
            return true;
        }
        return false;
    }

    // Now seat cancelling logic -->

    public void cancelSeat(int count)
    {
        availableSeats += count; // Seat cancelled Available Seats increased
    }

    @Override
    public String toString() // Used to return readable description
    {
        return trainId + " | " + name + " | " +source + " ---> " + destination + " Seats Available : " + availableSeats;

    }
}
