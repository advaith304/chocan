/*
 Represents provider who provides services to ChocAn members
 Stores personal details, contact information, and the unique provider ID

 author = Ishit Bansal
 */
public class Provider {

    private String name;

    private String id;

    private String address;

    private String city;

    private String state;

    private String zip;
    
    /*

     Constructs a new Provider object:

     name = provider's full name
     id = unique 9-digit provider ID
     address = street address
     city = city where street address is located
     state = the state (2-letter abbreviation)
     zip = ZIP code

     */
    public Provider(String name, String id, String address, String city, String state, String zip) {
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

    public String getAddress() { return address; }

    public String getCity() { return city; }

    public String getState() { return state; }

    public String getZip() { return zip; }

    /*
     Converts the Provider object to a CSV string for file storage.
     */
    public String toCSV() { 
        return name + "," + id + "," + address + "," + city + "," + state + "," + zip; 
    }
    
    /*
     Creates a Provider object from a CSV string.
     Used when loading data from the persistence file.
     */
    public static Provider fromCSV(String line) {
        String[] parts = line.split(",");
        return new Provider(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]);
    }
}