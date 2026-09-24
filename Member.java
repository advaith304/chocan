/*
 Represents a member of ChocAn
 Stores personal details, contact information, membership status, and the unique member ID

 author = Adam Rakestraw
 */
public class Member {

    private String name;

    private String id;

    private String address;

    private String city;

    private String state;

    private String zip;

    private boolean isSuspended = false;

    /**
     Constructs a new Member object: 

     name = member's full name
     id = unique 9-digit member ID
     address = street address
     city = city of residence
     state = 2 letter abreviation for state
     zip = the ZIP code
     */
    public Member(String name, String id, String address, String city, String state, String zip) {
        this.name = name;
        this.id = id;
        this.address = address; 
        this.city = city;
        this.state = state;
        this.zip = zip;
    }


    public String getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public boolean isSuspended() { return isSuspended; }

    public void setSuspended(boolean suspended) { isSuspended = suspended; }

    public String getAddress() { return address; }

    public String getCity() { return city; }

    public String getState() { return state; }

    public String getZip() { return zip; }

    public String toCSV() { 
        return name + "," + id + "," + address + "," + city + "," + state + "," + zip + "," + isSuspended; 
    }
    
    /*
     Creates a Member object from a CSV string
     line = comma-separated string containing member details
     returns a new member object populated with the data
     */
    public static Member fromCSV(String line) {
        String[] parts = line.split(",");
        Member m = new Member(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]);
        // Handle optional suspension status if it exists in the file
        if(parts.length > 6) m.setSuspended(Boolean.parseBoolean(parts[6]));
        return m;
    }
}